// Generated from C:/Users/Ricar/Desktop/lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/show_proposal.g4 by ANTLR 4.13.2
package eapli.shodrone.showproposaltemplate.antlrGeneratedClasses;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link show_proposalParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface show_proposalVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#start}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStart(show_proposalParser.StartContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#proposal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProposal(show_proposalParser.ProposalContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHeader(show_proposalParser.HeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#salutation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSalutation(show_proposalParser.SalutationContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#clientNames}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClientNames(show_proposalParser.ClientNamesContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#address}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddress(show_proposalParser.AddressContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#vatNumberRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVatNumberRule(show_proposalParser.VatNumberRuleContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#reference}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReference(show_proposalParser.ReferenceContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#proposalNumber}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProposalNumber(show_proposalParser.ProposalNumberContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#date}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDate(show_proposalParser.DateContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#mainBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMainBody(show_proposalParser.MainBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#introText}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntroText(show_proposalParser.IntroTextContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#paragraph}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParagraph(show_proposalParser.ParagraphContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#linkInfo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLinkInfo(show_proposalParser.LinkInfoContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#insuranceInfo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInsuranceInfo(show_proposalParser.InsuranceInfoContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#signature}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSignature(show_proposalParser.SignatureContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#closingText}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClosingText(show_proposalParser.ClosingTextContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#managerInfo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitManagerInfo(show_proposalParser.ManagerInfoContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#managerNameLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitManagerNameLine(show_proposalParser.ManagerNameLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#pageBreak}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPageBreak(show_proposalParser.PageBreakContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#annex}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnex(show_proposalParser.AnnexContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#annexHeader}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnexHeader(show_proposalParser.AnnexHeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#annexNumber}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnexNumber(show_proposalParser.AnnexNumberContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#eventDetails}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEventDetails(show_proposalParser.EventDetailsContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#locationInfo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLocationInfo(show_proposalParser.LocationInfoContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#gpsCoordinates}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGpsCoordinates(show_proposalParser.GpsCoordinatesContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#dateInfo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDateInfo(show_proposalParser.DateInfoContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#eventDate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEventDate(show_proposalParser.EventDateContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#timeInfo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTimeInfo(show_proposalParser.TimeInfoContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#eventTime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEventTime(show_proposalParser.EventTimeContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#durationInfo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDurationInfo(show_proposalParser.DurationInfoContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#durationValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDurationValue(show_proposalParser.DurationValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#dronesList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDronesList(show_proposalParser.DronesListContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#droneEntry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneEntry(show_proposalParser.DroneEntryContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#droneModel}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneModel(show_proposalParser.DroneModelContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#droneQuantity}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneQuantity(show_proposalParser.DroneQuantityContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#figuresList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFiguresList(show_proposalParser.FiguresListContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#figureEntry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureEntry(show_proposalParser.FigureEntryContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#figurePosition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigurePosition(show_proposalParser.FigurePositionContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#figureName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureName(show_proposalParser.FigureNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link show_proposalParser#fullLineOfText}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFullLineOfText(show_proposalParser.FullLineOfTextContext ctx);
}