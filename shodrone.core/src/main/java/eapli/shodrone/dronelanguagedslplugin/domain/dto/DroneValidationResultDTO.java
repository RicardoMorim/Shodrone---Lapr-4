package eapli.shodrone.dronelanguagedslplugin.domain.dto;

import java.util.List;

/**
 * Data Transfer Object for drone DSL validation results.
 */
public class DroneValidationResultDTO {

    /**
     * The Is valid.
     */
    public final boolean isValid;
    /**
     * The Errors.
     */
    public final List<String> errors;
    /**
     * The Warnings.
     */
    public final List<String> warnings;
    /**
     * The Parsed commands.
     */
    public final List<String> parsedCommands;
    /**
     * The Command count.
     */
    public final int commandCount;
    /**
     * The Drone type.
     */
    public final String droneType;
    /**
     * The Version.
     */
    public final String version;

    /**
     * Instantiates a new Drone validation result dto.
     *
     * @param isValid        the is valid
     * @param errors         the errors
     * @param warnings       the warnings
     * @param parsedCommands the parsed commands
     * @param commandCount   the command count
     * @param droneType      the drone type
     * @param version        the version
     */
    public DroneValidationResultDTO(boolean isValid, List<String> errors, List<String> warnings,
                                    List<String> parsedCommands, int commandCount, 
                                    String droneType, String version) {
        this.isValid = isValid;
        this.errors = errors;
        this.warnings = warnings;
        this.parsedCommands = parsedCommands;
        this.commandCount = commandCount;
        this.droneType = droneType;
        this.version = version;
    }

    @Override
    public String toString() {
        return String.format("DroneValidationResult[valid=%s, errors=%d, warnings=%d, commands=%d, type=%s, version=%s]",
                isValid, errors.size(), warnings.size(), commandCount, droneType, version);
    }
}
