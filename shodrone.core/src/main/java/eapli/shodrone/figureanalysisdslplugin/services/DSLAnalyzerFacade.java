package eapli.shodrone.figureanalysisdslplugin.services;


import eapli.shodrone.figureanalysisdslplugin.domain.Command;
import eapli.shodrone.figureanalysisdslplugin.domain.DSLValidationResult;
import eapli.shodrone.figureanalysisdslplugin.domain.ParsedFigure;

import java.util.List;

/**
 * Facade interface for DSL analysis operations.
 * Provides a clean API for validating, parsing, and interpreting DSL code.
 */
public interface DSLAnalyzerFacade {

    /**
     * Validates the syntax and semantics of DSL code.
     *
     * @param dslCode the DSL code to validate
     * @return validation result containing errors, warnings, and parsed data
     */
    DSLValidationResult validateSyntax(String dslCode);

    /**
     * Parses DSL code into a structured figure representation.
     *
     * @param dslCode the DSL code to parse
     * @return parsed figure data
     * @throws IllegalArgumentException if the DSL code is invalid
     */
    ParsedFigure parseFigure(String dslCode);

    /**
     * Interprets DSL code and extracts executable commands.
     *
     * @param dslCode the DSL code to interpret
     * @return list of executable commands
     * @throws IllegalArgumentException if the DSL code is invalid
     */
    List<Command> interpretCommands(String dslCode);

    /**
     * Checks if the analyzer is properly configured and ready to use.
     *
     * @return true if the analyzer is ready, false otherwise
     */
    boolean isReady();
}