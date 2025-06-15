package eapli.shodrone.dronelanguagedslplugin.domain.dto;

import java.util.List;

/**
 * Data Transfer Object for drone DSL validation results.
 */
public class DroneValidationResultDTO {

    public final boolean isValid;
    public final List<String> errors;
    public final List<String> warnings;
    public final List<String> parsedCommands;
    public final int commandCount;
    public final String droneType;
    public final String version;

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
