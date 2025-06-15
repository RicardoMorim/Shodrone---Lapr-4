// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/figure.g4 by ANTLR 4.13.2
package lapr4.g4.generated.figure;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link figureParser}.
 */
public interface figureListener extends ParseTreeListener {
    /**
     * Enter a parse tree produced by {@link figureParser#start}.
     *
     * @param ctx the parse tree
     */
    void enterStart(figureParser.StartContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#start}.
     *
     * @param ctx the parse tree
     */
    void exitStart(figureParser.StartContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#script}.
     *
     * @param ctx the parse tree
     */
    void enterScript(figureParser.ScriptContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#script}.
     *
     * @param ctx the parse tree
     */
    void exitScript(figureParser.ScriptContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#version}.
     *
     * @param ctx the parse tree
     */
    void enterVersion(figureParser.VersionContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#version}.
     *
     * @param ctx the parse tree
     */
    void exitVersion(figureParser.VersionContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#declaration}.
     *
     * @param ctx the parse tree
     */
    void enterDeclaration(figureParser.DeclarationContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#declaration}.
     *
     * @param ctx the parse tree
     */
    void exitDeclaration(figureParser.DeclarationContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#value}.
     *
     * @param ctx the parse tree
     */
    void enterValue(figureParser.ValueContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#value}.
     *
     * @param ctx the parse tree
     */
    void exitValue(figureParser.ValueContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#position}.
     *
     * @param ctx the parse tree
     */
    void enterPosition(figureParser.PositionContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#position}.
     *
     * @param ctx the parse tree
     */
    void exitPosition(figureParser.PositionContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#mathExpr}.
     *
     * @param ctx the parse tree
     */
    void enterMathExpr(figureParser.MathExprContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#mathExpr}.
     *
     * @param ctx the parse tree
     */
    void exitMathExpr(figureParser.MathExprContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#mathTerm}.
     *
     * @param ctx the parse tree
     */
    void enterMathTerm(figureParser.MathTermContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#mathTerm}.
     *
     * @param ctx the parse tree
     */
    void exitMathTerm(figureParser.MathTermContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#mathFactor}.
     *
     * @param ctx the parse tree
     */
    void enterMathFactor(figureParser.MathFactorContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#mathFactor}.
     *
     * @param ctx the parse tree
     */
    void exitMathFactor(figureParser.MathFactorContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#constructor}.
     *
     * @param ctx the parse tree
     */
    void enterConstructor(figureParser.ConstructorContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#constructor}.
     *
     * @param ctx the parse tree
     */
    void exitConstructor(figureParser.ConstructorContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#args}.
     *
     * @param ctx the parse tree
     */
    void enterArgs(figureParser.ArgsContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#args}.
     *
     * @param ctx the parse tree
     */
    void exitArgs(figureParser.ArgsContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#arg}.
     *
     * @param ctx the parse tree
     */
    void enterArg(figureParser.ArgContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#arg}.
     *
     * @param ctx the parse tree
     */
    void exitArg(figureParser.ArgContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#commands}.
     *
     * @param ctx the parse tree
     */
    void enterCommands(figureParser.CommandsContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#commands}.
     *
     * @param ctx the parse tree
     */
    void exitCommands(figureParser.CommandsContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#command}.
     *
     * @param ctx the parse tree
     */
    void enterCommand(figureParser.CommandContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#command}.
     *
     * @param ctx the parse tree
     */
    void exitCommand(figureParser.CommandContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#objFunctionCall}.
     *
     * @param ctx the parse tree
     */
    void enterObjFunctionCall(figureParser.ObjFunctionCallContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#objFunctionCall}.
     *
     * @param ctx the parse tree
     */
    void exitObjFunctionCall(figureParser.ObjFunctionCallContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#dslFunction}.
     *
     * @param ctx the parse tree
     */
    void enterDslFunction(figureParser.DslFunctionContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#dslFunction}.
     *
     * @param ctx the parse tree
     */
    void exitDslFunction(figureParser.DslFunctionContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#functionCall}.
     *
     * @param ctx the parse tree
     */
    void enterFunctionCall(figureParser.FunctionCallContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#functionCall}.
     *
     * @param ctx the parse tree
     */
    void exitFunctionCall(figureParser.FunctionCallContext ctx);

    /**
     * Enter a parse tree produced by {@link figureParser#block}.
     *
     * @param ctx the parse tree
     */
    void enterBlock(figureParser.BlockContext ctx);

    /**
     * Exit a parse tree produced by {@link figureParser#block}.
     *
     * @param ctx the parse tree
     */
    void exitBlock(figureParser.BlockContext ctx);
}