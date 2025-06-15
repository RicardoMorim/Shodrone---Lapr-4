package eapli.shodrone.dronelanguagedslplugin.domain;

import org.aspectj.apache.bcel.classfile.Unknown;

/**
 * Enum representing the different drone types supported by the DSL.
 */
public enum DroneType {
    /**
     * Drone one drone type.
     */
    DRONE_ONE("DroneOne", "0.86"),
    /**
     * Drone two drone type.
     */
    DRONE_TWO("DroneTwo", "0.666"),
    /**
     * Unknown drone type.
     */
    UNKNOWN( "Unknown", "Unknown");

    private final String dslName;
    private final String expectedVersion;

    DroneType(String dslName, String expectedVersion) {
        this.dslName = dslName;
        this.expectedVersion = expectedVersion;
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
     * Gets expected version.
     *
     * @return the expected version
     */
    public String getExpectedVersion() {
        return expectedVersion;
    }

    /**
     * From dsl name drone type.
     *
     * @param droneTypeText the drone type text
     * @return the drone type
     */
    public static DroneType fromDslName(String droneTypeText) {
        for (DroneType type : values()) {
            if (type.dslName.equals(droneTypeText)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown drone type: " + droneTypeText);
    }

    /**
     * Validates that the given version matches this drone type's expected version.
     *
     * @param version the version
     * @return the boolean
     */
    public boolean isValidVersion(String version) {
        return this.expectedVersion.equals(version);
    }
}
