// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/show.g4 by ANTLR 4.13.2
package lapr4.g4.generated.show;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link showParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for operations with no return type.
 */
public interface showVisitor<T> extends ParseTreeVisitor<T> {
    /**
     * Visit a parse tree produced by {@link showParser#start}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitStart(showParser.StartContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#script}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitScript(showParser.ScriptContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#version}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitVersion(showParser.VersionContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#showDefinitions}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitShowDefinitions(showParser.ShowDefinitionsContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#showDefinition}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitShowDefinition(showParser.ShowDefinitionContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#variableDeclarations}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitVariableDeclarations(showParser.VariableDeclarationsContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#variableDeclaration}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitVariableDeclaration(showParser.VariableDeclarationContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#value}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitValue(showParser.ValueContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#position}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitPosition(showParser.PositionContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#mathExpr}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitMathExpr(showParser.MathExprContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#mathTerm}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitMathTerm(showParser.MathTermContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#mathFactor}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitMathFactor(showParser.MathFactorContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#constructor}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitConstructor(showParser.ConstructorContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#args}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitArgs(showParser.ArgsContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#arg}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitArg(showParser.ArgContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#showBlock}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitShowBlock(showParser.ShowBlockContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#showElement}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitShowElement(showParser.ShowElementContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#figureBlock}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitFigureBlock(showParser.FigureBlockContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#figureContent}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitFigureContent(showParser.FigureContentContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#figureProperty}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitFigureProperty(showParser.FigurePropertyContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#figureElement}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitFigureElement(showParser.FigureElementContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#transitionBlock}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitTransitionBlock(showParser.TransitionBlockContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#transitionContent}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitTransitionContent(showParser.TransitionContentContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#finishConfiguration}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitFinishConfiguration(showParser.FinishConfigurationContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#commands}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitCommands(showParser.CommandsContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#command}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitCommand(showParser.CommandContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#objectMethod}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitObjectMethod(showParser.ObjectMethodContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#function}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitFunction(showParser.FunctionContext ctx);

    /**
     * Visit a parse tree produced by {@link showParser#block}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitBlock(showParser.BlockContext ctx);
}