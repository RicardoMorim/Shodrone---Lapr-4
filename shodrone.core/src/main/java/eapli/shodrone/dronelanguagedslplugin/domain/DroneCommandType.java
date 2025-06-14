package eapli.shodrone.dronelanguagedslplugin.domain;

/**
 * Enum representing the different command types supported by the drone DSL.
 */
public enum DroneCommandType {
    TAKEOFF("takeOff"),
    LAND("land"),
    MOVE("move"),
    MOVE_PATH("movePath"),
    MOVE_CIRCLE("moveCircle"),
    HOOVER("hoover"),
    LIGHTS_ON("lightsOn"),
    LIGHTS_OFF("lightsOff"),
    BLINK("blink"),
    UNKNOWN("UNKNOWN");

    private final String dslName;

    DroneCommandType(String dslName) {
        this.dslName = dslName;
    }

    public String getDslName() {
        return dslName;
    }

    /**
     * Converts DSL function name to command type.
     *
     * @param dslName the DSL function name
     * @return the corresponding DroneCommandType
     */
    public static DroneCommandType fromDslName(String dslName) {
        for (DroneCommandType type : values()) {
            if (type.dslName.equals(dslName)) {
                return type;
            }
        }
        return UNKNOWN;
    }
}
