package eapli.shodrone.dslplugin.services;

import eapli.shodrone.dslplugin.domain.*;
import eapli.shodrone.dslplugin.domain.visitor.FigureDSLListener;
import eapli.shodrone.dslplugin.domain.visitor.FigureDSLVisitor;
import lapr4.g4.generated.figure.figureLexer;
import lapr4.g4.generated.figure.figureParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of DSL analyzer facade using ANTLR components.
 */
public class DSLAnalyzerFacadeImpl implements DSLAnalyzerFacade {

    private final FigureDSLVisitor visitor;
    private final FigureDSLListener listener;

    public DSLAnalyzerFacadeImpl() {
        this.visitor = new FigureDSLVisitor();
        this.listener = new FigureDSLListener();
    }

    @Override
    public DSLValidationResult validateSyntax(String dslCode) {
        if (dslCode == null || dslCode.trim().isEmpty()) {
            ValidationError error = new ValidationError(1, 1, "DSL code cannot be empty", ErrorType.SYNTAX_ERROR);
            return DSLValidationResult.failure(error);
        }

        // Note: It is assumed that the FigureDSLVisitor instance ('this.visitor')
        // correctly manages its internal state (errors, warnings, symbol tables)
        // for each validation run. This typically means clearing previous state
        // before or at the start of the 'extractFigure' call.

        try {
            ParseResult parseResult = parseInternal(dslCode);

            if (!parseResult.getErrors().isEmpty()) { // ANTLR syntax errors
                // For pure syntax errors, no figure or semantic warnings are available yet.
                return DSLValidationResult.failure(parseResult.getErrors());
            }

            // Reset the visitor's state (errors, warnings, symbol tables) before reuse.
            // This assumes FigureDSLVisitor has a public 'reset()' method.
            // If not, such a method should be added to FigureDSLVisitor.
            this.visitor.reset();

            // Perform semantic analysis
            ParsedFigure parsedFigure = visitor.extractFigure(parseResult.getParseTree());
            List<ValidationError> semanticErrors = visitor.getErrors();
            List<ValidationWarning> warnings = visitor.getWarnings(); // Includes warnings from semantic pass

            if (!semanticErrors.isEmpty()) {
                // Semantic errors found. Return failure with all available information.
                // This relies on DSLValidationResult having a method like:
                // static DSLValidationResult failure(ParsedFigure figure, List<ValidationError> errors, List<ValidationWarning> warnings)
                // If such a method doesn't exist, DSLValidationResult should be updated to support this.
                return DSLValidationResult.failure(parsedFigure, semanticErrors, warnings);
            }

            // No syntax or semantic errors.
            return DSLValidationResult.success(parsedFigure, warnings);

        } catch (Exception e) {
            // Catch unexpected exceptions during the validation process
            ValidationError error = new ValidationError(1, 1,
                    "Unexpected error during validation: " + e.getMessage(), ErrorType.SYNTAX_ERROR);
            return DSLValidationResult.failure(error);
        }
    }

    @Override
    public ParsedFigure parseFigure(String dslCode) {
        DSLValidationResult result = validateSyntax(dslCode);
        if (!result.isValid()) {
            throw new IllegalArgumentException("Invalid DSL code: " + formatErrors(result.getErrors()));
        }
        return result.getParsedFigure();
    }

    @Override
    public List<Command> interpretCommands(String dslCode) {
        ParsedFigure figure = parseFigure(dslCode);
        return figure.getCommands();
    }

    @Override
    public boolean isReady() {
        return visitor != null && listener != null;
    }

    private ParseResult parseInternal(String dslCode) {
        // Create input stream
        CharStream input = CharStreams.fromString(dslCode);

        // Create lexer
        figureLexer lexer = new figureLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);

        // Create parser
        figureParser parser = new figureParser(tokens);

        // Custom error handling
        List<ValidationError> errors = new ArrayList<>();
        parser.removeErrorListeners();
        parser.addErrorListener(new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                    int line, int charPositionInLine, String msg, RecognitionException e) {
                ValidationError error = new ValidationError(line, charPositionInLine, msg, ErrorType.SYNTAX_ERROR);
                errors.add(error);
            }
        });

        // Parse starting from the 'start' rule
        ParseTree tree = parser.start();

        return new ParseResult(tree, errors);
    }

    private String formatErrors(List<ValidationError> errors) {
        StringBuilder sb = new StringBuilder();
        for (ValidationError error : errors) {
            if (sb.length() > 0) sb.append("; ");
            sb.append(error.toString());
        }
        return sb.toString();
    }

    /**
     * Internal class to hold parse results.
     */
    private static class ParseResult {
        private final ParseTree parseTree;
        private final List<ValidationError> errors;

        public ParseResult(ParseTree parseTree, List<ValidationError> errors) {
            this.parseTree = parseTree;
            this.errors = errors;
        }

        public ParseTree getParseTree() {
            return parseTree;
        }

        public List<ValidationError> getErrors() {
            return errors;
        }
    }
}