package ca.nicbo.invadedlandsevents.gui.host;

import ca.nicbo.invadedlandsevents.InvadedLandsEventsPlugin;
import org.bukkit.entity.Player;

/**
 * The {@link HostGui} for /e host combo.
 *
 * @author Nicbo
 */
public final class ComboHostGui extends HostGui {
    private ComboHostGui(Player player, InvadedLandsEventsPlugin plugin) {
        super(player, "Host Combo", 9, plugin);
    }

    public static ComboHostGui create(Player player, InvadedLandsEventsPlugin plugin) {
        ComboHostGui gui = new ComboHostGui(player, plugin);
        gui.setButton(0, gui.createHostButton(HostButtonType.COMBO_1V1));
        gui.setButton(1, gui.createHostButton(HostButtonType.COMBO_2V2));
        gui.setButton(2, gui.createHostButton(HostButtonType.COMBO_3V3));
        return gui;
    }
}
