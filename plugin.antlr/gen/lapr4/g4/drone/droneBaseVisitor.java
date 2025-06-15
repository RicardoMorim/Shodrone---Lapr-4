// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/drone.g4 by ANTLR 4.13.2
package lapr4.g4;
import org.antlr.v4.runtime.tree.AbstractParseTreeVisitor;

/**
 * This class provides an empty implementation of {@link droneVisitor},
 * which can be extended to create a visitor which only needs to handle a subset
 * of the available methods.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for operations with no return type.
 */
@SuppressWarnings("CheckReturnValue")
public class droneBaseVisitor<T> extends AbstractParseTreeVisitor<T> implements droneVisitor<T> {
    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitStart(droneParser.StartContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitScript(droneParser.ScriptContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitVersion(droneParser.VersionContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitDeclaration(droneParser.DeclarationContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitValue(droneParser.ValueContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitPosition(droneParser.PositionContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitArrayOfPositions(droneParser.ArrayOfPositionsContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitVectorOp(droneParser.VectorOpContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitMathExpr(droneParser.MathExprContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitMathTerm(droneParser.MathTermContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitMathFactor(droneParser.MathFactorContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitInstructions(droneParser.InstructionsContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitInstruction(droneParser.InstructionContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitErrorRecovery(droneParser.ErrorRecoveryContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitFunctionCall(droneParser.FunctionCallContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitArgs(droneParser.ArgsContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitArg(droneParser.ArgContext ctx) { return visitChildren(ctx); }
}