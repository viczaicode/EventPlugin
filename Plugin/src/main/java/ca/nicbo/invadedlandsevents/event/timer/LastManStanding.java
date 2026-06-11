package ca.nicbo.invadedlandsevents.event.timer;

import ca.nicbo.invadedlandsevents.InvadedLandsEventsPlugin;
import ca.nicbo.invadedlandsevents.api.event.EventType;
import ca.nicbo.invadedlandsevents.api.event.event.EventPostEndEvent;
import ca.nicbo.invadedlandsevents.api.event.event.EventPostStartEvent;
import ca.nicbo.invadedlandsevents.api.kit.Kit;
import ca.nicbo.invadedlandsevents.configuration.ListMessage;
import ca.nicbo.invadedlandsevents.configuration.Message;
import ca.nicbo.invadedlandsevents.event.event.player.EventPlayerDamageByEventPlayerEvent;
// Scoreboard imports removed
import ca.nicbo.invadedlandsevents.task.event.MatchCountdownTask;
import ca.nicbo.invadedlandsevents.util.StringUtils;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * Last Man Standing.
 *
 * @author Nicbo
 */
public class LastManStanding extends TimerEvent {
    private final Kit kit;
    private final Location startOne;
    private final Location startTwo;
    private final MatchCountdownTask matchCountdownTask;

    public LastManStanding(InvadedLandsEventsPlugin plugin, String hostName) {
        super(plugin, EventType.LAST_MAN_STANDING, hostName, ListMessage.LMS_DESCRIPTION.get());
        this.kit = getEventConfig().getKit("kit");
        this.startOne = getEventConfig().getLocation("start-1");
        this.startTwo = getEventConfig().getLocation("start-2");
        this.matchCountdownTask = new MatchCountdownTask.Builder(this::broadcastMessage)
                .setStarting(Message.LMS_MATCH_STARTING.get())
                .setCounter(Message.LMS_MATCH_COUNTER.get())
                .setStarted(Message.LMS_MATCH_STARTED.get())
                .build();
    }

    // Scoreboard creation method removed

    @Override
    @EventHandler
    public void onEventPlayerDamageByEventPlayer(EventPlayerDamageByEventPlayerEvent event) {
        super.onEventPlayerDamageByEventPlayer(event);

        Player player = event.getPlayer();
        if (event.isCancelled()) {
            return;
        }

        if (matchCountdownTask.isRunning()) {
            event.setCancelled(true);
            return;
        }

        damageArmor(event.getPlayer(), event.getDamage());

        if (event.isKillingBlow()) {
            broadcastMessage(Message.LMS_ELIMINATED.get()
                    .replace("{player}", player.getName())
                    .replace("{remaining}", String.valueOf(getPlayersSize() - 1)));
            event.doFakeDeath();
            lose(player);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onEventPostStart(EventPostStartEvent event) {
        super.onEventPostStart(event);

        List<Player> players = getPlayers();
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            player.teleport(i % 2 == 0 ? startOne : startTwo);
            kit.apply(player);
        }

        matchCountdownTask.start(getPlugin());
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onEventPostEnd(EventPostEndEvent event) {
        super.onEventPostEnd(event);
        if (matchCountdownTask.isRunning()) {
            matchCountdownTask.stop();
        }
    }

    private void damageArmor(Player player, double damage) {
        // Csak akkor koptatjuk a páncélt, ha van sebzés
        if (damage <= 0) {
            return;
        }

        // Páncél elemek koptatása
        ItemStack helmet = player.getInventory().getHelmet();
        ItemStack chestplate = player.getInventory().getChestplate();
        ItemStack leggings = player.getInventory().getLeggings();
        ItemStack boots = player.getInventory().getBoots();

        // Véletlenszerűen választunk, hogy melyik páncél elem kopjon (ahogy a Minecraft is teszi)
        // 80% esély, hogy kopik valamelyik páncél elem
        if (Math.random() < 0.9) {
            // Páncél elemek listája, amelyek nem null értékűek
            List<ItemStack> armorItems = new ArrayList<>();
            if (helmet != null && helmet.getType().getMaxDurability() > 0) armorItems.add(helmet);
            if (chestplate != null && chestplate.getType().getMaxDurability() > 0) armorItems.add(chestplate);
            if (leggings != null && leggings.getType().getMaxDurability() > 0) armorItems.add(leggings);
            if (boots != null && boots.getType().getMaxDurability() > 0) armorItems.add(boots);

            if (!armorItems.isEmpty()) {
                // Véletlenszerűen választunk egy páncél elemet
                ItemStack armorItem = armorItems.get((int) (Math.random() * armorItems.size()));

                // Koptatjuk a páncélt
                short durability = armorItem.getDurability();
                short maxDurability = armorItem.getType().getMaxDurability();

                // Növeljük a durability értéket (a nagyobb érték = több kopás a Minecraft-ban)
                // Enyhén megnöveljük a kopás mértékét (kb. 2-3x gyorsabb kopás)
                int damageAmount = (int) Math.ceil(damage * 1);
                if (damageAmount < 1) damageAmount = 1;
                durability += damageAmount;

                // Ha a páncél eltört
                if (durability >= maxDurability) {
                    // Eltávolítjuk a páncél elemet
                    if (armorItem.equals(helmet)) player.getInventory().setHelmet(null);
                    else if (armorItem.equals(chestplate)) player.getInventory().setChestplate(null);
                    else if (armorItem.equals(leggings)) player.getInventory().setLeggings(null);
                    else if (armorItem.equals(boots)) player.getInventory().setBoots(null);
                } else {
                    // Beállítjuk az új durability értéket
                    armorItem.setDurability(durability);
                }
            }
        }
    }
}

    // LastManStandingScoreboard class removed
    /*
    private class LastManStandingScoreboard {
        private final EventScoreboardLine playerCountLine;
        private final EventScoreboardLine spectatorCountLine;
        private final EventScoreboardLine timeRemainingLine;

        public LastManStandingScoreboard(Player player) {
            super(player, Message.TITLE_LMS.get(), getConfigName());
            this.playerCountLine = new EventScoreboardLine(4);
            this.spectatorCountLine = new EventScoreboardLine(3);
            this.timeRemainingLine = new EventScoreboardLine(2);
            this.setLines(playerCountLine, spectatorCountLine, timeRemainingLine);
        }

        @Override
        protected void refresh() {
            playerCountLine.setText("&ePlayers: &6" + getPlayersSize());
            spectatorCountLine.setText("&eSpectators: &6" + getSpectatorsSize());
            timeRemainingLine.setText("&eTime Remaining: &6" + StringUtils.formatSeconds(getTimeLeft()));
        }
    }
}*/
