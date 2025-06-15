package eapli.shodrone.dronelanguagedslplugin.domain.visitor;

import eapli.shodrone.dronelanguagedslplugin.domain.*;
import eapli.shodrone.figureanalysisdslplugin.domain.ErrorType;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationError;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationWarning;
import lapr4.g4.generated.drone.droneBaseVisitor;
import lapr4.g4.generated.drone.droneParser;
import org.antlr.v4.runtime.tree.ParseTree;

import java.util.*;

/**
 * Custom visitor for drone DSL parsing and semantic analysis.
 * Extends the ANTLR-generated base visitor to provide domain-specific
 * functionality.
 */
public class DroneDSLVisitor extends droneBaseVisitor<Void> {

    private DroneType droneType;
    private String version;
    private DroneVersionStrategy versionStrategy;
    private final List<DroneCommand> commands;
    private final Map<String, Object> variables;
    private final Map<String, DroneVariableType> variableTypes;
    private final Map<String, Integer> declarationOrder;
    private final List<ValidationError> errors;
    private final List<ValidationWarning> warnings;
    private int declarationCounter = 0;

    /**
     * Instantiates a new Drone dsl visitor.
     */
    public DroneDSLVisitor() {
        this.commands = new ArrayList<>();
        this.variables = new HashMap<>();
        this.variableTypes = new HashMap<>();
        this.declarationOrder = new HashMap<>();
        this.errors = new ArrayList<>();
        this.warnings = new ArrayList<>();
    }

    /**
     * Resets the visitor's internal state, clearing all accumulated data.
     * This should be called before processing a new DSL script.
     */
    public void reset() {
        commands.clear();
        variables.clear();
        variableTypes.clear();
        declarationOrder.clear();
        errors.clear();
        warnings.clear();
        this.droneType = null;
        this.version = null;
        this.versionStrategy = null;
        this.declarationCounter = 0;
    }

    /**
     * Extracts a parsed drone script from the parse tree.
     *
     * @param tree the tree
     * @return the parsed drone script
     */
    public ParsedDroneScript extractDroneScript(ParseTree tree) {
        reset();
        visit(tree);
        System.out.println("DEBUG: Final drone type: " + droneType);
        System.out.println("DEBUG: Final version: " + version);
        System.out.println("DEBUG: Variables declared: " + variables.keySet());
        System.out.println("DEBUG: Errors found: " + errors.size());

        return new ParsedDroneScript(droneType, version, commands, variables, variableTypes);
    }

    /**
     * Gets validation errors collected during parsing.
     *
     * @return the errors
     */
    public List<ValidationError> getErrors() {
        return new ArrayList<>(errors);
    }

    /**
     * Gets validation warnings collected during parsing.
     *
     * @return the warnings
     */
    public List<ValidationWarning> getWarnings() {
        return new ArrayList<>(warnings);
    }

    @Override
    public Void visitStart(droneParser.StartContext ctx) {
        if (ctx.script() != null) {
            visit(ctx.script());
        }
        return null;
    }

    @Override
    public Void visitScript(droneParser.ScriptContext ctx) {
        System.out.println("DEBUG: visitScript() called");

        // Explicitly visit version first
        if (ctx.version() != null) {
            System.out.println("DEBUG: Version context found, visiting...");
            visitVersion(ctx.version());
        } else {
            System.out.println("DEBUG: No version context found!");
        }

        // Visit declarations
        if (ctx.declaration() != null) {
            for (droneParser.DeclarationContext declCtx : ctx.declaration()) {
                visitDeclaration(declCtx);
            }
        }

        // Visit instructions
        if (ctx.instructions() != null) {
            visitInstructions(ctx.instructions());
        }

        return null;
    }

