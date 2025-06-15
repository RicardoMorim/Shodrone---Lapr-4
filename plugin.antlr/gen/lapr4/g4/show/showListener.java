// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/show.g4 by ANTLR 4.13.2
package lapr4.g4.generated.show;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link showParser}.
 */
public interface showListener extends ParseTreeListener {
    /**
     * Enter a parse tree produced by {@link showParser#start}.
     *
     * @param ctx the parse tree
     */
    void enterStart(showParser.StartContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#start}.
     *
     * @param ctx the parse tree
     */
    void exitStart(showParser.StartContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#script}.
     *
     * @param ctx the parse tree
     */
    void enterScript(showParser.ScriptContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#script}.
     *
     * @param ctx the parse tree
     */
    void exitScript(showParser.ScriptContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#version}.
     *
     * @param ctx the parse tree
     */
    void enterVersion(showParser.VersionContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#version}.
     *
     * @param ctx the parse tree
     */
    void exitVersion(showParser.VersionContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#showDefinitions}.
     *
     * @param ctx the parse tree
     */
    void enterShowDefinitions(showParser.ShowDefinitionsContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#showDefinitions}.
     *
     * @param ctx the parse tree
     */
    void exitShowDefinitions(showParser.ShowDefinitionsContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#showDefinition}.
     *
     * @param ctx the parse tree
     */
    void enterShowDefinition(showParser.ShowDefinitionContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#showDefinition}.
     *
     * @param ctx the parse tree
     */
    void exitShowDefinition(showParser.ShowDefinitionContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#variableDeclarations}.
     *
     * @param ctx the parse tree
     */
    void enterVariableDeclarations(showParser.VariableDeclarationsContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#variableDeclarations}.
     *
     * @param ctx the parse tree
     */
    void exitVariableDeclarations(showParser.VariableDeclarationsContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#variableDeclaration}.
     *
     * @param ctx the parse tree
     */
    void enterVariableDeclaration(showParser.VariableDeclarationContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#variableDeclaration}.
     *
     * @param ctx the parse tree
     */
    void exitVariableDeclaration(showParser.VariableDeclarationContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#value}.
     *
     * @param ctx the parse tree
     */
    void enterValue(showParser.ValueContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#value}.
     *
     * @param ctx the parse tree
     */
    void exitValue(showParser.ValueContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#position}.
     *
     * @param ctx the parse tree
     */
    void enterPosition(showParser.PositionContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#position}.
     *
     * @param ctx the parse tree
     */
    void exitPosition(showParser.PositionContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#mathExpr}.
     *
     * @param ctx the parse tree
     */
    void enterMathExpr(showParser.MathExprContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#mathExpr}.
     *
     * @param ctx the parse tree
     */
    void exitMathExpr(showParser.MathExprContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#mathTerm}.
     *
     * @param ctx the parse tree
     */
    void enterMathTerm(showParser.MathTermContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#mathTerm}.
     *
     * @param ctx the parse tree
     */
    void exitMathTerm(showParser.MathTermContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#mathFactor}.
     *
     * @param ctx the parse tree
     */
    void enterMathFactor(showParser.MathFactorContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#mathFactor}.
     *
     * @param ctx the parse tree
     */
    void exitMathFactor(showParser.MathFactorContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#constructor}.
     *
     * @param ctx the parse tree
     */
    void enterConstructor(showParser.ConstructorContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#constructor}.
     *
     * @param ctx the parse tree
     */
    void exitConstructor(showParser.ConstructorContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#args}.
     *
     * @param ctx the parse tree
     */
    void enterArgs(showParser.ArgsContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#args}.
     *
     * @param ctx the parse tree
     */
    void exitArgs(showParser.ArgsContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#arg}.
     *
     * @param ctx the parse tree
     */
    void enterArg(showParser.ArgContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#arg}.
     *
     * @param ctx the parse tree
     */
    void exitArg(showParser.ArgContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#showBlock}.
     *
     * @param ctx the parse tree
     */
    void enterShowBlock(showParser.ShowBlockContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#showBlock}.
     *
     * @param ctx the parse tree
     */
    void exitShowBlock(showParser.ShowBlockContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#showElement}.
     *
     * @param ctx the parse tree
     */
    void enterShowElement(showParser.ShowElementContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#showElement}.
     *
     * @param ctx the parse tree
     */
    void exitShowElement(showParser.ShowElementContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#figureBlock}.
     *
     * @param ctx the parse tree
     */
    void enterFigureBlock(showParser.FigureBlockContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#figureBlock}.
     *
     * @param ctx the parse tree
     */
    void exitFigureBlock(showParser.FigureBlockContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#figureContent}.
     *
     * @param ctx the parse tree
     */
    void enterFigureContent(showParser.FigureContentContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#figureContent}.
     *
     * @param ctx the parse tree
     */
    void exitFigureContent(showParser.FigureContentContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#figureProperty}.
     *
     * @param ctx the parse tree
     */
    void enterFigureProperty(showParser.FigurePropertyContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#figureProperty}.
     *
     * @param ctx the parse tree
     */
    void exitFigureProperty(showParser.FigurePropertyContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#figureElement}.
     *
     * @param ctx the parse tree
     */
    void enterFigureElement(showParser.FigureElementContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#figureElement}.
     *
     * @param ctx the parse tree
     */
    void exitFigureElement(showParser.FigureElementContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#transitionBlock}.
     *
     * @param ctx the parse tree
     */
    void enterTransitionBlock(showParser.TransitionBlockContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#transitionBlock}.
     *
     * @param ctx the parse tree
     */
    void exitTransitionBlock(showParser.TransitionBlockContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#transitionContent}.
     *
     * @param ctx the parse tree
     */
    void enterTransitionContent(showParser.TransitionContentContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#transitionContent}.
     *
     * @param ctx the parse tree
     */
    void exitTransitionContent(showParser.TransitionContentContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#finishConfiguration}.
     *
     * @param ctx the parse tree
     */
    void enterFinishConfiguration(showParser.FinishConfigurationContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#finishConfiguration}.
     *
     * @param ctx the parse tree
     */
    void exitFinishConfiguration(showParser.FinishConfigurationContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#commands}.
     *
     * @param ctx the parse tree
     */
    void enterCommands(showParser.CommandsContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#commands}.
     *
     * @param ctx the parse tree
     */
    void exitCommands(showParser.CommandsContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#command}.
     *
     * @param ctx the parse tree
     */
    void enterCommand(showParser.CommandContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#command}.
     *
     * @param ctx the parse tree
     */
    void exitCommand(showParser.CommandContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#objectMethod}.
     *
     * @param ctx the parse tree
     */
    void enterObjectMethod(showParser.ObjectMethodContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#objectMethod}.
     *
     * @param ctx the parse tree
     */
    void exitObjectMethod(showParser.ObjectMethodContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#function}.
     *
     * @param ctx the parse tree
     */
    void enterFunction(showParser.FunctionContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#function}.
     *
     * @param ctx the parse tree
     */
    void exitFunction(showParser.FunctionContext ctx);

    /**
     * Enter a parse tree produced by {@link showParser#block}.
     *
     * @param ctx the parse tree
     */
    void enterBlock(showParser.BlockContext ctx);

    /**
     * Exit a parse tree produced by {@link showParser#block}.
     *
     * @param ctx the parse tree
     */
    void exitBlock(showParser.BlockContext ctx);
}