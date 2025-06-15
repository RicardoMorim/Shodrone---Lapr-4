package eapli.shodrone.dronelanguagedslplugin.domain;

/**
 * Enum representing the different command types supported by the drone DSL.
 */
public enum DroneCommandType {
    /**
     * Takeoff drone command type.
     */
    TAKEOFF("takeOff"),
    /**
     * Land drone command type.
     */
    LAND("land"),
    /**
     * Move drone command type.
     */
    MOVE("move"),
    /**
     * Move path drone command type.
     */
    MOVE_PATH("movePath"),
    /**
     * Move circle drone command type.
     */
    MOVE_CIRCLE("moveCircle"),
    /**
     * Hoover drone command type.
     */
    HOOVER("hoover"),
    /**
     * Lights on drone command type.
     */
    LIGHTS_ON("lightsOn"),
    /**
     * Lights off drone command type.
     */
    LIGHTS_OFF("lightsOff"),
    /**
     * Blink drone command type.
     */
    BLINK("blink"),
    /**
     * Unknown drone command type.
     */
    UNKNOWN("UNKNOWN");

    private final String dslName;

    DroneCommandType(String dslName) {
        this.dslName = dslName;
    }

    /**
     * Gets dsl name.
     *
     * @return the dsl name
     */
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