    @Override
    public Void visitVersion(droneParser.VersionContext ctx) {
        System.out.println("DEBUG: visitVersion() called!"); // Add this debug line

        String droneTypeText = ctx.DRONETYPE().getText();
        String versionText = ctx.NUMBER() != null ? ctx.NUMBER().getText() : ctx.NEGATIVE().getText();

        System.out.println("DEBUG: Raw drone type: " + droneTypeText);
        System.out.println("DEBUG: Raw version: " + versionText);

        try {
            this.droneType = DroneType.fromDslName(droneTypeText);
            this.versionStrategy = DroneVersionStrategyFactory.createStrategy(droneType);

            // Validate version number matches expected version
            if (!droneType.getExpectedVersion().equals(versionText)) {
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        String.format("Invalid version '%s' for %s. Expected version: %s",
                                versionText, droneTypeText, droneType.getExpectedVersion()),
                        ErrorType.VERSION_MISMATCH
                ));
            }

            this.version = versionText;

            System.out.println("DEBUG: Successfully set droneType=" + droneType + ", version=" + version);

        } catch (IllegalArgumentException e) {
            System.out.println("DEBUG: Error setting drone type: " + e.getMessage());
            errors.add(new ValidationError(
                    ctx.getStart().getLine(),
                    ctx.getStart().getCharPositionInLine(),
                    "Unknown drone type: " + droneTypeText,
                    ErrorType.INVALID_DRONE_TYPE
            ));
        }

        return null;
    }

    @Override
    public Void visitDeclaration(droneParser.DeclarationContext ctx) {
        String typeName = ctx.TYPE().getText();
        String varName = ctx.VARNAME().getText();

        // Validate type compatibility
        if (versionStrategy != null && !versionStrategy.isValidType(typeName)) {
            errors.add(new ValidationError(
                    ctx.getStart().getLine(),
                    ctx.getStart().getCharPositionInLine(),
                    String.format("Type '%s' is not supported by %s version %s",
                            typeName, droneType.getDslName(), version),
                    ErrorType.INVALID_VARIABLE_TYPE));
        }

        // Store variable type
        variableTypes.put(varName, DroneVariableType.fromDslName(typeName));

        // NOW USE THE EXISTING FUNCTION TO EVALUATE AND STORE VALUE
        if (ctx.value() != null) {
            Object value = evaluateValue(ctx.value());
            if (value != null) {
                variables.put(varName, value);
            }
        }

        return null;
    }

    @Override
    public Void visitInstructions(droneParser.InstructionsContext ctx) {
        if (ctx.instruction() != null) {
            for (droneParser.InstructionContext instrCtx : ctx.instruction()) {
                visit(instrCtx);
            }
        }
        return null;
    }

    @Override
    public Void visitInstruction(droneParser.InstructionContext ctx) {
        if (ctx.functionCall() != null) {
            visit(ctx.functionCall());
        }
        return null;
    }

    @Override
    public Void visitFunctionCall(droneParser.FunctionCallContext ctx) {
        String functionName = ctx.FNAME().getText();

        // Validate function availability
        if (versionStrategy != null && !versionStrategy.isValidFunction(functionName)) {
            errors.add(new ValidationError(
                    ctx.getStart().getLine(),
                    ctx.getStart().getCharPositionInLine(),
                    String.format("Function '%s' is not supported by %s version %s",
                            functionName, droneType.getDslName(), version),
                    ErrorType.UNSUPPORTED_FUNCTION));
        }

        // USE THE EXISTING FUNCTION TO EVALUATE ARGUMENTS
        List<Object> args = ctx.args() != null ? evaluateArgs(ctx.args()) : Collections.emptyList();

        // Enhanced parameter validation with actual values
        validateFunctionParameters(ctx, functionName);

        // Create and store command using the existing args variable
        DroneCommand command = createDroneCommand(functionName, args, ctx);
        commands.add(command);

        return null;
    }

    private Object evaluateArgWithErrorRecovery(droneParser.ArgContext ctx) {
        if (ctx.VARNAME() != null) {
            String varName = ctx.VARNAME().getText();

            // Check if variable was declared
            if (!variableTypes.containsKey(varName)) {
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        String.format(
                                "Variable '%s' is not declared. Did you forget to declare it with a type like 'Position %s = (0,0,0);'?",
                                varName, varName),
                        ErrorType.UNDEFINED_VARIABLE));
                return null; // Continue parsing despite error
            }

            // Check if variable was initialized
            Object value = variables.get(varName);
            if (value == null) {
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        String.format(
                                "Variable '%s' is declared but not initialized. You need to assign a value to it.",
                                varName),
                        ErrorType.UNDEFINED_VARIABLE));
                return null;
            }

            return value;
        }

        // Handle other argument types...
        return evaluateArg(ctx);
    }

    private DroneCommand createDroneCommand(String functionName, List<Object> args,
            droneParser.FunctionCallContext ctx) {
        Map<String, Object> parameters = new HashMap<>();

        // Map arguments to parameter names based on function
        switch (functionName) {
            case "takeOff":
                if (args.size() >= 2) {
                    parameters.put("height", args.get(0));
                    parameters.put("velocity", args.get(1));
                }
                break;

            case "land":
                if (args.size() >= 1) {
                    parameters.put("velocity", args.get(0));
                }
                break;

            case "move":
                if (args.size() >= 2) {
                    parameters.put("target", args.get(0)); // Can be position or vector
                    parameters.put("velocity", args.get(1));
                    if (args.size() >= 3) {
                        parameters.put("duration", args.get(2));
                    }
                }
                break;

            case "movePath":
                if (args.size() >= 2) {
                    parameters.put("arrayOfPositions", args.get(0)); // Array of positions/points
                    parameters.put("velocity", args.get(1));
                }
                break;

            case "moveCircle": // DroneTwo only
                if (args.size() >= 3) {
                    parameters.put("centerPoint", args.get(0));
                    // Second parameter can be angle OR duration
                    parameters.put("angleOrDuration", args.get(1));
                    parameters.put("angularVelocity", args.get(2));
                }
                break;

            case "hoover":
                if (args.size() >= 1) {
                    parameters.put("time", args.get(0));
                }
                break;

            case "lightsOn":
                // DroneOne: no parameters
                // DroneTwo: color parameter
                if (args.size() >= 1) {
                    parameters.put("color", args.get(0));
                }
                break;

            case "lightsOff":
                // No parameters for either version
                break;

            case "blink": // DroneOne only
                if (args.size() >= 1) {
                    parameters.put("period", args.get(0));
                }
                break;

            default:
                // Log warning for unmapped functions
                System.err
                        .println("Warning: Unmapped function " + functionName + " at line " + ctx.getStart().getLine());
                break;
        }

        return new DroneCommand(
                DroneCommandType.fromDslName(functionName),
                parameters,
                ctx.getText(),
                ctx.getStart().getLine());
    }

    private void validateFunctionParameters(droneParser.FunctionCallContext ctx, String functionName) {
        List<droneParser.ArgContext> args = ctx.args() != null ? ctx.args().arg() : Collections.emptyList();

        switch (functionName) {
            case "lightsOn":
                if (droneType == DroneType.DRONE_ONE && args.size() != 0) {
                    errors.add(new ValidationError(
                            ctx.getStart().getLine(),
                            ctx.getStart().getCharPositionInLine(),
                            "lightsOn() takes no arguments in DroneOne version " + version,
                            ErrorType.INVALID_PARAMETER_COUNT));
                } else if (droneType == DroneType.DRONE_TWO && args.size() != 1) {
                    errors.add(new ValidationError(
                            ctx.getStart().getLine(),
                            ctx.getStart().getCharPositionInLine(),
                            "lightsOn() requires exactly 1 color argument in DroneTwo version " + version,
                            ErrorType.INVALID_PARAMETER_COUNT));
                }
                break;
            case "blink":
                if (droneType == DroneType.DRONE_TWO) {
                    errors.add(new ValidationError(
                            ctx.getStart().getLine(),
                            ctx.getStart().getCharPositionInLine(),
                            "blink() function is not available in DroneTwo version " + version,
                            ErrorType.UNSUPPORTED_FUNCTION));
                }
                break;
            case "moveCircle":
                if (droneType == DroneType.DRONE_ONE) {
                    errors.add(new ValidationError(
                            ctx.getStart().getLine(),
                            ctx.getStart().getCharPositionInLine(),
                            "moveCircle() function is not available in DroneOne version " + version,
                            ErrorType.UNSUPPORTED_FUNCTION));
                }
                break;
        }
    }

    /**
     * Evaluates a value expression and returns the computed value.
     */
    private Object evaluateValue(droneParser.ValueContext ctx) {
        if (ctx.NUMBER() != null) {
            return Double.parseDouble(ctx.NUMBER().getText());
        } else if (ctx.NEGATIVE() != null) {
            return Double.parseDouble(ctx.NEGATIVE().getText());
        } else if (ctx.VARNAME() != null) {
            String varName = ctx.VARNAME().getText();
            if (variables.containsKey(varName)) {
                return variables.get(varName);
            } else {
                errors.add(new ValidationError(ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        "Undefined variable: " + varName, ErrorType.UNDEFINED_VARIABLE));
                return null;
            }
        } else if (ctx.position() != null) {
            return evaluatePosition(ctx.position());
        } else if (ctx.arrayOfPositions() != null) {
            return evaluateArrayOfPositions(ctx.arrayOfPositions());
        } else if (ctx.vectorOp() != null) {
            return evaluateVectorOp(ctx.vectorOp());
        } else if (ctx.mathExpr() != null) {
            return evaluateMathExpr(ctx.mathExpr());
        }
        return null;
    }

    /**
     * Evaluates function arguments.
     */
    private List<Object> evaluateArgs(droneParser.ArgsContext ctx) {
        List<Object> args = new ArrayList<>();
        if (ctx.arg() != null) {
            for (droneParser.ArgContext argCtx : ctx.arg()) {
                Object value = evaluateArg(argCtx);
                if (value != null) {
                    args.add(value);
                }
            }
        }
        return args;
    }

    /**
     * Evaluates a single argument.
     */
    private Object evaluateArg(droneParser.ArgContext ctx) {
        if (ctx.VARNAME() != null) {
            String varName = ctx.VARNAME().getText();

            System.out.println("DEBUG: Looking for variable " + varName); // Add debug

            // Check if variable is declared
            if (!variables.containsKey(varName)) {
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        String.format("Undefined variable: '%s'. Make sure to declare it before use.", varName),
                        ErrorType.UNDEFINED_VARIABLE));
                return null;
            }

            return variables.get(varName);
        }

        if (ctx.NUMBER() != null) {
            return Double.parseDouble(ctx.NUMBER().getText());
        } else if (ctx.position() != null) {
            return evaluatePosition(ctx.position());
        } else if (ctx.VARNAME() != null) {
            String varName = ctx.VARNAME().getText();
            return variables.get(varName);
        } else if (ctx.mathExpr() != null) {
            return evaluateMathExpr(ctx.mathExpr());
        } else if (ctx.COLOR() != null) {
            return ctx.COLOR().getText();
        } else if (ctx.arrayOfPositions() != null) {
            return evaluateArrayOfPositions(ctx.arrayOfPositions());
        }
        return null;
    }

    /**
     * Evaluates a position expression (x, y, z).
     */
    private double[] evaluatePosition(droneParser.PositionContext ctx) {
        if (ctx.NUMBER() != null && ctx.NUMBER().size() == 3) {
            double[] position = new double[3];
            for (int i = 0; i < 3; i++) {
                position[i] = Double.parseDouble(ctx.NUMBER(i).getText());
            }
            return position;
        } else if (ctx.NEGATIVE() != null) {
            // Handle mixed NUMBER and NEGATIVE tokens
            double[] position = new double[3];
            int idx = 0;
            for (int i = 0; i < ctx.getChildCount(); i++) {
                String text = ctx.getChild(i).getText();
                if (text.matches("-?\\d+(\\.\\d+)?")) {
                    position[idx++] = Double.parseDouble(text);
                }
            }
            return position;
        }
        return null;
    }

    /**
     * Evaluates an array of positions.
     */
    private List<double[]> evaluateArrayOfPositions(droneParser.ArrayOfPositionsContext ctx) {
        List<double[]> positions = new ArrayList<>();
        if (ctx.position() != null) {
            for (droneParser.PositionContext posCtx : ctx.position()) {
                double[] position = evaluatePosition(posCtx);
                if (position != null) {
                    positions.add(position);
                }
            }
        }
        return positions;
    }

    /**
     * Evaluates a vector operation (position arithmetic).
     */
    private double[] evaluateVectorOp(droneParser.VectorOpContext ctx) {
        if (ctx.position() != null && ctx.position().size() == 2) {
            double[] pos1 = evaluatePosition(ctx.position(0));
            double[] pos2 = evaluatePosition(ctx.position(1));

            if (pos1 != null && pos2 != null && pos1.length == 3 && pos2.length == 3) {
                double[] result = new double[3];
                String operator = ctx.getChild(1).getText();

                if ("+".equals(operator)) {
                    for (int i = 0; i < 3; i++) {
                        result[i] = pos1[i] + pos2[i];
                    }
                } else if ("-".equals(operator)) {
                    for (int i = 0; i < 3; i++) {
                        result[i] = pos1[i] - pos2[i];
                    }
                }
                return result;
            }
        }
        return null;
    }

    /**
     * Evaluates a mathematical expression.
     */
    private Double evaluateMathExpr(droneParser.MathExprContext ctx) {
        // Simplified math evaluation - can be enhanced
        if (ctx.mathTerm() != null && ctx.mathTerm().size() > 0) {
            Double result = evaluateMathTerm(ctx.mathTerm(0));

            for (int i = 1; i < ctx.mathTerm().size(); i++) {
                Double termValue = evaluateMathTerm(ctx.mathTerm(i));
                if (result != null && termValue != null) {
                    // Determine operator from context (simplified)
                    result += termValue; // This needs proper operator parsing
                }
            }
            return result;
        }
        return null;
    }

    /**
     * Evaluates a mathematical term.
     */
    private Double evaluateMathTerm(droneParser.MathTermContext ctx) {
        if (ctx.mathFactor() != null && ctx.mathFactor().size() > 0) {
            Double result = evaluateMathFactor(ctx.mathFactor(0));

            for (int i = 1; i < ctx.mathFactor().size(); i++) {
                Double factorValue = evaluateMathFactor(ctx.mathFactor(i));
                if (result != null && factorValue != null) {
                    // Determine operator from context (simplified)
                    result *= factorValue; // This needs proper operator parsing
                }
            }
            return result;
        }
        return null;
    }

    /**
     * Evaluates a mathematical factor.
     */
    private Double evaluateMathFactor(droneParser.MathFactorContext ctx) {
        if (ctx.NUMBER() != null) {
            return Double.parseDouble(ctx.NUMBER().getText());
        } else if (ctx.NEGATIVE() != null) {
            return Double.parseDouble(ctx.NEGATIVE().getText());
        } else if (ctx.VARNAME() != null) {
            String varName = ctx.VARNAME().getText();
            Object value = variables.get(varName);
            if (value instanceof Double) {
                return (Double) value;
            }
        } else if (ctx.CONST() != null) {
            String constName = ctx.CONST().getText();
            if ("PI".equals(constName)) {
                return Math.PI;
            }
        } else if (ctx.mathExpr() != null) {
            return evaluateMathExpr(ctx.mathExpr());
        }
        return null;
    }
}
