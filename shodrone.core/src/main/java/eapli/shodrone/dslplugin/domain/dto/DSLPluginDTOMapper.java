package eapli.shodrone.dslplugin.domain.dto;

import eapli.shodrone.dslplugin.domain.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * Mapper for converting DSL Plugin domain entities to DTOs.
 */
public class DSLPluginDTOMapper {


    public DSLValidationResultDTO toValidationResultDTO(DSLValidationResult result) {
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

        if (result.getParsedFigure() != null) {
            commandStrings = result.getParsedFigure().getCommands().stream()
                    .map(Command::toString)
                    .collect(Collectors.toList());
            commandCount = result.getParsedFigure().getCommandCount();
        }

        return new DSLValidationResultDTO(
                result.isValid(),
                errorMessages,
                warningMessages,
                commandStrings,
                commandCount
        );
    }
}