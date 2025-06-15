package eapli.shodrone.dronelanguagedslplugin.services;

import eapli.shodrone.dronelanguagedslplugin.domain.*;
import eapli.shodrone.dronelanguagedslplugin.domain.listener.DroneDSLListener;
import eapli.shodrone.dronelanguagedslplugin.domain.listener.DroneErrorListener;
import eapli.shodrone.dronelanguagedslplugin.domain.visitor.DroneDSLVisitor;
import eapli.shodrone.figureanalysisdslplugin.domain.ErrorType;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationError;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationWarning;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.PredictionMode;
import org.antlr.v4.runtime.tree.*;
import lapr4.g4.generated.drone.droneLexer;
import lapr4.g4.generated.drone.droneParser;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Implementation of drone DSL analyzer facade using ANTLR components.
 */
public class DroneDSLAnalyzerFacadeImpl implements DroneDSLAnalyzerFacade {

    private final DroneDSLVisitor visitor;
    private final DroneDSLListener listener;
    private final Map<DroneType, DroneVersionStrategy> strategies;

    /**
     * Instantiates a new Drone dsl analyzer facade.
     */
    public DroneDSLAnalyzerFacadeImpl() {
        this.visitor = new DroneDSLVisitor();
        this.listener = new DroneDSLListener();
        this.strategies = new HashMap<>();
        
        // Initialize strategies
        this.strategies.put(DroneType.DRONE_ONE, new DroneOneStrategy());
        this.strategies.put(DroneType.DRONE_TWO, new DroneTwoStrategy());
    }

    @Override
    public DroneValidationResult validateSyntax(String dslCode) {
        if (dslCode == null || dslCode.trim().isEmpty()) {
            ValidationError error = new ValidationError(1, 1, 
                    "Drone DSL code cannot be empty", ErrorType.SYNTAX_ERROR);
            return DroneValidationResult.failure(error);
        }

        try {
            ParseResult parseResult = parseInternal(dslCode);

            if (!parseResult.getErrors().isEmpty()) {
                // Pure syntax errors, no semantic analysis possible yet
                return DroneValidationResult.failure(parseResult.getErrors());
            }

            // Reset the visitor's state before reuse
            this.visitor.reset();

            // Semantic analysis
            ParsedDroneScript parsedScript = visitor.extractDroneScript(parseResult.getParseTree());
            List<ValidationError> semanticErrors = visitor.getErrors();
            List<ValidationWarning> warnings = visitor.getWarnings();

            if (!semanticErrors.isEmpty()) {
                // Semantic errors found, return failure with all available information
                return DroneValidationResult.failure(parsedScript, semanticErrors, warnings);
            }

            // No syntax or semantic errors
            return DroneValidationResult.success(parsedScript, warnings);

        } catch (Exception e) {
            ValidationError error = new ValidationError(1, 1,
                    "Unexpected error during validation: " + e.getMessage(), ErrorType.SYNTAX_ERROR);
            return DroneValidationResult.failure(error);
        }
    }

    @Override
    public ParsedDroneScript parseDroneScript(String dslCode) {
        DroneValidationResult result = validateSyntax(dslCode);
        if (!result.isValid()) {
            throw new IllegalArgumentException("Invalid drone DSL code: " + formatErrors(result.getErrors()));
        }
        return result.getParsedScript();
    }

    @Override
    public List<DroneCommand> interpretCommands(String dslCode) {
        ParsedDroneScript script = parseDroneScript(dslCode);
        return script.getCommands();
    }

    @Override
    public DroneType detectDroneType(String dslCode) {
        // Quick regex-based detection for drone type
        Pattern pattern = Pattern.compile("(DroneOne|DroneTwo)\\s+programming\\s+language\\s+version");
        Matcher matcher = pattern.matcher(dslCode);
        
        if (matcher.find()) {
            String droneTypeText = matcher.group(1);
            try {
                return DroneType.fromDslName(droneTypeText);
            } catch (IllegalArgumentException e) {
                return null;
            }
        }
        return null;
    }

    @Override
    public DroneVersionStrategy getVersionStrategy(DroneType droneType) {
        return strategies.get(droneType);
    }

    @Override
    public boolean isReady() {
        return visitor != null && listener != null && !strategies.isEmpty();
    }

    /**
     * Internal parsing method that handles ANTLR parsing with error collection.
     */
    private ParseResult parseInternal(String dslCode) {
        CharStream input = CharStreams.fromString(dslCode);
        droneLexer lexer = new droneLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        droneParser parser = new droneParser(tokens);

        List<ValidationError> errors = new ArrayList<>();

        // Use enhanced error listener
        parser.removeErrorListeners();
        parser.addErrorListener(new DroneErrorListener(errors));

        // Enable error recovery
        parser.getInterpreter().setPredictionMode(PredictionMode.LL_EXACT_AMBIG_DETECTION);

        ParseTree tree = parser.start();
        return new ParseResult(tree, errors);
    }

    /**
     * Formats validation errors into a single string.
     */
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
