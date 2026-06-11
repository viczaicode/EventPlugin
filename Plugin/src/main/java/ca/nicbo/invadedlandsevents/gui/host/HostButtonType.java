package ca.nicbo.invadedlandsevents.gui.host;

import ca.nicbo.invadedlandsevents.api.event.EventType;

/**
 * The different {@link HostButton} types.
 *
 * @author Nicbo
 */
public enum HostButtonType {
    COMBO(null),
    COMBO_1V1(EventType.COMBO_1V1),
    COMBO_2V2(EventType.COMBO_2V2),
    COMBO_3V3(EventType.COMBO_3V3),
    LAST_MAN_STANDING(EventType.LAST_MAN_STANDING),
    ONE_IN_THE_CHAMBER(EventType.ONE_IN_THE_CHAMBER),
    RACE_OF_DEATH(EventType.RACE_OF_DEATH),
    SUMO(null),
    SUMO_1V1(EventType.SUMO_1V1),
    SUMO_2V2(EventType.SUMO_2V2),
    SUMO_3V3(EventType.SUMO_3V3),
    TEAM_DEATHMATCH(EventType.TEAM_DEATHMATCH);

    private final EventType eventType;

    HostButtonType(EventType eventType) {
        this.eventType = eventType;
    }

    public EventType getEventType() {
        return eventType;
    }
}
