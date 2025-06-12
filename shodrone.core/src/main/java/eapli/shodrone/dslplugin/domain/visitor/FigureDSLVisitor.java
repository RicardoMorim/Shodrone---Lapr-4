package eapli.shodrone.dslplugin.domain.visitor;

import eapli.shodrone.dslplugin.domain.*;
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
    private String figureName; // Assuming this might be set if a 'figureName' rule exists in grammar
    private final List<Command> commands;
    private final Map<String, Object> variables;
    private final Map<String, String> variableTypes;
    private final Map<String, Integer> declarationOrder;
    private final List<ValidationWarning> warnings;
    private final List<ValidationError> errors;
    private static final String SUPPORTED_VERSION = "1.1.23";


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
     */
    public ParsedFigure extractFigure(ParseTree tree) {
        // Clear previous state using the reset method
        reset();

        visit(tree);

        return new ParsedFigure(figureName, version, commands, variables);
    }

    /**
     * Gets validation warnings collected during parsing.
     */
    public List<ValidationWarning> getWarnings() {
        return new ArrayList<>(warnings);
    }

    /**
     * Gets validation errors collected during parsing.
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
            // the specific error was already logged by checkVariableUsage TODO - POSSIBLE SOURCE OF DUPLICATES
            errors.add(new ValidationError(line, charPos,
                    constructorType + " constructor argument " + (argIndex + 1) + " could not be resolved. Expected " + expectedType + ".",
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
        // This version is for use AFTER all declarations are processed (e.g., in commands)
        // It doesn't check for forward reference in the same way, assumes declaration pass is complete.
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
            // It was declared but not successfully initialized or is of a type that can be null
            String varType = variableTypes.get(varName);
            // This now correctly adds an error, which should make the script invalid if errors are checked.
            errors.add(new ValidationError(
                    usageCtx.getStart().getLine(),
                    usageCtx.getStart().getCharPositionInLine(),
                    "Variable '" + varName + "' of type '" + varType + "' used in command but might be uninitialized or its initialization failed.",
                    ErrorType.SEMANTIC_ERROR
            ));
        }
        return value;
    }


    private Object extractPosition(figureParser.PositionContext ctx) {
        // Assuming Position is always (NUMBER, NUMBER, NUMBER)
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
        // This is for command arguments, where forward reference isn't the primary concern
        // as declarations are assumed to be fully processed.
        List<Object> args = new ArrayList<>();
        if (ctx.arg() != null) {
            for (figureParser.ArgContext argCtx : ctx.arg()) {
                args.add(extractArgumentValue(argCtx)); // Uses the simpler extractArgumentValue
            }
        }
        return args;
    }

    private Object extractArgumentValue(figureParser.ArgContext ctx) {
        // Simpler version for command processing, uses getVariableValue (no forward ref check needed at this stage)
        if (ctx.VARNAME() != null) {
            String varName = ctx.VARNAME().getText();
            Object value = getVariableValue(varName, ctx); // Uses the command-context variable getter

            // Optional: Validate the variable type is appropriate for function arguments
            String varType = variableTypes.get(varName); // getObjectType might be too complex here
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
            // For commands, math expressions should use variables already defined and initialized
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
        // Define which types are generally valid as function arguments
        // This is domain-specific.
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
            case "DroneType": // This is usually an identifier, not passed as a value itself
            case "Line":      // These are complex objects, usually not direct args unless specific
            case "Rectangle":
            case "Circle":
            case "Circumference":
                return false; // Or true if your functions expect these complex objects
            default:
                return false; // Unknown types are not valid arguments
        }
    }

    private Double evaluateMathExpression(figureParser.MathExprContext ctx) {
        // Version for commands, uses getVariableValue (no forward ref check)
        // It passes the current line of the math expression itself for context in checkVariableUsage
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

    // evaluateMathExpressionRecursive, evaluateMathTerm, evaluateMathFactor need to be adapted
    // to call the correct variable lookup (checkVariableUsage with currentLine from command)
    // The *WithForwardRefCheck versions are for declaration pass.
    // For commands, we need versions that use getVariableValue or checkVariableUsage with command's line.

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
            // For commands, use getVariableValue or checkVariableUsage with commandLineContext
            // checkVariableUsage is fine as it handles "not declared" and "not initialized"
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
                return null; // Indicate failure
        }
    }

    private void processObjectFunctionCall(figureParser.ObjFunctionCallContext ctx) {
        if (ctx.VARNAME() != null && ctx.functionCall() != null) {
            String objectName = ctx.VARNAME().getText();
            String functionName = extractFunctionName(ctx.functionCall());

            // Validate object exists (using getVariableValue for command context)
            // Pass ctx (ObjFunctionCallContext) as ParserRuleContext
            Object objectValue = getVariableValue(objectName, ctx);
            if (objectValue == null && !variables.containsKey(objectName)) { // Undefined
                // getVariableValue already adds "Undefined variable" error
                return;
            }
            if (objectValue == null && variables.containsKey(objectName)) { // Declared but not successfully initialized
                // getVariableValue already adds "might be uninitialized" warning
                errors.add(new ValidationError( // Promote to error for function call
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        "Cannot call function '" + functionName + "' on uninitialized variable '" + objectName + "'.",
                        ErrorType.SEMANTIC_ERROR
                ));
                return;
            }


            String objectType = variableTypes.get(objectName); // Get type from Pass 1
            validateFunctionForObjectType(objectType, functionName, ctx);

            Map<String, Object> cmdParams = new HashMap<>();
            cmdParams.put("object", objectName);
            cmdParams.put("function", functionName);

            List<Object> argsList = new ArrayList<>();
            if (ctx.functionCall().args() != null) {
                argsList = extractArguments(ctx.functionCall().args()); // Uses command-specific arg extraction
                cmdParams.put("arguments", argsList);
            }
            validateFunctionArguments(functionName, argsList, ctx.functionCall()); // Pass functionCall context for error reporting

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
            // This can happen if the objectName was not found in variableTypes (e.g., undeclared)
            // An "Undefined variable" error would have been added already.
            // Or, if TypeInferenceHelper was used and failed (not the case here with 2-pass)
            warnings.add(new ValidationWarning( // This line might still cause an error if ValidationWarning constructor is not (int, int, String) or has other issues.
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
                                           ParserRuleContext funcCallCtx) { // funcCallCtx is FunctionCallContext or ObjFunctionCallContext
        // Simplified example, expand with actual type checks for each argument
        int line = funcCallCtx.getStart().getLine();
        int charPos = funcCallCtx.getStart().getCharPositionInLine();

        switch (functionName.toLowerCase()) {
            case "lightson":
                if (args.size() != 1)
                    errors.add(new ValidationError(line, charPos, "Function 'lightsOn' requires 1 argument (Color).", ErrorType.MISSING_PARAMETER));
                // else if (!(args.get(0) instanceof String representing a color)) errors.add(... TYPE_MISMATCH ...);
                break;
            case "lightsoff":
                if (args.size() != 0)
                    warnings.add(new ValidationWarning(line, charPos, "Function 'lightsOff' takes no arguments."));
                break;
            case "move": // Example: move(Position, Distance, Velocity)
                if (args.size() != 3)
                    errors.add(new ValidationError(line, charPos, "Function 'move' requires 3 arguments.", ErrorType.MISSING_PARAMETER));
                // Add type checks for each arg
                break;
            // Add other functions
            default:
                // Unknown function, or function with variable args not handled here
                break;
        }
    }

    private void processDSLFunction(figureParser.DslFunctionContext ctx) {
        if (ctx.functionCall() != null) {
            String functionName = extractFunctionName(ctx.functionCall());
            Map<String, Object> cmdParams = new HashMap<>();
            cmdParams.put("function", functionName);

            List<Object> arguments = new ArrayList<>();
            if (ctx.functionCall().args() != null) {
                arguments = extractArguments(ctx.functionCall().args()); // Uses command-specific arg extraction
                cmdParams.put("arguments", arguments);
            }

            validateFunctionArguments(functionName, arguments, ctx.functionCall()); // Validate args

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
        return "unknownFunction"; // Should not happen if grammar is correct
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
                return CommandType.UNKNOWN; // Or a specific default/error type
        }
    }

    private String determineBlockType(figureParser.BlockContext ctx) {
        // Check for the presence of the starting token of each block alternative.
        // T__13 corresponds to 'before', T__15 to 'group', and T__17 to 'after'
        // as per the generated figureParser.java from our grammar.
        if (ctx.getToken(figureParser.T__13, 0) != null) {
            return "before";
        }
        if (ctx.getToken(figureParser.T__15, 0) != null) {
            return "group";
        }
        if (ctx.getToken(figureParser.T__17, 0) != null) {
            return "after";
        }
        // Add other block types if defined in grammar
        return null; // Unknown block type
    }

    private CommandType getCommandTypeForBlock(String blockType) {
        if (blockType == null) return CommandType.UNKNOWN;
        switch (blockType) {
            case "before":
                return CommandType.BEFORE_BLOCK;
            case "group":
                return CommandType.GROUP_BLOCK;
            case "after":
                return CommandType.AFTER_BLOCK;
            default:
                return CommandType.UNKNOWN;
        }
    }

    private void validateTypeDeclaration(String type, String varName, Object value,
                                         figureParser.DeclarationContext ctx, boolean isInitializedByRHS) {
        // This is called in Pass 2, 'value' is the result of RHS processing.
        // 'isInitializedByRHS' means an RHS (value or constructor) was present.
        // The actual success of that initialization depends on 'value' not being null
        // (if null, errors during RHS processing were already logged).

        int line = ctx.getStart().getLine();
        int charPos = ctx.getStart().getCharPositionInLine();

        switch (type) {
            case "DroneType":
                if (!isInitializedByRHS) { // No explicit initializer like "DroneType dt = someValue;"
                    variables.put(varName, varName); // Its name is its implicit value
                } else if (value != null && !(value instanceof String)) {
                    // If it WAS initialized by RHS (e.g., "DroneType dt = someOtherVar;")
                    // and that someOtherVar resolved to something not a string, it could be a type mismatch.
                    // errors.add(new ValidationError(line, charPos, "DroneType variable '" + varName + "' initialized with a non-string value.", ErrorType.TYPE_MISMATCH));
                }
                // If isInitializedByRHS and value is null, it means the RHS (e.g., another variable) failed to resolve;
                // an error for that (e.g., undefined variable used in RHS) should have already been logged.
                break;
            case "Position":
                if (isInitializedByRHS && value != null && !(value instanceof Map)) { // Assuming Position is Map<String,Double>
                    errors.add(new ValidationError(line, charPos, "Position variable '" + varName + "' must be initialized with position coordinates (e.g., (1,2,3)) or another Position variable.", ErrorType.TYPE_MISMATCH));
                } else if (isInitializedByRHS && value instanceof Map) {
                    Map<?,?> posMap = (Map<?,?>) value;
                    if (!posMap.containsKey("x") || !posMap.containsKey("y") || !posMap.containsKey("z")) {
                        errors.add(new ValidationError(line, charPos, "Position data for '" + varName + "' is incomplete.", ErrorType.SEMANTIC_ERROR));
                    }
                }
                break;
            case "Distance":
            case "Velocity":
            case "Angle": // Added Angle
                if (isInitializedByRHS && value != null && !(value instanceof Number)) {
                    errors.add(new ValidationError(line, charPos, type + " variable '" + varName + "' must be initialized with a numeric value or expression.", ErrorType.TYPE_MISMATCH));
                } else if (value instanceof Number) {
                    double numValue = ((Number)value).doubleValue();
                    if (type.equals("Distance") && numValue < 0) {
                        errors.add(new ValidationError(line, charPos, "Distance cannot be negative: " + numValue, ErrorType.SEMANTIC_ERROR));
                    }
                    // Add other range checks, e.g., for Velocity, Angle
                }
                break;
            case "Line":
            case "Rectangle":
            case "Circle":
            case "Circumference":
                if (isInitializedByRHS && value == null) {
                    // Initialization was attempted via constructor but failed (error for specific arg already logged by extractConstructor/checkVariableUsage).
                    // Add a specific error for this object's failed initialization.
                    errors.add(new ValidationError(line, charPos, "Initialization of " + type + " variable '" + varName + "' failed due to issues with its constructor arguments.", ErrorType.SEMANTIC_ERROR));
                } else if (isInitializedByRHS && (!(value instanceof Map) || !((Map<?,?>)value).getOrDefault("type", null).equals(type))) {
                    // Check if the value is a map representing the constructor call, and type matches
                    // This case might be hit if constructor returned something unexpected but not null
                    errors.add(new ValidationError(line, charPos, type + " variable '" + varName + "' must be initialized with a " + type + " constructor; received incompatible type.", ErrorType.TYPE_MISMATCH));
                }
                // The requiresInitialization check (if !isInitializedByRHS && requiresInitialization(type)) is handled in visitScript's Pass 2 loop.
                break;
            // Add cases for Color, Boolean, String, Number if they are explicit types
            default:
                // Unknown type error already added in Pass 1
                break;
        }
    }

}