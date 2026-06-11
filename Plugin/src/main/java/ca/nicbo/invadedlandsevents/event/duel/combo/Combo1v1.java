package ca.nicbo.invadedlandsevents.event.duel.combo;

import ca.nicbo.invadedlandsevents.InvadedLandsEventsPlugin;
import ca.nicbo.invadedlandsevents.api.event.EventType;
import ca.nicbo.invadedlandsevents.configuration.ListMessage;
// Scoreboard import removed
import org.bukkit.entity.Player;

/**
 * Combo 1v1.
 *
 * @author Nicbo
 */
public class Combo1v1 extends Combo {
    public Combo1v1(InvadedLandsEventsPlugin plugin, String hostName) {
        super(plugin, EventType.COMBO_1V1, hostName, ListMessage.COMBO1V1_DESCRIPTION.get(), 1);
    }
    
    // Scoreboard creation method removed
}
