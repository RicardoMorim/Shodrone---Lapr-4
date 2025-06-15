package eapli.shodrone.figureanalysisdslplugin.domain.visitor;

import eapli.shodrone.figureanalysisdslplugin.domain.ErrorType;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationError;
import lapr4.g4.generated.figure.figureBaseListener;
import lapr4.g4.generated.figure.figureParser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ErrorNode;

import java.util.ArrayList;
import java.util.List;

/**
 * Custom listener for DSL figure parsing that collects parsing information and errors.
 * Extends the ANTLR-generated base listener to provide domain-specific error handling.
 */
public class FigureDSLListener extends figureBaseListener {

    private final List<ValidationError> errors;
    private final List<String> parseInfo;

    /**
     * Instantiates a new Figure dsl listener.
     */
    public FigureDSLListener() {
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
    public void enterStart(figureParser.StartContext ctx) {
        parseInfo.add("Entering DSL script parsing");
    }

    @Override
    public void exitStart(figureParser.StartContext ctx) {
        parseInfo.add("Completed DSL script parsing");
    }

    @Override
    public void enterScript(figureParser.ScriptContext ctx) {
        parseInfo.add("Entering script body");
    }

    @Override
    public void exitScript(figureParser.ScriptContext ctx) {
        parseInfo.add("Exiting script body");
    }

    @Override
    public void enterVersion(figureParser.VersionContext ctx) {
        parseInfo.add("Processing DSL version declaration");
    }

    @Override
    public void exitVersion(figureParser.VersionContext ctx) {
        if (ctx.VERSION() != null) {
            String version = ctx.VERSION().getText();
            parseInfo.add("Found DSL version: " + version);

            // Validate version format
            if (!isValidVersionFormat(version)) {
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        "Invalid version format: " + version + ". Expected format: x.y",
                        ErrorType.SEMANTIC_ERROR
                ));
            }
        }
    }

    @Override
    public void enterDeclaration(figureParser.DeclarationContext ctx) {
        if (ctx.TYPE() != null && ctx.VARNAME() != null) {
            String type = ctx.TYPE().getText();
            String varName = ctx.VARNAME().getText();
            parseInfo.add("Declaring variable: " + varName + " of type: " + type);
        }
    }

    @Override
    public void exitDeclaration(figureParser.DeclarationContext ctx) {
        if (ctx.TYPE() != null && ctx.VARNAME() != null) {
            String type = ctx.TYPE().getText();
            String varName = ctx.VARNAME().getText();

            // Validate variable naming conventions
            if (!isValidVariableName(varName)) {
                errors.add(new ValidationError(
                        ctx.getStart().getLine(),
                        ctx.getStart().getCharPositionInLine(),
                        "Invalid variable name: " + varName + ". Variable names must start with a letter and contain only letters, digits, and underscores",
                        ErrorType.SEMANTIC_ERROR
                ));
            }

            parseInfo.add("Completed declaration of: " + varName);
        }
    }

    @Override
    public void enterCommand(figureParser.CommandContext ctx) {
        parseInfo.add("Processing command at line " + ctx.getStart().getLine());
    }

    @Override
    public void exitCommand(figureParser.CommandContext ctx) {
        parseInfo.add("Completed command processing");
    }

    @Override
    public void enterBlock(figureParser.BlockContext ctx) {
        String blockType = determineBlockType(ctx);
        parseInfo.add("Entering " + blockType + " block");
    }

    @Override
    public void exitBlock(figureParser.BlockContext ctx) {
        String blockType = determineBlockType(ctx);
        parseInfo.add("Exiting " + blockType + " block");
    }

    @Override
    public void enterObjFunctionCall(figureParser.ObjFunctionCallContext ctx) {
        if (ctx.VARNAME() != null) {
            parseInfo.add("Processing object function call on: " + ctx.VARNAME().getText());
        }
    }

    @Override
    public void exitObjFunctionCall(figureParser.ObjFunctionCallContext ctx) {
        parseInfo.add("Completed object function call");
    }

    @Override
    public void enterDslFunction(figureParser.DslFunctionContext ctx) {
        parseInfo.add("Processing DSL function call");
    }

    @Override
    public void exitDslFunction(figureParser.DslFunctionContext ctx) {
        parseInfo.add("Completed DSL function call");
    }

    @Override
    public void enterFunctionCall(figureParser.FunctionCallContext ctx) {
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
    public void enterPosition(figureParser.PositionContext ctx) {
        parseInfo.add("Processing position coordinates");
    }

    @Override
    public void exitPosition(figureParser.PositionContext ctx) {
        // Validate position has exactly 3 coordinates
        if (ctx.NUMBER() == null || ctx.NUMBER().size() != 3) {
            errors.add(new ValidationError(
                    ctx.getStart().getLine(),
                    ctx.getStart().getCharPositionInLine(),
                    "Position must have exactly 3 coordinates (x, y, z)",
                    ErrorType.SEMANTIC_ERROR
            ));
        }
        parseInfo.add("Completed position processing");
    }

    @Override
    public void visitErrorNode(ErrorNode node) {
        errors.add(new ValidationError(
                node.getSymbol().getLine(),
                node.getSymbol().getCharPositionInLine(),
                "Parse error: " + node.getText(),
                ErrorType.SYNTAX_ERROR
        ));
        parseInfo.add("Parse error encountered: " + node.getText());
    }

    @Override
    public void enterEveryRule(ParserRuleContext ctx) {
        // Generic rule entry - can be used for debugging
    }

    @Override
    public void exitEveryRule(ParserRuleContext ctx) {
        // Generic rule exit - can be used for debugging
    }

    private boolean isValidVersionFormat(String version) {
        // Simple version validation: should be in format x.y
        return version.matches("^\\d+\\.\\d+$");
    }

    private boolean isValidVariableName(String varName) {
        // Variable names must start with letter, contain only letters, digits, underscores
        return varName.matches("^[a-zA-Z][a-zA-Z0-9_]*$");
    }

    private boolean isValidFunctionName(String functionName) {
        // List of valid function names based on your grammar
        String[] validFunctions = {
                "move", "rotate", "lightsOn", "lightsOff", "pause", "movePos",
                "forward", "backward", "left", "right", "up", "down"
        };

        for (String validFunction : validFunctions) {
            if (validFunction.equalsIgnoreCase(functionName)) {
                return true;
            }
        }
        return false;
    }

    private String determineBlockType(figureParser.BlockContext ctx) {
        String text = ctx.getText();
        if (text.startsWith("before")) {
            return "before";
        } else if (text.startsWith("group")) {
            return "group";
        } else if (text.startsWith("after")) {
            return "after";
        }
        return "unknown";
    }
}