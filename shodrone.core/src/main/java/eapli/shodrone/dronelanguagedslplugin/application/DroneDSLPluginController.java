package eapli.shodrone.dronelanguagedslplugin.application;

import eapli.shodrone.dronelanguagedslplugin.domain.dto.DroneValidationResultDTO;

/**
 * Controller interface for Drone DSL Plugin management operations.
 * Defines the contract for testing drone DSL scripts.
 */
public interface DroneDSLPluginController {

    /**
     * Tests drone DSL code against the plugin's grammar and validation rules.
     * Supports both DroneOne and DroneTwo versions with version-specific validation.
     *
     * @param dslCode the drone DSL code to test
     * @return validation result containing errors, warnings, parsed commands, and metadata
     * @throws IllegalArgumentException if the DSL code is null or empty
     * @throws RuntimeException         if validation fails due to system errors
     */
    DroneValidationResultDTO testDroneDSLCode(String dslCode);
}
