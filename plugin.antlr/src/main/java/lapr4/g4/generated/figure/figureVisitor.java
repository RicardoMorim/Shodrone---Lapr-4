// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/figure.g4 by ANTLR 4.13.2
package lapr4.g4.generated.figure;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link figureParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for operations with no return type.
 */
public interface figureVisitor<T> extends ParseTreeVisitor<T> {
    /**
     * Visit a parse tree produced by {@link figureParser#start}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitStart(figureParser.StartContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#script}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitScript(figureParser.ScriptContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#version}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitVersion(figureParser.VersionContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#declaration}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitDeclaration(figureParser.DeclarationContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#value}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitValue(figureParser.ValueContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#position}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitPosition(figureParser.PositionContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#mathExpr}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitMathExpr(figureParser.MathExprContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#mathTerm}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitMathTerm(figureParser.MathTermContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#mathFactor}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitMathFactor(figureParser.MathFactorContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#constructor}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitConstructor(figureParser.ConstructorContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#args}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitArgs(figureParser.ArgsContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#arg}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitArg(figureParser.ArgContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#commands}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitCommands(figureParser.CommandsContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#command}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitCommand(figureParser.CommandContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#objFunctionCall}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitObjFunctionCall(figureParser.ObjFunctionCallContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#dslFunction}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitDslFunction(figureParser.DslFunctionContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#functionCall}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitFunctionCall(figureParser.FunctionCallContext ctx);

    /**
     * Visit a parse tree produced by {@link figureParser#block}.
     *
     * @param ctx the parse tree
     * @return the visitor result
     */
    T visitBlock(figureParser.BlockContext ctx);
}