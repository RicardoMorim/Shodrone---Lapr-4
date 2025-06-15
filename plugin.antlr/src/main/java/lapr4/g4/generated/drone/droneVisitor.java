// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/drone.g4 by ANTLR 4.13.2
package lapr4.g4.generated.drone;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link droneParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for operations with no return type.
 */
public interface droneVisitor<T> extends ParseTreeVisitor<T> {
    /**
     * Visit a parse tree produced by {@link droneParser#start}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitStart(droneParser.StartContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#script}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitScript(droneParser.ScriptContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#version}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitVersion(droneParser.VersionContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#declaration}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitDeclaration(droneParser.DeclarationContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#value}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitValue(droneParser.ValueContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#position}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitPosition(droneParser.PositionContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#arrayOfPositions}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitArrayOfPositions(droneParser.ArrayOfPositionsContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#vectorOp}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitVectorOp(droneParser.VectorOpContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#mathExpr}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitMathExpr(droneParser.MathExprContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#mathTerm}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitMathTerm(droneParser.MathTermContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#mathFactor}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitMathFactor(droneParser.MathFactorContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#instructions}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitInstructions(droneParser.InstructionsContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#instruction}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitInstruction(droneParser.InstructionContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#errorRecovery}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitErrorRecovery(droneParser.ErrorRecoveryContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#functionCall}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitFunctionCall(droneParser.FunctionCallContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#args}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitArgs(droneParser.ArgsContext ctx);

    /**
     * Visit a parse tree produced by {@link droneParser#arg}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitArg(droneParser.ArgContext ctx);
}