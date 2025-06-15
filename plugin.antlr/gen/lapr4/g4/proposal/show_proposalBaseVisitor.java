// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/show_proposal.g4 by ANTLR 4.13.2
package lapr4.g4.generated.proposal;
import org.antlr.v4.runtime.tree.AbstractParseTreeVisitor;

/**
 * This class provides an empty implementation of {@link show_proposalVisitor},
 * which can be extended to create a visitor which only needs to handle a subset
 * of the available methods.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for operations with no return type.
 */
@SuppressWarnings("CheckReturnValue")
public class show_proposalBaseVisitor<T> extends AbstractParseTreeVisitor<T> implements show_proposalVisitor<T> {
    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitStart(show_proposalParser.StartContext ctx) { return visitChildren(ctx); }

    /**
     * {@inheritDoc}
     *
     * <p>The default implementation returns the result of calling
     * {@link #visitChildren} on {@code ctx}.</p>
     *
     * @param ctx the ctx
     * @return the t
     */
    @Override public T visitAtt(show_proposalParser.AttContext ctx) { return visitChildren(ctx); }
}