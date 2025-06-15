package eapli.shodrone.figureanalysisdslplugin.services;

import eapli.shodrone.figureanalysisdslplugin.domain.*;
import eapli.shodrone.figureanalysisdslplugin.domain.visitor.FigureDSLListener;
import eapli.shodrone.figureanalysisdslplugin.domain.visitor.FigureDSLVisitor;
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

    /**
     * Instantiates a new Dsl analyzer facade.
     */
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

        try {
            ParseResult parseResult = parseInternal(dslCode);

            if (!parseResult.getErrors().isEmpty()) { // ANTLR syntax errors
                // for pure syntax errors, no figure or semantic warnings are available yet.
                return DSLValidationResult.failure(parseResult.getErrors());
            }

            // reset the visitor's state (errors, warnings, symbol tables) before reuse.
            this.visitor.reset();

            // semantic analysis
            ParsedFigure parsedFigure = visitor.extractFigure(parseResult.getParseTree());
            List<ValidationError> semanticErrors = visitor.getErrors();
            List<ValidationWarning> warnings = visitor.getWarnings(); // includes warnings from semantic pass

            if (!semanticErrors.isEmpty()) {
                // semantic errors found. return failure with all available information.
                return DSLValidationResult.failure(parsedFigure, semanticErrors, warnings);
            }

            // no syntax or semantic errors.
            return DSLValidationResult.success(parsedFigure, warnings);

        } catch (Exception e) {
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
        CharStream input = CharStreams.fromString(dslCode);

        figureLexer lexer = new figureLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);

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

        /**
         * Instantiates a new Parse result.
         *
         * @param parseTree the parse tree
         * @param errors    the errors
         */
        public ParseResult(ParseTree parseTree, List<ValidationError> errors) {
            this.parseTree = parseTree;
            this.errors = errors;
        }

        /**
         * Gets parse tree.
         *
         * @return the parse tree
         */
        public ParseTree getParseTree() {
            return parseTree;
        }

        /**
         * Gets errors.
         *
         * @return the errors
         */
        public List<ValidationError> getErrors() {
            return errors;
        }
    }
}