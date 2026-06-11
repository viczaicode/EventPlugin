package ca.nicbo.invadedlandsevents.event.duel.combo;

import ca.nicbo.invadedlandsevents.InvadedLandsEventsPlugin;
import ca.nicbo.invadedlandsevents.api.event.EventType;
import ca.nicbo.invadedlandsevents.configuration.ListMessage;
// Scoreboard import removed
import org.bukkit.entity.Player;

/**
 * Combo 3v3.
 *
 * @author Nicbo
 */
public class Combo3v3 extends Combo {
    public Combo3v3(InvadedLandsEventsPlugin plugin, String hostName) {
        super(plugin, EventType.COMBO_3V3, hostName, ListMessage.COMBO3V3_DESCRIPTION.get(), 3);
    }
    
    // Scoreboard creation method removed
}
