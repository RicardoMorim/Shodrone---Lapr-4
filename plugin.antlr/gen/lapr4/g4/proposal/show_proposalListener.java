// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/show_proposal.g4 by ANTLR 4.13.2
package lapr4.g4.generated.proposal;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link show_proposalParser}.
 */
public interface show_proposalListener extends ParseTreeListener {
    /**
     * Enter a parse tree produced by {@link show_proposalParser#start}.
     *
     * @param ctx the parse tree
     */
    void enterStart(show_proposalParser.StartContext ctx);

    /**
     * Exit a parse tree produced by {@link show_proposalParser#start}.
     *
     * @param ctx the parse tree
     */
    void exitStart(show_proposalParser.StartContext ctx);

    /**
     * Enter a parse tree produced by {@link show_proposalParser#att}.
     *
     * @param ctx the parse tree
     */
    void enterAtt(show_proposalParser.AttContext ctx);

    /**
     * Exit a parse tree produced by {@link show_proposalParser#att}.
     *
     * @param ctx the parse tree
     */
    void exitAtt(show_proposalParser.AttContext ctx);
}