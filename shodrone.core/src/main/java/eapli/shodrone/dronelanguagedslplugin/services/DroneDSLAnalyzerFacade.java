package eapli.shodrone.dronelanguagedslplugin.services;

import eapli.shodrone.dronelanguagedslplugin.domain.*;

import java.util.List;

/**
 * Facade interface for drone DSL analysis operations.
 * Provides a clean API for validating, parsing, and interpreting drone DSL code.
 */
public interface DroneDSLAnalyzerFacade {

    /**
     * Validates the syntax and semantics of drone DSL code.
     *
     * @param dslCode the drone DSL code to validate
     * @return validation result containing errors, warnings, and parsed data
     */
    DroneValidationResult validateSyntax(String dslCode);

    /**
     * Parses drone DSL code into a structured drone script representation.
     *
     * @param dslCode the drone DSL code to parse
     * @return parsed drone script data
     * @throws IllegalArgumentException if the DSL code is invalid
     */
    ParsedDroneScript parseDroneScript(String dslCode);

    /**
     * Interprets drone DSL code and extracts executable commands.
     *
     * @param dslCode the drone DSL code to interpret
     * @return list of executable drone commands
     * @throws IllegalArgumentException if the DSL code is invalid
     */
    List<DroneCommand> interpretCommands(String dslCode);

    /**
     * Detects the drone type from the DSL code.
     *
     * @param dslCode the drone DSL code to analyze
     * @return the detected drone type, or null if detection fails
     */
    DroneType detectDroneType(String dslCode);

    /**
     * Gets the version strategy for the given drone type.
     *
     * @param droneType the drone type
     * @return the corresponding version strategy
     */
    DroneVersionStrategy getVersionStrategy(DroneType droneType);

    /**
     * Checks if the analyzer is properly configured and ready to use.
     *
     * @return true if the analyzer is ready, false otherwise
     */
    boolean isReady();
}
