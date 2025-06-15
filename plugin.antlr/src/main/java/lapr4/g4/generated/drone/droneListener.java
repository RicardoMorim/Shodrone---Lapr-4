// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/drone.g4 by ANTLR 4.13.2
package lapr4.g4.generated.drone;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link droneParser}.
 */
public interface droneListener extends ParseTreeListener {
    /**
     * Enter a parse tree produced by {@link droneParser#start}.
     *
     * @param ctx the parse tree
     */
    void enterStart(droneParser.StartContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#start}.
     *
     * @param ctx the parse tree
     */
    void exitStart(droneParser.StartContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#script}.
     *
     * @param ctx the parse tree
     */
    void enterScript(droneParser.ScriptContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#script}.
     *
     * @param ctx the parse tree
     */
    void exitScript(droneParser.ScriptContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#version}.
     *
     * @param ctx the parse tree
     */
    void enterVersion(droneParser.VersionContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#version}.
     *
     * @param ctx the parse tree
     */
    void exitVersion(droneParser.VersionContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#declaration}.
     *
     * @param ctx the parse tree
     */
    void enterDeclaration(droneParser.DeclarationContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#declaration}.
     *
     * @param ctx the parse tree
     */
    void exitDeclaration(droneParser.DeclarationContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#value}.
     *
     * @param ctx the parse tree
     */
    void enterValue(droneParser.ValueContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#value}.
     *
     * @param ctx the parse tree
     */
    void exitValue(droneParser.ValueContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#position}.
     *
     * @param ctx the parse tree
     */
    void enterPosition(droneParser.PositionContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#position}.
     *
     * @param ctx the parse tree
     */
    void exitPosition(droneParser.PositionContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#arrayOfPositions}.
     *
     * @param ctx the parse tree
     */
    void enterArrayOfPositions(droneParser.ArrayOfPositionsContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#arrayOfPositions}.
     *
     * @param ctx the parse tree
     */
    void exitArrayOfPositions(droneParser.ArrayOfPositionsContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#vectorOp}.
     *
     * @param ctx the parse tree
     */
    void enterVectorOp(droneParser.VectorOpContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#vectorOp}.
     *
     * @param ctx the parse tree
     */
    void exitVectorOp(droneParser.VectorOpContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#mathExpr}.
     *
     * @param ctx the parse tree
     */
    void enterMathExpr(droneParser.MathExprContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#mathExpr}.
     *
     * @param ctx the parse tree
     */
    void exitMathExpr(droneParser.MathExprContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#mathTerm}.
     *
     * @param ctx the parse tree
     */
    void enterMathTerm(droneParser.MathTermContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#mathTerm}.
     *
     * @param ctx the parse tree
     */
    void exitMathTerm(droneParser.MathTermContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#mathFactor}.
     *
     * @param ctx the parse tree
     */
    void enterMathFactor(droneParser.MathFactorContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#mathFactor}.
     *
     * @param ctx the parse tree
     */
    void exitMathFactor(droneParser.MathFactorContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#instructions}.
     *
     * @param ctx the parse tree
     */
    void enterInstructions(droneParser.InstructionsContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#instructions}.
     *
     * @param ctx the parse tree
     */
    void exitInstructions(droneParser.InstructionsContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#instruction}.
     *
     * @param ctx the parse tree
     */
    void enterInstruction(droneParser.InstructionContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#instruction}.
     *
     * @param ctx the parse tree
     */
    void exitInstruction(droneParser.InstructionContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#errorRecovery}.
     *
     * @param ctx the parse tree
     */
    void enterErrorRecovery(droneParser.ErrorRecoveryContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#errorRecovery}.
     *
     * @param ctx the parse tree
     */
    void exitErrorRecovery(droneParser.ErrorRecoveryContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#functionCall}.
     *
     * @param ctx the parse tree
     */
    void enterFunctionCall(droneParser.FunctionCallContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#functionCall}.
     *
     * @param ctx the parse tree
     */
    void exitFunctionCall(droneParser.FunctionCallContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#args}.
     *
     * @param ctx the parse tree
     */
    void enterArgs(droneParser.ArgsContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#args}.
     *
     * @param ctx the parse tree
     */
    void exitArgs(droneParser.ArgsContext ctx);

    /**
     * Enter a parse tree produced by {@link droneParser#arg}.
     *
     * @param ctx the parse tree
     */
    void enterArg(droneParser.ArgContext ctx);

    /**
     * Exit a parse tree produced by {@link droneParser#arg}.
     *
     * @param ctx the parse tree
     */
    void exitArg(droneParser.ArgContext ctx);
}