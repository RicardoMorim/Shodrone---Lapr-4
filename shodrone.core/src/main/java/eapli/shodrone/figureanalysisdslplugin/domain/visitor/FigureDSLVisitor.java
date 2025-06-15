package eapli.shodrone.figureanalysisdslplugin.domain.visitor;

import eapli.shodrone.figureanalysisdslplugin.domain.*;
import lapr4.g4.generated.figure.figureBaseVisitor;
import lapr4.g4.generated.figure.figureParser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Custom visitor for DSL figure parsing and semantic analysis.
 * Extends the ANTLR-generated base visitor to provide domain-specific functionality.
 */
public class FigureDSLVisitor extends figureBaseVisitor<Void> {

    private String version;
    private String figureName;
    private final List<Command> commands;
    private final Map<String, Object> variables;
    private final Map<String, String> variableTypes;
    private final Map<String, Integer> declarationOrder;
    private final List<ValidationWarning> warnings;
    private final List<ValidationError> errors;
    private static final String SUPPORTED_VERSION = "1.1.23";


    /**
     * Instantiates a new Figure dsl visitor.
     */
    public FigureDSLVisitor() {
        this.commands = new ArrayList<>();
        this.variables = new HashMap<>();
        this.variableTypes = new HashMap<>();
        this.declarationOrder = new HashMap<>();
        this.warnings = new ArrayList<>();
        this.errors = new ArrayList<>();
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
        warnings.clear();
        errors.clear();
        this.figureName = null;
        this.version = null;
    }

    /**
     * Extracts a parsed figure from the parse tree.
     *
     * @param tree the tree
     * @return the parsed figure
     */
    public ParsedFigure extractFigure(ParseTree tree) {
        // Clear previous state using the reset method
        reset();

        visit(tree);

        return new ParsedFigure(figureName, version, commands, variables);
    }

    /**
     * Gets validation warnings collected during parsing.
     *
     * @return the warnings
     */
    public List<ValidationWarning> getWarnings() {
        return new ArrayList<>(warnings);
    }

    /**
     * Gets validation errors collected during parsing.
     *
     * @return the errors
     */
    public List<ValidationError> getErrors() {
        return new ArrayList<>(errors);
    }

    @Override
    public Void visitStart(figureParser.StartContext ctx) {
        if (ctx.script() != null) {
            visit(ctx.script());
        }
        return null;
    }

    @Override
    public Void visitScript(figureParser.ScriptContext ctx) {
        if (ctx.version() != null) {
            visit(ctx.version());
        }

        // PASS 1: Register all declaration names, types, and line numbers
        if (ctx.declaration() != null) {
            for (figureParser.DeclarationContext declCtx : ctx.declaration()) {
                if (declCtx.TYPE() != null && declCtx.VARNAME() != null) {
                    String type = declCtx.TYPE().getText();
                    String varName = declCtx.VARNAME().getText();
                    int declarationLine = declCtx.getStart().getLine();

                    if (declarationOrder.containsKey(varName)) {

                        errors.add(new ValidationError(
                                declarationLine,
                                declCtx.getStart().getCharPositionInLine(),
                                "Variable '" + varName + "' is being redeclared (name already registered at line " + declarationOrder.get(varName) + ")",
                                ErrorType.SEMANTIC_ERROR
                        ));
                    } else {
                        variableTypes.put(varName, type);
                        declarationOrder.put(varName, declarationLine);
                        variables.put(varName, null);
                    }
                    if (!isKnownType(type)) {
                        errors.add(new ValidationError( // Changed to error as unknown type is critical
                                declarationLine,
                                declCtx.getStart().getCharPositionInLine(),
                                "Unknown type: " + type,
                                ErrorType.TYPE_MISMATCH
                        ));
                    }
                }
            }
        }

        // PASS 2: Process declaration values/constructors and perform full semantic checks
        if (ctx.declaration() != null) {
            for (figureParser.DeclarationContext declCtx : ctx.declaration()) {
                if (declCtx.TYPE() != null && declCtx.VARNAME() != null) {
                    String type = declCtx.TYPE().getText();
                    String varName = declCtx.VARNAME().getText();
                    // currentLine for RHS processing is the line of the declaration itself
                    int currentDeclarationProcessingLine = declCtx.getStart().getLine();

                    // skip processing RHS if variable was already marked as redeclared and we want to avoid cascading errors
                    boolean shouldProcessRHS = true;
                    if (errors.stream().anyMatch(e -> e.getLine() == currentDeclarationProcessingLine && e.getMessage().contains("'" + varName + "' is being redeclared"))) {
                        shouldProcessRHS = false;
                    }
                    if (errors.stream().anyMatch(e -> e.getLine() == currentDeclarationProcessingLine && e.getMessage().contains("Unknown type: " + type))) {
                        shouldProcessRHS = false;
                    }


                    Object value = null;
                    boolean isInitialized = false;

                    if (shouldProcessRHS) {
                        if (declCtx.value() != null) {
                            value = extractValueWithForwardRefCheck(declCtx.value(), currentDeclarationProcessingLine);
                            isInitialized = true;
                        } else if (declCtx.constructor() != null) {
                            value = extractConstructorWithForwardRefCheck(declCtx.constructor(), type, currentDeclarationProcessingLine);
                            isInitialized = true;
                        }
                    }

                    // update the variable with its actual value if successfully processed
                    // only update if no critical error occurred during RHS processing for this var
                    if (isInitialized && value != null) {
                        variables.put(varName, value);
                    } else if (isInitialized && value == null && shouldProcessRHS) {
                        // value became null due to an error during RHS/constructor processing
                        // the specific error is already logged by helper methods
                        variables.put(varName, null);
                    }


                    // perform type-specific validation on the declaration
                    validateTypeDeclaration(type, varName, variables.get(varName), declCtx, isInitialized && value != null);

                    // a non initialized variable was used
                    if (shouldProcessRHS && !isInitialized && requiresInitialization(type)) {
                        errors.add(new ValidationError(
                                currentDeclarationProcessingLine,
                                declCtx.getStart().getCharPositionInLine(),
                                "Variable '" + varName + "' of type '" + type + "' must be initialized.",
                                ErrorType.MISSING_PARAMETER
                        ));
                    }
                }
            }
        }

        // process commands after all declarations are fully processed
        if (ctx.commands() != null) {
            visit(ctx.commands());
        }
        return null;
    }

