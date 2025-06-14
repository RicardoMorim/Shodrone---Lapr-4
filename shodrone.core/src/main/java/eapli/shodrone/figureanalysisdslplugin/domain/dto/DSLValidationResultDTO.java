package eapli.shodrone.figureanalysisdslplugin.domain.dto;

import java.util.List;

/**
 * Data Transfer Object for DSL validation results.
 */
public class DSLValidationResultDTO {

    public final boolean isValid;
    public final List<String> errors;
    public final List<String> warnings;
    public final List<String> parsedCommands;
    public final int commandCount;

    public DSLValidationResultDTO(boolean isValid, List<String> errors, List<String> warnings,
                                  List<String> parsedCommands, int commandCount) {
        this.isValid = isValid;
        this.errors = errors;
        this.warnings = warnings;
        this.parsedCommands = parsedCommands;
        this.commandCount = commandCount;
    }

    @Override
    public String toString() {
        return String.format("ValidationResult[valid=%s, errors=%d, warnings=%d, commands=%d]",
                isValid, errors.size(), warnings.size(), commandCount);
    }
}