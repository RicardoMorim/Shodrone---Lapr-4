package eapli.shodrone.dronelanguagedslplugin.domain;

import org.aspectj.apache.bcel.classfile.Unknown;

/**
 * Enum representing the different drone types supported by the DSL.
 */
public enum DroneType {
    DRONE_ONE("DroneOne", "0.86"),
    DRONE_TWO("DroneTwo", "0.666"),
    UNKNOWN( "Unknown", "Unknown");

    private final String dslName;
    private final String expectedVersion;

    DroneType(String dslName, String expectedVersion) {
        this.dslName = dslName;
        this.expectedVersion = expectedVersion;
    }

    public String getDslName() {
        return dslName;
    }

    public String getExpectedVersion() {
        return expectedVersion;
    }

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
     */
    public boolean isValidVersion(String version) {
        return this.expectedVersion.equals(version);
    }
}
