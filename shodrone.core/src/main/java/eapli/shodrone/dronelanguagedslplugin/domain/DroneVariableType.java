package eapli.shodrone.dronelanguagedslplugin.domain;

/**
 * Enum representing the different variable types supported by the drone DSL.
 * Handles version-specific type differences (Position vs Point).
 */
public enum DroneVariableType {
    POSITION("Position"),    // DroneOne only
    POINT("Point"),         // DroneTwo only  
    VECTOR("Vector"),       // Both versions
    LINEAR_VELOCITY("LinearVelocity"),   // Both versions
    ANGULAR_VELOCITY("AngularVelocity"), // Both versions
    DISTANCE("Distance"),   // Both versions
    TIME("Time");          // Both versions

    private final String dslName;

    DroneVariableType(String dslName) {
        this.dslName = dslName;
    }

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