    private boolean requiresInitialization(String type) {
        switch (type) {
            case "Position":     // Position aPos = (0,0,0);
            case "Velocity":     // Velocity aVelocity = 5.1;
            case "Distance":     // Distance aLenght = 20;
            case "Line":         // Line aLine(aPos, aLenght, droneTypeA);
            case "Rectangle":    // Rectangle aRectangle(anotherPos, aLenght, aLenght, droneTypeA);
            case "Circle":       // Circle aCircle(aPos, aRadius, droneTypeA);
            case "Circumference":// Circumference aCircumference(aPos, aRadius+1, droneTypeA);
                return true;
            case "DroneType":    // Never initialized: DroneType droneTypeA;
            default:
                return false;
        }
    }

    private Object extractConstructorWithForwardRefCheck(figureParser.ConstructorContext ctx,
                                                         String type, int currentLine) {
        Map<String, Object> constructorData = new HashMap<>();
        constructorData.put("type", type);
        List<Object> argsList = new ArrayList<>();

        if (ctx.args() != null) {
            for (figureParser.ArgContext argCtx : ctx.args().arg()) {
                Object argValue = extractArgumentWithForwardRefCheck(argCtx, currentLine);
                argsList.add(argValue);
            }
            constructorData.put("args", argsList);
            validateConstructorArguments(type, argsList, ctx);
        } else {
            // Constructor called without args, check if this is valid for the type
            constructorData.put("args", argsList); // empty list
            validateConstructorArguments(type, argsList, ctx);
        }
        // if any argValue was null (due to error in checkVariableUsage), the constructor might be invalid
        // validateContructorArguments should be enough, but this is a defensive check
        for (Object arg : argsList) {
            if (arg == null) {
                return null; // Indicate constructor data could not be fully formed.
            }
        }
        return constructorData;
    }

    private void validateConstructorArguments(String type, List<Object> args, ParserRuleContext ctx) {
        int line = ctx.getStart().getLine();
        int charPos = ctx.getStart().getCharPositionInLine();

        switch (type) {
            case "Line":
                if (args.size() != 3) {
                    errors.add(new ValidationError(line, charPos, "Line constructor requires 3 arguments: Line(Position, Distance, DroneType)", ErrorType.MISSING_PARAMETER));
                    return; // Don't check types if wrong number of args
                }
                // Type checks for Line(Position, Distance, DroneType)
                validateConstructorArgType(args.get(0), "Position", 0, "Line", line, charPos);
                validateConstructorArgType(args.get(1), "Distance", 1, "Line", line, charPos);
                validateConstructorArgType(args.get(2), "DroneType", 2, "Line", line, charPos);
                break;

            case "Rectangle":
                if (args.size() != 4) {
                    errors.add(new ValidationError(line, charPos, "Rectangle constructor requires 4 arguments: Rectangle(Position, Distance, Distance, DroneType)", ErrorType.MISSING_PARAMETER));
                    return;
                }
                // Type checks for Rectangle(Position, Distance, Distance, DroneType)
                validateConstructorArgType(args.get(0), "Position", 0, "Rectangle", line, charPos);
                validateConstructorArgType(args.get(1), "Distance", 1, "Rectangle", line, charPos);
                validateConstructorArgType(args.get(2), "Distance", 2, "Rectangle", line, charPos);
                validateConstructorArgType(args.get(3), "DroneType", 3, "Rectangle", line, charPos);
                break;

            case "Circle":
            case "Circumference":
                if (args.size() != 3) {
                    errors.add(new ValidationError(line, charPos, type + " constructor requires 3 arguments: " + type + "(Position, Distance, DroneType)", ErrorType.MISSING_PARAMETER));
                    return;
                }
                // Type checks for Circle/Circumference(Position, Distance, DroneType)
                validateConstructorArgType(args.get(0), "Position", 0, type, line, charPos);
                validateConstructorArgType(args.get(1), "Distance", 1, type, line, charPos);
                validateConstructorArgType(args.get(2), "DroneType", 2, type, line, charPos);
                break;


            default:
                // For unknown constructor types, add a warning
                warnings.add(new ValidationWarning(line, charPos,
                        "Unknown constructor type '" + type + "'. Constructor validation skipped."));
                break;
        }
    }

    /**
     * Validates that a constructor argument matches the expected type.
     */
    private void validateConstructorArgType(Object argValue, String expectedType, int argIndex,
                                            String constructorType, int line, int charPos) {
        if (argValue == null) {
            // argument couldn't be resolved (undefined variable, forward reference, etc.)
            // the specific error was already logged by checkVariableUsage
            // WARNING - MIGHT BE CAUSE OF DUPLICATION - FEAR CONFIRMED - ITS SOURCE OF DUPLICATION OF ERRORS COMMENTED ERROR JUST FOR READABILITY
//            errors.add(new ValidationError(line, charPos,
//                    constructorType + " constructor argument " + (argIndex + 1) + " could not be resolved. Expected " + expectedType + ".",
//                    ErrorType.TYPE_MISMATCH));
            return;
        }

        boolean isValidType = false;
        String actualType = "unknown";

        switch (expectedType) {
            case "Position":
                // position is represented as Map<String, Double> with x, y, z keys
                if (argValue instanceof Map) {
                    Map<?, ?> posMap = (Map<?, ?>) argValue;
                    if (posMap.containsKey("x") && posMap.containsKey("y") && posMap.containsKey("z")) {
                        isValidType = true;
                        actualType = "Position";
                    } else {
                        actualType = "incomplete Position";
                    }
                } else {
                    actualType = argValue.getClass().getSimpleName();
                }
                break;

            case "Distance":
                // distance is represented as a number
                if (argValue instanceof Number) {
                    double value = ((Number) argValue).doubleValue();
                    if (value >= 0) { // Distance cannot be negative
                        isValidType = true;
                        actualType = "Distance";
                    } else {
                        actualType = "negative Distance";
                    }
                } else {
                    actualType = argValue.getClass().getSimpleName();
                }
                break;

            case "DroneType":
                // droneType is represented as a String (the variable name itself)
                if (argValue instanceof String) {
                    isValidType = true;
                    actualType = "DroneType";
                } else {
                    actualType = argValue.getClass().getSimpleName();
                }
                break;

            case "Velocity":
                // velocity is represented as a Number
                if (argValue instanceof Number) {
                    isValidType = true;
                    actualType = "Velocity";
                } else {
                    actualType = argValue.getClass().getSimpleName();
                }
                break;
        }

        if (!isValidType) {
            errors.add(new ValidationError(line, charPos,
                    constructorType + " constructor argument " + (argIndex + 1) + " has invalid type. Expected " +
                            expectedType + " but got " + actualType + ".",
                    ErrorType.TYPE_MISMATCH));
        }
    }

