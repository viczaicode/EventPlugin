package ca.nicbo.invadedlandsevents.configuration;

import ca.nicbo.invadedlandsevents.api.util.Validate;
import ca.nicbo.invadedlandsevents.util.StringUtils;
import org.bukkit.configuration.file.FileConfiguration;

/**
 * All customizable messages.
 *
 * @author Nicbo
 */
public enum Message {
    // general
    EVENT_NOT_RUNNING("general.EVENT_NOT_RUNNING"),
    JOIN_ALREADY_STARTED("general.JOIN_ALREADY_STARTED"),
    HOST_ALREADY_STARTED("general.HOST_ALREADY_STARTED"),
    FORCEEND_EVENT("general.FORCEEND_EVENT"),
    SPECTATE_EVENT("general.SPECTATE_EVENT"),
    JOINED_EVENT("general.JOINED_EVENT"),
    LEFT_EVENT("general.LEFT_EVENT"),
    EVENT_FORCE_ENDED("general.EVENT_FORCE_ENDED"),
    EVENT_ENDING("general.EVENT_ENDING"),
    ALREADY_IN_EVENT("general.ALREADY_IN_EVENT"),
    DOES_NOT_EXIST("general.DOES_NOT_EXIST"),
    EVENT_DISABLED("general.EVENT_DISABLED"),
    NOT_IN_EVENT("general.NOT_IN_EVENT"),
    INVENTORY_NOT_EMPTY("general.INVENTORY_NOT_EMPTY"),
    PLAYER_DEAD("general.PLAYER_DEAD"),
    CRAFT_IN_EVENT("general.CRAFT_IN_EVENT"),
    NO_PERMISSION("general.NO_PERMISSION"),
    HOST_COOLDOWN("general.HOST_COOLDOWN"),
    NOT_ENOUGH_PEOPLE("general.NOT_ENOUGH_PEOPLE"),
    ERROR("general.ERROR"),
    BLOCKED_COMMAND("general.BLOCKED_COMMAND"),
    JOIN_COOLDOWN("general.JOIN_COOLDOWN"),
    HOSTING_EVENT("general.HOSTING_EVENT"),
    STARTING_IN("general.STARTING_IN"),
    CLICK_TO_JOIN("general.CLICK_TO_JOIN"),
    PLAYER_NOT_FOUND("general.PLAYER_NOT_FOUND"),

    // combo
    COMBO_MATCH_STARTING("combo.MATCH_STARTING"),
    COMBO_MATCH_COUNTER("combo.MATCH_COUNTER"),
    COMBO_MATCH_STARTED("combo.MATCH_STARTED"),
    COMBO_ELIMINATED("combo.ELIMINATED"),
    COMBO_TEAM_ELIMINATED("combo.TEAM_ELIMINATED"),
    COMBO_TEAM_OF_ONE("combo.TEAM_OF_ONE"),
    COMBO_TEAM_OF_TWO("combo.TEAM_OF_TWO"),
    COMBO_TEAM_OF_THREE("combo.TEAM_OF_THREE"),


    // lms
    LMS_MATCH_STARTING("lms.MATCH_STARTING"),
    LMS_MATCH_COUNTER("lms.MATCH_COUNTER"),
    LMS_MATCH_STARTED("lms.MATCH_STARTED"),
    LMS_ELIMINATED("lms.ELIMINATED"),

    // oitc
    OITC_ELIMINATED_BY("oitc.ELIMINATED_BY"),


    // rod
    ROD_START("rod.START"),

    // sumo
    SUMO_MATCH_STARTING("sumo.MATCH_STARTING"),
    SUMO_MATCH_COUNTER("sumo.MATCH_COUNTER"),
    SUMO_MATCH_STARTED("sumo.MATCH_STARTED"),
    SUMO_ELIMINATED("sumo.ELIMINATED"),
    SUMO_TEAM_ELIMINATED("sumo.TEAM_ELIMINATED"),
    SUMO_TEAM_OF_ONE("sumo.TEAM_OF_ONE"),
    SUMO_TEAM_OF_TWO("sumo.TEAM_OF_TWO"),
    SUMO_TEAM_OF_THREE("sumo.TEAM_OF_THREE"),

    // tdm
    TDM_MATCH_STARTING("tdm.MATCH_STARTING"),
    TDM_MATCH_COUNTER("tdm.MATCH_COUNTER"),
    TDM_MATCH_STARTED("tdm.MATCH_STARTED"),
    TDM_ELIMINATED("tdm.ELIMINATED");



    private static FileConfiguration config;

    private final String path;

    Message(String path) {
        this.path = path;
    }

    public String get() {
        Validate.checkState(config != null, "config has not been set yet");
        String message = config.getString(path);
        Validate.checkNotNull(message, "could not find %s", path);
        return StringUtils.colour(message);
    }

    public String getPath() {
        return path;
    }

    @Override
    public String toString() {
        return get();
    }

    static void setConfig(FileConfiguration config) {
        Validate.checkArgumentNotNull(config, "config");
        Message.config = config;
    }
}
