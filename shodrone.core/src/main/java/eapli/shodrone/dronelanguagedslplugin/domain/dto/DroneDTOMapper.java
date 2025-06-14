package eapli.shodrone.dronelanguagedslplugin.domain.dto;

import eapli.shodrone.dronelanguagedslplugin.domain.*;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationError;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationWarning;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper for converting Drone DSL Plugin domain entities to DTOs.
 */
public class DroneDTOMapper {

    /**
     * Converts a DroneValidationResult domain object to a DroneValidationResultDTO.
     *
     * @param result the domain validation result
     * @return the corresponding DTO, or null if input is null
     */
    public DroneValidationResultDTO toValidationResultDTO(DroneValidationResult result) {
        if (result == null) {
            return null;
        }

        List<String> errorMessages = result.getErrors().stream()
                .map(ValidationError::toString)
                .collect(Collectors.toList());

        List<String> warningMessages = result.getWarnings().stream()
                .map(ValidationWarning::toString)
                .collect(Collectors.toList());

        List<String> commandStrings = new ArrayList<>();
        int commandCount = 0;
        String droneType = "UNKNOWN";
        String version = "UNKNOWN";

        if (result.getParsedScript() != null) {
            ParsedDroneScript script = result.getParsedScript();
            
            commandStrings = script.getCommands().stream()
                    .map(DroneCommand::toString)
                    .collect(Collectors.toList());
            
            commandCount = script.getCommandCount();
            
            if (script.getDroneType() != null) {
                droneType = script.getDroneType().toString();
            }
            
            if (script.getVersion() != null) {
                version = script.getVersion();
            }
        }

        return new DroneValidationResultDTO(
                result.isValid(),
                errorMessages,
                warningMessages,
                commandStrings,
                commandCount,
                droneType,
                version
        );
    }
}
