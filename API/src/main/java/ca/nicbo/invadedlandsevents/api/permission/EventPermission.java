package ca.nicbo.invadedlandsevents.api.permission;

/**
 * Constant strings representing every permission node in InvadedLandsEvents.
 *
 * @author Nicbo
 */
public final class EventPermission {
    public static final String CONFIG = "ile.eventconfig";

    public static final String COMMAND_BYPASS = "ile.event.commandbypass";
    public static final String HOST_COOLDOWN_BYPASS = "ile.event.host.cooldownbypass";
    public static final String FORCE_END = "ile.event.forceend";
    public static final String JOIN = "ile.event.join";
    public static final String HOST = "ile.event.host";
    public static final String LEAVE = "ile.event.leave";
    public static final String SPECTATE = "ile.event.spectate";
    public static final String INFO = "ile.event.info";
    public static final String STATS = "ile.event.stats";
    public static final String STATS_OTHER = "ile.event.stats.other";

    public static final String HOST_SUMO_1V1 = "ile.event.host.sumo1v1";
    public static final String HOST_SUMO_2V2 = "ile.event.host.sumo2v2";
    public static final String HOST_SUMO_3V3 = "ile.event.host.sumo3v3";
    public static final String HOST_COMBO_1V1 = "ile.event.host.combo1v1";
    public static final String HOST_COMBO_2V2 = "ile.event.host.combo2v2";
    public static final String HOST_COMBO_3V3 = "ile.event.host.combo3v3";
    public static final String HOST_LMS = "ile.event.host.lms";
    public static final String HOST_OITC = "ile.event.host.oitc";
    public static final String HOST_ROD = "ile.event.host.rod";
    public static final String HOST_TDM = "ile.event.host.tdm";

    private EventPermission() {
    }
}
