package eapli.shodrone.figureanalysisdslplugin.domain;

/**
 * The enum Command type.
 */
public enum CommandType {
    /**
     * Move command type.
     */
    MOVE("move"),
    /**
     * Rotate command type.
     */
    ROTATE("rotate"),
    /**
     * Lights on command type.
     */
    LIGHTS_ON("lightsOn"),
    /**
     * Lights off command type.
     */
    LIGHTS_OFF("lightsOff"),
    /**
     * Pause command type.
     */
    PAUSE("pause"),
    /**
     * Move pos command type.
     */
    MOVE_POS("movePos"),
    /**
     * Before block command type.
     */
    BEFORE_BLOCK("before"),
    /**
     * Group block command type.
     */
    GROUP_BLOCK("group"),
    /**
     * Unknown command type.
     */
    UNKNOWN("UNKNOWN"),
    /**
     * After block command type.
     */
    AFTER_BLOCK("after");


    private final String dslName;

    CommandType(String dslName) {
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
     * From dsl name command type.
     *
     * @param dslName the dsl name
     * @return the command type
     */
    public static CommandType fromDslName(String dslName) {
        for (CommandType type : values()) {
            if (type.dslName.equals(dslName)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown command type: " + dslName);
    }
}