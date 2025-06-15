package eapli.shodrone.figureanalysisdslplugin.domain.dto;

import java.util.List;

/**
 * Data Transfer Object for DSL validation results.
 */
public class DSLValidationResultDTO {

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
     * Instantiates a new Dsl validation result dto.
     *
     * @param isValid        the is valid
     * @param errors         the errors
     * @param warnings       the warnings
     * @param parsedCommands the parsed commands
     * @param commandCount   the command count
     */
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