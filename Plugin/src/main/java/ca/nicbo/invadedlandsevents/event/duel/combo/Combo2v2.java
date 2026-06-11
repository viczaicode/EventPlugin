package ca.nicbo.invadedlandsevents.event.duel.combo;

import ca.nicbo.invadedlandsevents.InvadedLandsEventsPlugin;
import ca.nicbo.invadedlandsevents.api.event.EventType;
import ca.nicbo.invadedlandsevents.configuration.ListMessage;
// Scoreboard import removed
import org.bukkit.entity.Player;

/**
 * Combo 2v2.
 *
 * @author Nicbo
 */
public class Combo2v2 extends Combo {
    public Combo2v2(InvadedLandsEventsPlugin plugin, String hostName) {
        super(plugin, EventType.COMBO_2V2, hostName, ListMessage.COMBO2V2_DESCRIPTION.get(), 2);
    }
    
    // Scoreboard creation method removed
}
