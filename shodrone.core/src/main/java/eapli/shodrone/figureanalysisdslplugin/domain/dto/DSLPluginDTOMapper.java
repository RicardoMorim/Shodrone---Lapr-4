package eapli.shodrone.figureanalysisdslplugin.domain.dto;

import eapli.shodrone.figureanalysisdslplugin.domain.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper for converting DSL Plugin domain entities to DTOs.
 */
public class DSLPluginDTOMapper {


    /**
     * To validation result dto dsl validation result dto.
     *
     * @param result the result
     * @return the dsl validation result dto
     */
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