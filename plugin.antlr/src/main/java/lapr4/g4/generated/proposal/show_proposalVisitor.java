// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/show_proposal.g4 by ANTLR 4.13.2
package lapr4.g4.generated.proposal;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link show_proposalParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for operations with no return type.
 */
public interface show_proposalVisitor<T> extends ParseTreeVisitor<T> {
    /**
     * Visit a parse tree produced by {@link show_proposalParser#start}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitStart(show_proposalParser.StartContext ctx);

    /**
     * Visit a parse tree produced by {@link show_proposalParser#att}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitAtt(show_proposalParser.AttContext ctx);
}