    private Object extractArgumentWithForwardRefCheck(figureParser.ArgContext ctx, int currentLine) {
        if (ctx.VARNAME() != null) {
            String varName = ctx.VARNAME().getText();
            return checkVariableUsage(varName, ctx, currentLine);
        } else if (ctx.position() != null) {
            return extractPosition(ctx.position());
        } else if (ctx.STRING() != null) {
            String text = ctx.STRING().getText();
            return text.substring(1, text.length() - 1); // Remove quotes
        } else if (ctx.NUMBER() != null) {
            try {
                return Double.parseDouble(ctx.NUMBER().getText());
            } catch (NumberFormatException e) {
                errors.add(new ValidationError(
                        ctx.NUMBER().getSymbol().getLine(),
                        ctx.NUMBER().getSymbol().getCharPositionInLine(),
                        "Invalid number format for argument: " + ctx.NUMBER().getText(),
                        ErrorType.TYPE_MISMATCH
                ));
                return null;
            }
        } else if (ctx.mathExpr() != null) {
            return evaluateMathExpressionWithForwardRefCheck(ctx.mathExpr(), currentLine);
        } else if (ctx.COLOR() != null) {
            return ctx.COLOR().getText();
        } else if (ctx.BOOLEAN() != null) {
            return Boolean.parseBoolean(ctx.BOOLEAN().getText());
        }
        // fallback or error for unknown argument type
        errors.add(new ValidationError(
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine(),
                "Unknown argument type: " + ctx.getText(),
                ErrorType.SYNTAX_ERROR
        ));
        return null;
    }

    private Object checkVariableUsage(String varName, ParserRuleContext usageCtx, int usageLine) {
        // Check if variable is declared
        if (!declarationOrder.containsKey(varName)) {
            errors.add(new ValidationError(
                    usageCtx.getStart().getLine(),
                    usageCtx.getStart().getCharPositionInLine(),
                    "Undefined variable: '" + varName + "' - variable is not declared.",
                    ErrorType.UNDEFINED_VARIABLE
            ));
            return null; // variable not declared, cannot proceed
        }

        // check for forward reference
        Integer varDeclarationLine = declarationOrder.get(varName);
        // varDeclarationLine should not be null if containsKey was true, THIS IS A DEFENSIVE CHECK.
        if (varDeclarationLine != null && varDeclarationLine > usageLine) {
            errors.add(new ValidationError(
                    usageCtx.getStart().getLine(),
                    usageCtx.getStart().getCharPositionInLine(),
                    "Forward reference error: Variable '" + varName + "' used on line " +
                            usageCtx.getStart().getLine() + " but declared later on line " + varDeclarationLine + ".",
                    ErrorType.SEMANTIC_ERROR
            ));
            return null;
        }


        // variable is declared and not a forward reference. now check if it has been initialized.
        // this check is crucial because Pass 1 puts null, Pass 2 might put a real value or null if RHS failed.
        Object value = variables.get(varName);
        if (value == null) {
            // this means either it's Pass 1 (value is legitimately null),
            // or it's Pass 2 and its own initialization failed or hasn't happened yet for some reason (shouldn't be the case for valid order)
            // or it was declared but never initialized (e.g. "Distance d;")
            // we need to distinguish "not yet processed in Pass 2" from "processed but failed or uninitialized type"
            // the "Forward reference" check above handles usage before declaration line.
            // if varDeclarationLine <= usageLine, it means its declaration *should* have been processed in Pass 2 if we are in Pass 2.
            // A warning for "used before initialized" is more appropriate if it's a type that *can* be uninitialized.
            // If it's a type that *must* be initialized, that's a different error handled elsewhere.

            // Check if we are in the context of its own declaration's RHS.
            // If usageLine == varDeclarationLine, it's a self-reference in initializer, which is a specific kind of forward reference.
            if (varDeclarationLine != null && varDeclarationLine == usageLine) {
                errors.add(new ValidationError(
                        usageCtx.getStart().getLine(),
                        usageCtx.getStart().getCharPositionInLine(),
                        "Illegal self-reference: Variable '" + varName + "' cannot be used in its own initializer.",
                        ErrorType.SEMANTIC_ERROR
                ));
                return null;
            }


            // if it's not a forward reference and not a self-reference, but value is null,
            // it implies it was declared but either its RHS processing failed, or it's a type
            // that wasn't initialized and is now being used.
            String varType = variableTypes.get(varName);
            // avoid warning if the variable type is DroneType and it's implicitly initialized by its name
            if (!(varType != null && varType.equals("DroneType") && variables.containsKey(varName) && varName.equals(variables.get(varName)))) {
                warnings.add(new ValidationWarning(
                        usageCtx.getStart().getLine(),
                        usageCtx.getStart().getCharPositionInLine(),
                        "Variable '" + varName + "' of type '" + varType + "' is used but might not have been successfully initialized."
                ));
            }
            // return null, as its value is not available/valid.
            return null;
        }
        return value;
    }


