package eapli.shodrone.dronelanguagedslplugin.domain;

/**
 * Enum representing the different variable types supported by the drone DSL.
 * Handles version-specific type differences (Position vs Point).
 */
public enum DroneVariableType {
    /**
     * Position drone variable type.
     */
    POSITION("Position"),    // DroneOne only
    /**
     * Point drone variable type.
     */
    POINT("Point"),         // DroneTwo only
    /**
     * Vector drone variable type.
     */
    VECTOR("Vector"),       // Both versions
    /**
     * Linear velocity drone variable type.
     */
    LINEAR_VELOCITY("LinearVelocity"),   // Both versions
    /**
     * Angular velocity drone variable type.
     */
    ANGULAR_VELOCITY("AngularVelocity"), // Both versions
    /**
     * Distance drone variable type.
     */
    DISTANCE("Distance"),   // Both versions
    /**
     * Time drone variable type.
     */
    TIME("Time");          // Both versions

    private final String dslName;

    DroneVariableType(String dslName) {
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
     * Converts DSL type name to variable type.
     *
     * @param dslName the DSL type name
     * @return the corresponding DroneVariableType
     * @throws IllegalArgumentException if the type is not recognized
     */
    public static DroneVariableType fromDslName(String dslName) {
        for (DroneVariableType type : values()) {
            if (type.dslName.equals(dslName)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown variable type: " + dslName);
    }

    /**
     * Checks if this type is supported by the given drone type.
     *
     * @param droneType the drone type to check compatibility with
     * @return true if the type is supported, false otherwise
     */
    public boolean isSupportedBy(DroneType droneType) {
        switch (this) {
            case POSITION:
                return droneType == DroneType.DRONE_ONE;
            case POINT:
                return droneType == DroneType.DRONE_TWO;
            case VECTOR:
            case LINEAR_VELOCITY:
            case ANGULAR_VELOCITY:
            case DISTANCE:
            case TIME:
                return true; // Supported by both
            default:
                return false;
        }
    }
}
