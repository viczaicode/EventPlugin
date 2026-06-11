package ca.nicbo.invadedlandsevents.event.duel.combo;

import ca.nicbo.invadedlandsevents.InvadedLandsEventsPlugin;
import ca.nicbo.invadedlandsevents.api.event.EventType;
import ca.nicbo.invadedlandsevents.event.event.player.EventPlayerDamageByEventPlayerEvent;
import ca.nicbo.invadedlandsevents.event.duel.DuelEvent;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * Combo.
 *
 * @author Nicbo
 */
public abstract class Combo extends DuelEvent {
    protected Combo(InvadedLandsEventsPlugin plugin, EventType eventType, String hostName, List<String> description, int teamSize) {
        super(plugin, eventType, hostName, description, teamSize);
    }

    @Override
    @EventHandler
    public void onEventPlayerDamageByEventPlayer(EventPlayerDamageByEventPlayerEvent event) {
        super.onEventPlayerDamageByEventPlayer(event);

        if (event.isCancelled()) {
            return;
        }
        
        // Páncél kopásának kezelése
        damageArmor(event.getPlayer(), event.getDamage());

        if (event.isKillingBlow()) {
            event.doFakeDeath();
            eliminatePlayer(event.getPlayer(), false);
        }
    }
    
    /**
     * Kezeli a páncél kopását sebzés esetén
     * 
     * @param player A játékos, akinek a páncélja kopik
     * @param damage A sebzés mértéke
     */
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
