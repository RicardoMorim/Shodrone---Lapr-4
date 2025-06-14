package eapli.shodrone.dronelanguagedslplugin.domain;

/**
 * Factory for creating drone version strategies based on drone type.
 */
public class DroneVersionStrategyFactory {

    /**
     * Creates the appropriate strategy for the given drone type.
     *
     * @param droneType the drone type
     * @return the corresponding strategy implementation
     * @throws IllegalArgumentException if the drone type is not supported
     */
    public static DroneVersionStrategy createStrategy(DroneType droneType) {
        switch (droneType) {
            case DRONE_ONE:
                return new DroneOneStrategy();
            case DRONE_TWO:
                return new DroneTwoStrategy();
            default:
                throw new IllegalArgumentException("Unsupported drone type: " + droneType);
        }
    }

    /**
     * Detects the drone type from DSL text and creates the appropriate strategy.
     *
     * @param droneTypeText the drone type text from DSL
     * @return the corresponding strategy implementation
     * @throws IllegalArgumentException if the drone type text is not recognized
     */
    public static DroneVersionStrategy createStrategy(String droneTypeText) {
        DroneType droneType = DroneType.fromDslName(droneTypeText);
        return createStrategy(droneType);
    }
}
