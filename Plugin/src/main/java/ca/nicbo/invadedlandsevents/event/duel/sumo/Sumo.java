package ca.nicbo.invadedlandsevents.event.duel.sumo;

import ca.nicbo.invadedlandsevents.InvadedLandsEventsPlugin;
import ca.nicbo.invadedlandsevents.api.event.EventType;
import ca.nicbo.invadedlandsevents.api.event.event.EventPostEndEvent;
import ca.nicbo.invadedlandsevents.api.event.event.EventPostStartEvent;
import ca.nicbo.invadedlandsevents.event.duel.DuelEvent;
import ca.nicbo.invadedlandsevents.event.event.player.EventPlayerDamageByEventPlayerEvent;
import ca.nicbo.invadedlandsevents.task.SyncedTask;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.util.Vector;

import java.util.List;

/**
 * Sumo.
 *
 * @author Nicbo
 */
public abstract class Sumo extends DuelEvent {
    private final int minY;
    private final EliminationTask eliminationTask;

    protected Sumo(InvadedLandsEventsPlugin plugin, EventType eventType, String hostName, List<String> description, int teamSize) {
        super(plugin, eventType, hostName, description, teamSize);
        this.minY = getEventConfig().getInteger("min-y");
        this.eliminationTask = new EliminationTask();
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onEventPostStart(EventPostStartEvent event) {
        super.onEventPostStart(event);
        this.eliminationTask.start(getPlugin());
    }

    @Override
    @EventHandler(priority = EventPriority.MONITOR)
    public void onEventPlayerDamageByEventPlayer(EventPlayerDamageByEventPlayerEvent event) {
        super.onEventPlayerDamageByEventPlayer(event);

        if (event.isCancelled()) return;

        event.setDamage(0);

        Player damager = event.getDamager();
        Player damaged = event.getPlayer();

        // Irányvektor kiszámítása a támadó és célpont között
        Vector direction = damaged.getLocation().toVector().subtract(damager.getLocation().toVector()).normalize();

        // Knockback értékek (ezeket állítsd be configból, ha kell)
        double horizontal = 0.4;
        double vertical = 0.23;

        // Knockback vektor beállítása
        Vector knockback = direction.multiply(horizontal);
        knockback.setY(vertical);

        // Knockback alkalmazása
        damaged.setVelocity(knockback);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onEventPostEnd(EventPostEndEvent event) {
        super.onEventPostEnd(event);
        this.eliminationTask.stop();
    }

    private class EliminationTask extends SyncedTask {
        private static final long DELAY = 0;
        private static final long PERIOD = 1;

        public EliminationTask() {
            super(DELAY, PERIOD);
        }

        @Override
        protected void run() {
            // Since you can't tie sumo, don't have an eliminated list, just eliminate the first one found...
            getFightingPlayers().stream()
                    .filter(player -> player.getLocation().getY() < minY)
                    .findAny()
                    .ifPresent(player -> eliminatePlayer(player, false));
        }
    }
}
