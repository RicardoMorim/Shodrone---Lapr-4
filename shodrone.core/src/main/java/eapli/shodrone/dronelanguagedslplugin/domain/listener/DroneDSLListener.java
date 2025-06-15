package eapli.shodrone.dronelanguagedslplugin.domain.listener;

import eapli.shodrone.figureanalysisdslplugin.domain.ErrorType;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationError;
import lapr4.g4.generated.drone.droneBaseListener;
import lapr4.g4.generated.drone.droneParser;
import org.antlr.v4.runtime.tree.ErrorNode;

import java.util.ArrayList;
import java.util.List;

/**
 * Custom listener for drone DSL parsing that collects parsing information and errors.
 * Extends the ANTLR-generated base listener to provide domain-specific error handling.
 */
public class DroneDSLListener extends droneBaseListener {

    private final List<ValidationError> errors;
    private final List<String> parseInfo;

    /**
     * Instantiates a new Drone dsl listener.
     */
    public DroneDSLListener() {
        this.errors = new ArrayList<>();
        this.parseInfo = new ArrayList<>();
    }

    /**
     * Gets all validation errors collected during parsing.
     *
     * @return list of validation errors
     */
    public List<ValidationError> getErrors() {
        return new ArrayList<>(errors);
    }

    /**
     * Gets parsing information collected during traversal.
     *
     * @return list of parsing information strings
     */
    public List<String> getParseInfo() {
        return new ArrayList<>(parseInfo);
    }

    /**
     * Clears all collected errors and parse information.
     */
    public void clear() {
        errors.clear();
        parseInfo.clear();
    }

    @Override
    public void enterStart(droneParser.StartContext ctx) {
        parseInfo.add("Entering drone DSL script parsing");
    }

    @Override
    public void exitStart(droneParser.StartContext ctx) {
        parseInfo.add("Completed drone DSL script parsing");
    }

    @Override
    public void enterScript(droneParser.ScriptContext ctx) {
        parseInfo.add("Entering script body");
    }

    @Override
    public void exitScript(droneParser.ScriptContext ctx) {
        parseInfo.add("Exiting script body");
    }

    @Override
    public void enterVersion(droneParser.VersionContext ctx) {
        parseInfo.add("Processing drone version declaration");
    }

    @Override
    public void exitVersion(droneParser.VersionContext ctx) {
        if (ctx.DRONETYPE() != null && ctx.NUMBER() != null) {
            String droneType = ctx.DRONETYPE().getText();
            String version = ctx.NUMBER().getText();
            parseInfo.add("Found drone type: " + droneType + ", version: " + version);

            // Validate version format
            if (!isValidVersionFormat(version)) {
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        "Invalid version format: " + version + ". Expected numeric format like 0.86 or 0.666",
                        ErrorType.SEMANTIC_ERROR
                ));
            }