    @Override
    public Void visitVersion(figureParser.VersionContext ctx) {
        if (ctx.VERSION() != null) {
            String versionText = ctx.VERSION().getText();
            this.version = versionText;

            // Validate that it's exactly our supported version
            if (!SUPPORTED_VERSION.equals(versionText)) {
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        "Unsupported DSL version: " + versionText + ". Only version " + SUPPORTED_VERSION + " is supported.",
                        ErrorType.SEMANTIC_ERROR
                ));
            }
        }
        return null;
    }


    private Object extractValueWithForwardRefCheck(figureParser.ValueContext ctx, int currentLine) {
        if (ctx.NUMBER() != null) {
            try {
                return Double.parseDouble(ctx.NUMBER().getText());
            } catch (NumberFormatException e) {
                errors.add(new ValidationError(
                        ctx.NUMBER().getSymbol().getLine(),
                        ctx.NUMBER().getSymbol().getCharPositionInLine(),
                        "Invalid number format: " + ctx.NUMBER().getText(),
                        ErrorType.TYPE_MISMATCH
                ));
                return null;
            }
        } else if (ctx.STRING() != null) {
            String text = ctx.STRING().getText();
            return text.substring(1, text.length() - 1); // Remove quotes
        } else if (ctx.VARNAME() != null) {
            String varName = ctx.VARNAME().getText();
            return checkVariableUsage(varName, ctx, currentLine);
        } else if (ctx.BOOLEAN() != null) {
            return Boolean.parseBoolean(ctx.BOOLEAN().getText());
        } else if (ctx.position() != null) {
            return extractPosition(ctx.position());
        } else if (ctx.mathExpr() != null) {
            return evaluateMathExpressionWithForwardRefCheck(ctx.mathExpr(), currentLine);
        }
        errors.add(new ValidationError(
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine(),
                "Unknown value type: " + ctx.getText(),
                ErrorType.SYNTAX_ERROR
        ));
        return null;
    }

    private Double evaluateMathExpressionWithForwardRefCheck(figureParser.MathExprContext ctx, int currentLine) {
        try {
            return evaluateMathExpressionRecursiveWithForwardRefCheck(ctx, currentLine);
        } catch (Exception e) {
            errors.add(new ValidationError(
                    ctx.getStart().getLine(),
                    ctx.getStart().getCharPositionInLine(),
                    "Could not evaluate math expression: " + ctx.getText() + " - " + e.getMessage(),
                    ErrorType.EVALUATION_ERROR
            ));
            return null;
        }
    }

    private Double evaluateMathExpressionRecursiveWithForwardRefCheck(figureParser.MathExprContext ctx, int currentLine) {
        if (ctx.mathTerm() == null || ctx.mathTerm().isEmpty()) {
            throw new IllegalArgumentException("Math expression has no terms: " + ctx.getText());
        }

        Double result = evaluateMathTermWithForwardRefCheck(ctx.mathTerm(0), currentLine);
        if (result == null) return null; // Propagate failure

        for (int i = 1; i < ctx.mathTerm().size(); i++) {
            // Operator is child at 2*i - 1. Term is child at 2*i.
            String operator = ctx.getChild((i * 2) - 1).getText();
            Double nextTerm = evaluateMathTermWithForwardRefCheck(ctx.mathTerm(i), currentLine);
            if (nextTerm == null) return null; // Propagate failure

            switch (operator) {
                case "+":
                    result += nextTerm;
                    break;
                case "-":
                    result -= nextTerm;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown operator in mathExpr: " + operator);
            }
        }
        return result;
    }

    private Double evaluateMathTermWithForwardRefCheck(figureParser.MathTermContext ctx, int currentLine) {
        if (ctx.mathFactor() == null || ctx.mathFactor().isEmpty()) {
            throw new IllegalArgumentException("Math term has no factors: " + ctx.getText());
        }

        Double result = evaluateMathFactorWithForwardRefCheck(ctx.mathFactor(0), currentLine);
        if (result == null) return null; // Propagate failure

        for (int i = 1; i < ctx.mathFactor().size(); i++) {
            String operator = ctx.getChild((i * 2) - 1).getText();
            Double nextFactor = evaluateMathFactorWithForwardRefCheck(ctx.mathFactor(i), currentLine);
            if (nextFactor == null) return null; // Propagate failure

            switch (operator) {
                case "*":
                    result *= nextFactor;
                    break;
                case "/":
                    if (nextFactor == 0) {
                        errors.add(new ValidationError(ctx.mathFactor(i).getStart().getLine(), ctx.mathFactor(i).getStart().getCharPositionInLine(), "Division by zero.", ErrorType.EVALUATION_ERROR));
                        return null;
                    }
                    result /= nextFactor;
                    break;
                case "%":
                    if (nextFactor == 0) {
                        errors.add(new ValidationError(ctx.mathFactor(i).getStart().getLine(), ctx.mathFactor(i).getStart().getCharPositionInLine(), "Modulo by zero.", ErrorType.EVALUATION_ERROR));
                        return null;
                    }
                    result %= nextFactor;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown operator in mathTerm: " + operator);
            }
        }
        return result;
    }

    private Double evaluateMathFactorWithForwardRefCheck(figureParser.MathFactorContext ctx, int currentLine) {
        if (ctx.NUMBER() != null) {
            try {
                return Double.parseDouble(ctx.NUMBER().getText());
            } catch (NumberFormatException e) {
                errors.add(new ValidationError(
                        ctx.NUMBER().getSymbol().getLine(),
                        ctx.NUMBER().getSymbol().getCharPositionInLine(),
                        "Invalid number format in math factor: " + ctx.NUMBER().getText(),
                        ErrorType.TYPE_MISMATCH
                ));
                return null;
            }
        } else if (ctx.VARNAME() != null) {
            String varName = ctx.VARNAME().getText();
            Object value = checkVariableUsage(varName, ctx, currentLine);
            if (value instanceof Number) {
                return ((Number) value).doubleValue();
            } else {
                if (value != null) { // Only add type mismatch if variable was resolved but wrong type
                    errors.add(new ValidationError(
                            ctx.VARNAME().getSymbol().getLine(),
                            ctx.VARNAME().getSymbol().getCharPositionInLine(),
                            "Variable '" + varName + "' used in math expression is not a number. Actual type: " + variableTypes.get(varName),
                            ErrorType.TYPE_MISMATCH
                    ));
                }
                // if value is null, checkVariableUsage already logged an error
                return null;
            }
        } else if (ctx.CONST() != null) { // CONST for PI
            String constant = ctx.CONST().getText();
            return evaluateConstant(constant, ctx);
        } else if (ctx.mathExpr() != null) { // Parenthesized expression
            return evaluateMathExpressionRecursiveWithForwardRefCheck(ctx.mathExpr(), currentLine);
        }
        throw new IllegalArgumentException("Unknown math factor structure: " + ctx.getText());
    }

    private boolean isKnownType(String type) {
        String[] knownTypes = {
                "DroneType", "Position", "Velocity", "Distance", "Angle",
                "Line", "Rectangle", "Circle", "Circumference",
                "Color", "Boolean", "String", "Number"
        };
        for (String knownType : knownTypes) {
            if (knownType.equals(type)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Void visitCommands(figureParser.CommandsContext ctx) {
        if (ctx.command() != null) {
            for (figureParser.CommandContext cmdCtx : ctx.command()) {
                visit(cmdCtx); // this will call visitCommand
            }
        }
        if (ctx.block() != null) {
            for (figureParser.BlockContext blockCtx : ctx.block()) {
                visit(blockCtx); // this will call visitBlock
            }
        }
        return null;
    }

    @Override
    public Void visitCommand(figureParser.CommandContext ctx) {
        try {
            if (ctx.objFunctionCall() != null) {
                processObjectFunctionCall(ctx.objFunctionCall());
            } else if (ctx.dslFunction() != null) {
                processDSLFunction(ctx.dslFunction());
            }
        } catch (Exception e) {
            // Catch unexpected runtime exceptions during command processing
            errors.add(new ValidationError(
                    ctx.getStart().getLine(),
                    ctx.getStart().getCharPositionInLine(),
                    "Internal error processing command: " + e.getMessage(),
                    ErrorType.SEMANTIC_ERROR
            ));
        }
        return null;
    }

    @Override
    public Void visitBlock(figureParser.BlockContext ctx) {
        String blockType = determineBlockType(ctx);
        if (blockType != null) {
            Map<String, Object> blockParams = new HashMap<>();
            blockParams.put("blockType", blockType);

            Command blockCommand = new Command(
                    getCommandTypeForBlock(blockType),
                    blockParams,
                    ctx.getText()
            );
            commands.add(blockCommand);

            // Visit commands within the block
            if (ctx.commands() != null) {
                visit(ctx.commands());
            }
        }
        return null;
    }

    private Object getVariableValue(String varName, ParserRuleContext usageCtx) {
        // this is for use AFTER all declarations are processed
        // it doesn't check for forward reference, assumes declaration pass is complete.
        if (!variables.containsKey(varName)) {
            errors.add(new ValidationError(
                    usageCtx.getStart().getLine(),
                    usageCtx.getStart().getCharPositionInLine(),
                    "Undefined variable: '" + varName + "' used in command.",
                    ErrorType.UNDEFINED_VARIABLE
            ));
            return null;
        }

        Object value = variables.get(varName);
        if (value == null) {
            String varType = variableTypes.get(varName);

            // Check if this is a type that can be uninitialized
            if (varType != null && !requiresInitialization(varType)) {
                // for types like DroneType that can be uninitialized,
                // use the variable name as the implicit value
                if ("DroneType".equals(varType)) {
                    variables.put(varName, varName); // Set implicit value
                    return varName;
                }
                // for other types that don't require initialization, return null is acceptable, this shouldnt happen as all other types require initialization
                return null;
            } else {
                // it was declared but not successfully initialized
                errors.add(new ValidationError(
                        usageCtx.getStart().getLine(),
                        usageCtx.getStart().getCharPositionInLine(),
                        "Variable '" + varName + "' of type '" + varType + "' used in command but might be uninitialized or its initialization failed.",
                        ErrorType.SEMANTIC_ERROR
                ));
            }
        }
        return value;
    }


    private Object extractPosition(figureParser.PositionContext ctx) {
        if (ctx.NUMBER() != null && ctx.NUMBER().size() == 3) {
            Map<String, Double> position = new HashMap<>();
            try {
                position.put("x", Double.parseDouble(ctx.NUMBER(0).getText()));
                position.put("y", Double.parseDouble(ctx.NUMBER(1).getText()));
                position.put("z", Double.parseDouble(ctx.NUMBER(2).getText()));
                return position;
            } catch (NumberFormatException e) {
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        "Invalid number format in position coordinates: " + ctx.getText(),
                        ErrorType.TYPE_MISMATCH
                ));
                return null;
            }
        }
        errors.add(new ValidationError(
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine(),
                "Invalid position structure. Expected (x, y, z). Found: " + ctx.getText(),
                ErrorType.SYNTAX_ERROR
        ));
        return null;
    }

    private List<Object> extractArguments(figureParser.ArgsContext ctx) {
        // declarations are assumed to be fully processed.
        List<Object> args = new ArrayList<>();
        if (ctx.arg() != null) {
            for (figureParser.ArgContext argCtx : ctx.arg()) {
                args.add(extractArgumentValue(argCtx));
            }
        }
        return args;
    }

    private Object extractArgumentValue(figureParser.ArgContext ctx) {
        // no forward ref check needed at this stage
        if (ctx.VARNAME() != null) {
            String varName = ctx.VARNAME().getText();
            Object value = getVariableValue(varName, ctx);

            String varType = variableTypes.get(varName);
            if (varType != null && !isValidArgumentType(varType)) {
                warnings.add(new ValidationWarning(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        "Using " + varType + " variable '" + varName + "' as function argument may not be appropriate."
                ));
            }
            return value;
        } else if (ctx.position() != null) {
            return extractPosition(ctx.position());
        } else if (ctx.STRING() != null) {
            String text = ctx.STRING().getText();
            return text.substring(1, text.length() - 1);
        } else if (ctx.NUMBER() != null) {
            try {
                return Double.parseDouble(ctx.NUMBER().getText());
            } catch (NumberFormatException e) {
                errors.add(new ValidationError(
                        ctx.NUMBER().getSymbol().getLine(),
                        ctx.NUMBER().getSymbol().getCharPositionInLine(),
                        "Invalid number format for argument: " + ctx.NUMBER().getText(),
                        ErrorType.TYPE_MISMATCH
                ));
                return null;
            }
        } else if (ctx.mathExpr() != null) {
            // for commands, math expressions should use variables already defined and initialized
            return evaluateMathExpression(ctx.mathExpr());
        } else if (ctx.COLOR() != null) {
            return ctx.COLOR().getText();
        } else if (ctx.BOOLEAN() != null) {
            return Boolean.parseBoolean(ctx.BOOLEAN().getText());
        }
        errors.add(new ValidationError(
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine(),
                "Unknown argument type in command: " + ctx.getText(),
                ErrorType.SYNTAX_ERROR
        ));
        return null;
    }

    private boolean isValidArgumentType(String type) {
        // define which types are generally valid as function arguments
        switch (type) {
            case "Distance":
            case "Velocity":
            case "Angle":
            case "Position": // Map<String, Double>
            case "Color":    // String
            case "Boolean":  // Boolean
            case "String":   // String
            case "Number":   // Double
                return true;
            case "DroneType": // this is usually an identifier, not passed as a value itself
            case "Line":
            case "Rectangle":
            case "Circle":
            case "Circumference":
                return false;  // these are complex objects, usually not direct args unless specific
            default:
                return false; // unknown types are not valid arguments
        }
    }

    private Double evaluateMathExpression(figureParser.MathExprContext ctx) {
        try {
            return evaluateMathExpressionRecursive(ctx, ctx.getStart().getLine());
        } catch (Exception e) {
            errors.add(new ValidationError(
                    ctx.getStart().getLine(),
                    ctx.getStart().getCharPositionInLine(),
                    "Could not evaluate math expression in command: " + ctx.getText() + " - " + e.getMessage(),
                    ErrorType.EVALUATION_ERROR
            ));
            return null;
        }
    }

    private Double evaluateMathExpressionRecursive(figureParser.MathExprContext ctx, int commandLineContext) {
        if (ctx.mathTerm() == null || ctx.mathTerm().isEmpty())
            throw new IllegalArgumentException("Math expression has no terms.");
        Double result = evaluateMathTerm(ctx.mathTerm(0), commandLineContext);
        if (result == null) return null;

        for (int i = 1; i < ctx.mathTerm().size(); i++) {
            String operator = ctx.getChild((i * 2) - 1).getText();
            Double nextTerm = evaluateMathTerm(ctx.mathTerm(i), commandLineContext);
            if (nextTerm == null) return null;
            switch (operator) {
                case "+":
                    result += nextTerm;
                    break;
                case "-":
                    result -= nextTerm;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown operator: " + operator);
            }
        }
        return result;
    }

    private Double evaluateMathTerm(figureParser.MathTermContext ctx, int commandLineContext) {
        if (ctx.mathFactor() == null || ctx.mathFactor().isEmpty())
            throw new IllegalArgumentException("Math term has no factors.");
        Double result = evaluateMathFactor(ctx.mathFactor(0), commandLineContext);
        if (result == null) return null;

        for (int i = 1; i < ctx.mathFactor().size(); i++) {
            String operator = ctx.getChild((i * 2) - 1).getText();
            Double nextFactor = evaluateMathFactor(ctx.mathFactor(i), commandLineContext);
            if (nextFactor == null) return null;
            switch (operator) {
                case "*":
                    result *= nextFactor;
                    break;
                case "/":
                    if (nextFactor == 0) {
                        errors.add(new ValidationError(ctx.mathFactor(i).getStart().getLine(), ctx.mathFactor(i).getStart().getCharPositionInLine(), "Division by zero.", ErrorType.EVALUATION_ERROR));
                        return null;
                    }
                    result /= nextFactor;
                    break;
                case "%":
                    if (nextFactor == 0) {
                        errors.add(new ValidationError(ctx.mathFactor(i).getStart().getLine(), ctx.mathFactor(i).getStart().getCharPositionInLine(), "Modulo by zero.", ErrorType.EVALUATION_ERROR));
                        return null;
                    }
                    result %= nextFactor;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown operator: " + operator);
            }
        }
        return result;
    }

    private Double evaluateMathFactor(figureParser.MathFactorContext ctx, int commandLineContext) {
        if (ctx.NUMBER() != null) {
            try {
                return Double.parseDouble(ctx.NUMBER().getText());
            } catch (NumberFormatException e) {
                errors.add(new ValidationError(ctx.NUMBER().getSymbol().getLine(), ctx.NUMBER().getSymbol().getCharPositionInLine(), "Invalid number: " + ctx.NUMBER().getText(), ErrorType.TYPE_MISMATCH));
                return null;
            }
        } else if (ctx.VARNAME() != null) {
            String varName = ctx.VARNAME().getText();
            // checkVariableUsage handles not declared and not initialized
            Object value = checkVariableUsage(varName, ctx, commandLineContext);
            if (value instanceof Number) return ((Number) value).doubleValue();
            if (value != null)
                errors.add(new ValidationError(ctx.VARNAME().getSymbol().getLine(), ctx.VARNAME().getSymbol().getCharPositionInLine(), "Variable '" + varName + "' is not a number.", ErrorType.TYPE_MISMATCH));
            return null; // Error already logged by checkVariableUsage or above
        } else if (ctx.CONST() != null) {
            return evaluateConstant(ctx.CONST().getText(), ctx);
        } else if (ctx.mathExpr() != null) {
            return evaluateMathExpressionRecursive(ctx.mathExpr(), commandLineContext);
        }
        throw new IllegalArgumentException("Unknown math factor: " + ctx.getText());
    }

    private Double evaluateConstant(String constant, ParserRuleContext ctx) {
        switch (constant.toUpperCase()) {
            case "PI":
                return Math.PI;
            default:
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        "Unknown constant: " + constant,
                        ErrorType.UNDEFINED_VARIABLE
                ));
                return null;
        }
    }

    private void processObjectFunctionCall(figureParser.ObjFunctionCallContext ctx) {
        if (ctx.VARNAME() != null && ctx.functionCall() != null) {
            String objectName = ctx.VARNAME().getText();
            String functionName = extractFunctionName(ctx.functionCall());

            // validate object exists
            Object objectValue = getVariableValue(objectName, ctx);
            if (objectValue == null && !variables.containsKey(objectName)) { // Undefined
                // getVariableValue already adds Undefined variable error
                return;
            }
            if (objectValue == null && variables.containsKey(objectName)) { // Declared but not successfully initialized
                // getVariableValue already adds "might be uninitialized" error
                // WARNING - MIGHT BE CAUSE OF DUPLICATION - FEAR CONFIRMED - ITS SOURCE OF DUPLICATION OF ERRORS COMMENTED ERROR JUST FOR READABILITY
//                errors.add(new ValidationError(
//                        ctx.getStart().getLine(),
//                        ctx.getStart().getCharPositionInLine(),
//                        "Cannot call function '" + functionName + "' on uninitialized variable '" + objectName + "'.",
//                        ErrorType.SEMANTIC_ERROR
//                ));
                return;
            }


            String objectType = variableTypes.get(objectName); // get type from Pass 1
            validateFunctionForObjectType(objectType, functionName, ctx);

            Map<String, Object> cmdParams = new HashMap<>();
            cmdParams.put("object", objectName);
            cmdParams.put("function", functionName);

            List<Object> argsList = new ArrayList<>();
            if (ctx.functionCall().args() != null) {
                argsList = extractArguments(ctx.functionCall().args()); // uses command-specific arg extraction
                cmdParams.put("arguments", argsList);
            }
            validateFunctionArguments(functionName, argsList, ctx.functionCall()); // pass functionCall context for error reporting

            Command command = new Command(
                    mapFunctionToCommandType(functionName),
                    cmdParams,
                    ctx.getText()
            );
            commands.add(command);
        }
    }

    private void validateFunctionForObjectType(String objectType, String functionName,
                                               figureParser.ObjFunctionCallContext ctx) {
        if (objectType == null) {
            // this can happen if the objectName was not found in variableTypes
            // an "Undefined variable" error would have been added already.
            warnings.add(new ValidationWarning(
                    ctx.getStart().getLine(),
                    ctx.getStart().getCharPositionInLine(),
                    "Cannot determine type for variable '" + ctx.VARNAME().getText() + "' to validate function call. Type validation skipped."
            ));
            return;
        }

        if (!TypeInferenceHelper.isFunctionValidForType(objectType, functionName)) {
            errors.add(new ValidationError(
                    ctx.getStart().getLine(),
                    ctx.getStart().getCharPositionInLine(),
                    "Invalid function '" + functionName + "' for object of type '" + objectType + "'.",
                    ErrorType.INVALID_COMMAND
            ));
        }
    }

    private void validateFunctionArguments(String functionName, List<Object> args,
                                           ParserRuleContext funcCallCtx) {
        int line = funcCallCtx.getStart().getLine();
        int charPos = funcCallCtx.getStart().getCharPositionInLine();

        switch (functionName.toLowerCase()) {
            case "lightson":
                if (args.size() != 1)
                    errors.add(new ValidationError(line, charPos, "Function 'lightsOn' requires 1 argument (Color).", ErrorType.MISSING_PARAMETER));
                    // Validate color argument type
                else if (!(args.get(0) instanceof String))
                    errors.add(new ValidationError(line, charPos, "Function 'lightsOn' requires a Color argument.", ErrorType.TYPE_MISMATCH));
                break;

            case "lightsoff":
                if (!args.isEmpty())
                    errors.add(new ValidationError(line, charPos, "Function 'lightsOff' takes no arguments.", ErrorType.SYNTAX_ERROR));
                break;

            case "move": // move(Position, Distance, Velocity)
                if (args.size() != 3)
                    errors.add(new ValidationError(line, charPos, "Function 'move' requires 3 arguments: move(Position, Distance, Velocity).", ErrorType.MISSING_PARAMETER));
                else {
                    // validate argument types
                    validateFunctionArgType(args.get(0), "Position", 0, "move", line, charPos);
                    validateFunctionArgType(args.get(1), "Distance", 1, "move", line, charPos);
                    validateFunctionArgType(args.get(2), "Velocity", 2, "move", line, charPos);
                }
                break;

            case "rotate": // rotate(Position, Position, Number, Velocity)
                if (args.size() != 4)
                    errors.add(new ValidationError(line, charPos, "Function 'rotate' requires 4 arguments: rotate(centerPosition, axisPosition, angle, velocity).", ErrorType.MISSING_PARAMETER));
                else {
                    validateFunctionArgType(args.get(0), "Position", 0, "rotate", line, charPos);
                    validateFunctionArgType(args.get(1), "Position", 1, "rotate", line, charPos);
                    validateFunctionArgType(args.get(2), "Number", 2, "rotate", line, charPos);
                    validateFunctionArgType(args.get(3), "Velocity", 3, "rotate", line, charPos);
                }
                break;

            case "movepos": // movePos(Position, Velocity)
                if (args.size() != 2)
                    errors.add(new ValidationError(line, charPos, "Function 'movePos' requires 2 arguments: movePos(Position, Velocity).", ErrorType.MISSING_PARAMETER));
                else {
                    validateFunctionArgType(args.get(0), "Position", 0, "movePos", line, charPos);
                    validateFunctionArgType(args.get(1), "Velocity", 1, "movePos", line, charPos);
                }
                break;

            case "pause": // pause(Number)
                if (args.size() != 1)
                    errors.add(new ValidationError(line, charPos, "Function 'pause' requires 1 argument: pause(duration).", ErrorType.MISSING_PARAMETER));
                else {
                    validateFunctionArgType(args.get(0), "Number", 0, "pause", line, charPos);
                }
                break;

            default:
                // Unknown function - add error
                errors.add(new ValidationError(line, charPos, "Unknown function '" + functionName + "'. Argument validation skipped.", ErrorType.SYNTAX_ERROR));
                break;
        }
    }

    /**
     * Validates that a function argument matches the expected type.
     */
    private void validateFunctionArgType(Object argValue, String expectedType, int argIndex,
                                         String functionName, int line, int charPos) {
        if (argValue == null) {
            errors.add(new ValidationError(line, charPos,
                    functionName + "() argument " + (argIndex + 1) + " could not be resolved. Expected " + expectedType + ".",
                    ErrorType.TYPE_MISMATCH));
            return;
        }

        boolean isValidType = false;
        String actualType = "unknown";

        switch (expectedType) {
            case "Position":
                // position is represented as Map<String, Double> with x, y, z keys
                if (argValue instanceof Map) {
                    Map<?, ?> posMap = (Map<?, ?>) argValue;
                    if (posMap.containsKey("x") && posMap.containsKey("y") && posMap.containsKey("z")) {
                        isValidType = true;
                        actualType = "Position";
                    } else {
                        actualType = "incomplete Position";
                    }
                } else {
                    actualType = argValue.getClass().getSimpleName();
                }
                break;

            case "Distance":
            case "Velocity":
            case "Number":
                // these are represented as Numbers
                if (argValue instanceof Number) {
                    double value = ((Number) argValue).doubleValue();
                    if (expectedType.equals("Distance") && value < 0) {
                        actualType = "negative " + expectedType;
                    } else {
                        isValidType = true;
                        actualType = expectedType;
                    }
                } else {
                    actualType = argValue.getClass().getSimpleName();
                }
                break;

            case "Color":
                // color is represented as a String
                if (argValue instanceof String) {
                    // color names are verified in the grammar
                    isValidType = true;
                    actualType = "Color";
                } else {
                    actualType = argValue.getClass().getSimpleName();
                }
                break;
        }

        if (!isValidType) {
            errors.add(new ValidationError(line, charPos,
                    functionName + "() argument " + (argIndex + 1) + " has invalid type. Expected " +
                            expectedType + " but got " + actualType + ".",
                    ErrorType.TYPE_MISMATCH));
        }
    }


    private void processDSLFunction(figureParser.DslFunctionContext ctx) {
        if (ctx.functionCall() != null) {
            String functionName = extractFunctionName(ctx.functionCall());
            Map<String, Object> cmdParams = new HashMap<>();
            cmdParams.put("function", functionName);

            List<Object> arguments = new ArrayList<>();
            if (ctx.functionCall().args() != null) {
                arguments = extractArguments(ctx.functionCall().args());
                cmdParams.put("arguments", arguments);
            }

            validateFunctionArguments(functionName, arguments, ctx.functionCall());

            Command command = new Command(
                    mapFunctionToCommandType(functionName),
                    cmdParams,
                    ctx.getText()
            );
            commands.add(command);
        }
    }

    private String extractFunctionName(figureParser.FunctionCallContext ctx) {
        if (ctx.FNAME() != null) {
            return ctx.FNAME().getText();
        }
        return "unknownFunction"; // should not happen
    }

    private CommandType mapFunctionToCommandType(String functionName) {
        switch (functionName.toLowerCase()) {
            case "move":
                return CommandType.MOVE;
            case "rotate":
                return CommandType.ROTATE;
            case "lightson":
                return CommandType.LIGHTS_ON;
            case "lightsoff":
                return CommandType.LIGHTS_OFF;
            case "pause":
                return CommandType.PAUSE;
            case "movepos":
                return CommandType.MOVE_POS;
            default:
                warnings.add(new ValidationWarning(0, 0, "Unknown DSL function '" + functionName + "' mapped to default command type."));
                return CommandType.UNKNOWN;
        }
    }

    private String determineBlockType(figureParser.BlockContext ctx) {
        // T__13 corresponds to 'before', T__15 to 'group', and T__17 to 'after'
        if (ctx.getToken(figureParser.T__13, 0) != null) {
            return "before";
        }
        if (ctx.getToken(figureParser.T__15, 0) != null) {
            return "group";
        }
        if (ctx.getToken(figureParser.T__17, 0) != null) {
            return "after";
        }
        return null;
    }

    private CommandType getCommandTypeForBlock(String blockType) {
        if (blockType == null) return CommandType.UNKNOWN;
        return switch (blockType) {
            case "before" -> CommandType.BEFORE_BLOCK;
            case "group" -> CommandType.GROUP_BLOCK;
            case "after" -> CommandType.AFTER_BLOCK;
            default -> CommandType.UNKNOWN;
        };
    }

    private void validateTypeDeclaration(String type, String varName, Object value,
                                         figureParser.DeclarationContext ctx, boolean isInitializedByRHS) {
        // this is called in Pass 2, 'value' is the result of RHS processing
        // isInitializedByRHS means an RHS (value or constructor) was present.
        // the actual success of that initialization depends on 'value' not being null
        // (if null, errors during RHS processing were already logged)

        int line = ctx.getStart().getLine();
        int charPos = ctx.getStart().getCharPositionInLine();

        switch (type) {
            case "DroneType":
                if (!isInitializedByRHS) { // no explicit initializer
                    variables.put(varName, varName); // its name is its implicit value
                } else if (value != null && !(value instanceof String)) {
                    // if it WAS initialized by RHS
                    // and that someOtherVar resolved to something not a string, it could be a type mismatch.
                    errors.add(new ValidationError(line, charPos, "DroneType variable '" + varName + "' initialized with a non-string value.", ErrorType.TYPE_MISMATCH));
                }
                break;
            case "Position":
                if (isInitializedByRHS && value != null && !(value instanceof Map)) { // Position is Map<String,Double>
                    errors.add(new ValidationError(line, charPos, "Position variable '" + varName + "' must be initialized with position coordinates (e.g., (1,2,3)) or another Position variable.", ErrorType.TYPE_MISMATCH));
                } else if (isInitializedByRHS && value instanceof Map) {
                    Map<?, ?> posMap = (Map<?, ?>) value;
                    if (!posMap.containsKey("x") || !posMap.containsKey("y") || !posMap.containsKey("z")) {
                        errors.add(new ValidationError(line, charPos, "Position data for '" + varName + "' is incomplete.", ErrorType.SEMANTIC_ERROR));
                    }
                }
                break;
            case "Distance":
            case "Velocity":
            case "Angle":
                if (isInitializedByRHS && value != null && !(value instanceof Number)) {
                    errors.add(new ValidationError(line, charPos, type + " variable '" + varName + "' must be initialized with a numeric value or expression.", ErrorType.TYPE_MISMATCH));
                } else if (value instanceof Number) {
                    double numValue = ((Number) value).doubleValue();

                    if (type.equals("Distance") && numValue < 0) {
                        errors.add(new ValidationError(line, charPos, "Distance cannot be negative: " + numValue, ErrorType.SEMANTIC_ERROR));
                    } else if (type.equals("Velocity") && numValue <= 0) {
                        errors.add(new ValidationError(line, charPos, "Velocity must be positive: " + numValue, ErrorType.SEMANTIC_ERROR));
                    } else if (type.equals("Angle")) {
                        // angles can be negative, but warn if more than 360 deg
                        if (Math.abs(numValue) > (2 * Math.PI) || Math.abs(numValue) < (-2* Math.PI)) {
                            warnings.add(new ValidationWarning(line, charPos, "Angle value " + numValue + " is very large (modulo >" + (2 * Math.PI) + " radians). Consider using a smaller equivalent angle."));
                        }
                    }
                }
                break;
            case "Line":
            case "Rectangle":
            case "Circle":
            case "Circumference":
                if (isInitializedByRHS && value == null) {
                    // initialization was attempted via constructor but failed (error for specific arg already logged by extractConstructor/checkVariableUsage).
                    // add a specific error for this object's failed initialization.
                    errors.add(new ValidationError(line, charPos, "Initialization of " + type + " variable '" + varName + "' failed due to issues with its constructor arguments.", ErrorType.SEMANTIC_ERROR));
                } else if (isInitializedByRHS && (!(value instanceof Map) || !((Map<?, ?>) value).getOrDefault("type", null).equals(type))) {
                    // check if the value is a map representing the constructor call, and type matches
                    // this case might be hit if constructor returned something unexpected but not null
                    errors.add(new ValidationError(line, charPos, type + " variable '" + varName + "' must be initialized with a " + type + " constructor; received incompatible type.", ErrorType.TYPE_MISMATCH));
                }
                break;
            case "Color":
                if (isInitializedByRHS && value != null && !(value instanceof String)) {
                    errors.add(new ValidationError(line, charPos, "Color variable '" + varName + "' must be initialized with a color name (e.g., RED, GREEN, BLUE, YELLOW).", ErrorType.TYPE_MISMATCH));
                }
                break;

            case "Boolean":
                if (isInitializedByRHS && value != null && !(value instanceof Boolean)) {
                    errors.add(new ValidationError(line, charPos, "Boolean variable '" + varName + "' must be initialized with true or false.", ErrorType.TYPE_MISMATCH));
                }
                break;

            case "String":
                if (isInitializedByRHS && value != null && !(value instanceof String)) {
                    errors.add(new ValidationError(line, charPos, "String variable '" + varName + "' must be initialized with a string literal.", ErrorType.TYPE_MISMATCH));
                }
                break;

            case "Number":
                if (isInitializedByRHS && value != null && !(value instanceof Number)) {
                    errors.add(new ValidationError(line, charPos, "Number variable '" + varName + "' must be initialized with a numeric value or expression.", ErrorType.TYPE_MISMATCH));
                }
                break;

            default:
                // Unknown type error already added in Pass 1
                break;
        }
    }

}