            // Validate drone type
            if (!isValidDroneType(droneType)) {
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        "Invalid drone type: " + droneType + ". Expected 'DroneOne' or 'DroneTwo'",
                        ErrorType.SEMANTIC_ERROR
                ));
            }
        }
    }

    @Override
    public void enterDeclaration(droneParser.DeclarationContext ctx) {
        if (ctx.TYPE() != null && ctx.VARNAME() != null) {
            String type = ctx.TYPE().getText();
            String varName = ctx.VARNAME().getText();
            parseInfo.add("Declaring variable: " + varName + " of type: " + type);
        }
    }

    @Override
    public void exitDeclaration(droneParser.DeclarationContext ctx) {
        if (ctx.TYPE() != null && ctx.VARNAME() != null) {
            String type = ctx.TYPE().getText();
            String varName = ctx.VARNAME().getText();

            // Validate variable naming conventions
            if (!isValidVariableName(varName)) {
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        "Invalid variable name: " + varName + ". Variable names must start with a lowercase letter and contain only letters, digits, and underscores",
                        ErrorType.SEMANTIC_ERROR
                ));
            }

            // Validate type name
            if (!isValidTypeName(type)) {
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        "Invalid type name: " + type,
                        ErrorType.TYPE_MISMATCH
                ));
            }

            parseInfo.add("Completed declaration of: " + varName);
        }
    }

    @Override
    public void enterValue(droneParser.ValueContext ctx) {
        parseInfo.add("Processing value expression");
    }

    @Override
    public void exitValue(droneParser.ValueContext ctx) {
        parseInfo.add("Completed value expression");
    }

    @Override
    public void enterPosition(droneParser.PositionContext ctx) {
        parseInfo.add("Processing position coordinates");
    }

    @Override
    public void exitPosition(droneParser.PositionContext ctx) {
        // Validate position has exactly 3 coordinates
        int numberCount = 0;
        if (ctx.NUMBER() != null) {
            numberCount += ctx.NUMBER().size();
        }
        if (ctx.NEGATIVE() != null) {
            numberCount += ctx.NEGATIVE().size();
        }

        if (numberCount != 3) {
            errors.add(new ValidationError(
                    ctx.getStart().getLine(),
                    ctx.getStart().getCharPositionInLine(),
                    "Position must have exactly 3 coordinates (x, y, z)",
                    ErrorType.SEMANTIC_ERROR
            ));
        }
        parseInfo.add("Completed position with " + numberCount + " coordinates");
    }

    @Override
    public void enterArrayOfPositions(droneParser.ArrayOfPositionsContext ctx) {
        parseInfo.add("Processing array of positions");
    }

    @Override
    public void exitArrayOfPositions(droneParser.ArrayOfPositionsContext ctx) {
        int positionCount = ctx.position() != null ? ctx.position().size() : 0;
        parseInfo.add("Completed array with " + positionCount + " positions");
    }

    @Override
    public void enterVectorOp(droneParser.VectorOpContext ctx) {
        parseInfo.add("Processing vector operation");
    }

    @Override
    public void exitVectorOp(droneParser.VectorOpContext ctx) {
        if (ctx.position() == null || ctx.position().size() != 2) {
            errors.add(new ValidationError(
                    ctx.getStart().getLine(),
                    ctx.getStart().getCharPositionInLine(),
                    "Vector operation requires exactly 2 positions",
                    ErrorType.SEMANTIC_ERROR
            ));
        }
        parseInfo.add("Completed vector operation");
    }

    @Override
    public void enterMathExpr(droneParser.MathExprContext ctx) {
        parseInfo.add("Processing mathematical expression");
    }

    @Override
    public void exitMathExpr(droneParser.MathExprContext ctx) {
        parseInfo.add("Completed mathematical expression");
    }

    @Override
    public void enterInstructions(droneParser.InstructionsContext ctx) {
        parseInfo.add("Entering instructions section");
    }

    @Override
    public void exitInstructions(droneParser.InstructionsContext ctx) {
        int instructionCount = ctx.instruction() != null ? ctx.instruction().size() : 0;
        parseInfo.add("Completed instructions section with " + instructionCount + " instructions");
    }

    @Override
    public void enterInstruction(droneParser.InstructionContext ctx) {
        parseInfo.add("Processing instruction at line " + ctx.getStart().getLine());
    }

    @Override
    public void exitInstruction(droneParser.InstructionContext ctx) {
        parseInfo.add("Completed instruction processing");
    }

    @Override
    public void enterFunctionCall(droneParser.FunctionCallContext ctx) {
        if (ctx.FNAME() != null) {
            String functionName = ctx.FNAME().getText();
            parseInfo.add("Calling function: " + functionName);

            // Validate function name
            if (!isValidFunctionName(functionName)) {
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        "Unknown function: " + functionName,
                        ErrorType.INVALID_COMMAND
                ));
            }
        }
    }

    @Override
    public void exitFunctionCall(droneParser.FunctionCallContext ctx) {
        parseInfo.add("Completed function call");
    }

    @Override
    public void enterArgs(droneParser.ArgsContext ctx) {
        parseInfo.add("Processing function arguments");
    }

    @Override
    public void exitArgs(droneParser.ArgsContext ctx) {
        int argCount = ctx.arg() != null ? ctx.arg().size() : 0;
        parseInfo.add("Completed arguments processing with " + argCount + " arguments");
    }

    @Override
    public void visitErrorNode(ErrorNode node) {
        errors.add(new ValidationError(
                node.getSymbol().getLine(),
                node.getSymbol().getCharPositionInLine(),
                "Syntax error: " + node.getText(),
                ErrorType.SYNTAX_ERROR
        ));
    }

    // Validation helper methods

    private boolean isValidVersionFormat(String version) {
        return version.matches("\\d+(\\.\\d+)*");
    }

    private boolean isValidDroneType(String droneType) {
        return "DroneOne".equals(droneType) || "DroneTwo".equals(droneType);
    }

    private boolean isValidVariableName(String varName) {
        return varName.matches("[a-z][a-zA-Z0-9_]*");
    }

    private boolean isValidTypeName(String typeName) {
        return typeName.matches("(Position|Point|Vector|LinearVelocity|AngularVelocity|Distance|Time)");
    }

    private boolean isValidFunctionName(String functionName) {
        return functionName.matches("(takeOff|land|move|movePath|moveCircle|hoover|lightsOn|lightsOff|blink)");
    }
}
