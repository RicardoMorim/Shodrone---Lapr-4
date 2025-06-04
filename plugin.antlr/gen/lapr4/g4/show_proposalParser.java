// Generated from C:/Users/Ricar/Desktop/lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/show_proposal.g4 by ANTLR 4.13.2
package lapr4.g4;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class show_proposalParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		NL=1, WS=2, KW_SALUTATION_PT=3, KW_SALUTATION_EN1=4, KW_SALUTATION_EN2=5, 
		KW_REFERENCE_PT=6, KW_REFERENCE_EN=7, KW_PROPOSAL_PT=8, KW_PROPOSAL_EN=9, 
		KW_CLOSING_PT=10, KW_CLOSING_EN=11, KW_CRM_MANAGER=12, KW_PAGE_BREAK=13, 
		KW_ANNEX_PT=14, KW_ANNEX_EN=15, KW_LOCATION_PT=16, KW_LOCATION_EN=17, 
		KW_DATE_PT=18, KW_DATE_EN=19, KW_TIME_PT=20, KW_TIME_EN=21, KW_DURATION_PT=22, 
		KW_DURATION_EN=23, KW_MINUTES_PT=24, KW_MINUTES_EN=25, KW_UNITS_PT=26, 
		KW_UNITS_EN=27, KW_DRONES_LIST_PT=28, KW_DRONES_LIST_EN=29, KW_FIGURES_LIST_PT=30, 
		KW_FIGURES_LIST_EN=31, PLACEHOLDER=32, VAT=33, POSTALCODE_LEX=34, SLASH=35, 
		DASH_SEPARATOR=36, LINE_FRAGMENT=37;
	public static final int
		RULE_start = 0, RULE_proposal = 1, RULE_header = 2, RULE_salutation = 3, 
		RULE_clientNames = 4, RULE_address = 5, RULE_vatNumberRule = 6, RULE_reference = 7, 
		RULE_proposalNumber = 8, RULE_date = 9, RULE_mainBody = 10, RULE_introText = 11, 
		RULE_paragraph = 12, RULE_linkInfo = 13, RULE_insuranceInfo = 14, RULE_signature = 15, 
		RULE_closingText = 16, RULE_managerInfo = 17, RULE_managerNameLine = 18, 
		RULE_pageBreak = 19, RULE_annex = 20, RULE_annexHeader = 21, RULE_annexNumber = 22, 
		RULE_eventDetails = 23, RULE_locationInfo = 24, RULE_gpsCoordinates = 25, 
		RULE_dateInfo = 26, RULE_eventDate = 27, RULE_timeInfo = 28, RULE_eventTime = 29, 
		RULE_durationInfo = 30, RULE_durationValue = 31, RULE_dronesList = 32, 
		RULE_droneEntry = 33, RULE_droneModel = 34, RULE_droneQuantity = 35, RULE_figuresList = 36, 
		RULE_figureEntry = 37, RULE_figurePosition = 38, RULE_figureName = 39, 
		RULE_fullLineOfText = 40;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "proposal", "header", "salutation", "clientNames", "address", 
			"vatNumberRule", "reference", "proposalNumber", "date", "mainBody", "introText", 
			"paragraph", "linkInfo", "insuranceInfo", "signature", "closingText", 
			"managerInfo", "managerNameLine", "pageBreak", "annex", "annexHeader", 
			"annexNumber", "eventDetails", "locationInfo", "gpsCoordinates", "dateInfo", 
			"eventDate", "timeInfo", "eventTime", "durationInfo", "durationValue", 
			"dronesList", "droneEntry", "droneModel", "droneQuantity", "figuresList", 
			"figureEntry", "figurePosition", "figureName", "fullLineOfText"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, "'Exmos. Senhores'", "'Dear Sirs,'", "'Dear,'", "'Refer\\u00EAncia '", 
			"'Reference '", "'Proposta de Show'", "'Show Proposal'", "'Melhores cumprimentos,'", 
			"'Best regards,'", "'CRM Manager'", "'[page break]'", "'Anexo \\u2013 Detalhes do Show '", 
			"'Attachment \\u2013 Show Details '", "'Local de realiza\\u00E7\\u00E3o \\u2013 '", 
			"'Location \\u2013 '", "'Data \\u2013 '", "'Date \\u2013 '", "'Hora \\u2013 '", 
			"'Time \\u2013 '", "'Dura\\u00E7\\u00E3o \\u2013 '", "'Duration \\u2013 '", 
			"' minutos'", "' minutes'", "' unidades.'", "' units.'", "'#Lista de drones utilizados'", 
			"'#List of used drones'", "'#Lista de figuras'", "'#List of figures'", 
			null, null, null, "' / '", "' \\u2013 '"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "NL", "WS", "KW_SALUTATION_PT", "KW_SALUTATION_EN1", "KW_SALUTATION_EN2", 
			"KW_REFERENCE_PT", "KW_REFERENCE_EN", "KW_PROPOSAL_PT", "KW_PROPOSAL_EN", 
			"KW_CLOSING_PT", "KW_CLOSING_EN", "KW_CRM_MANAGER", "KW_PAGE_BREAK", 
			"KW_ANNEX_PT", "KW_ANNEX_EN", "KW_LOCATION_PT", "KW_LOCATION_EN", "KW_DATE_PT", 
			"KW_DATE_EN", "KW_TIME_PT", "KW_TIME_EN", "KW_DURATION_PT", "KW_DURATION_EN", 
			"KW_MINUTES_PT", "KW_MINUTES_EN", "KW_UNITS_PT", "KW_UNITS_EN", "KW_DRONES_LIST_PT", 
			"KW_DRONES_LIST_EN", "KW_FIGURES_LIST_PT", "KW_FIGURES_LIST_EN", "PLACEHOLDER", 
			"VAT", "POSTALCODE_LEX", "SLASH", "DASH_SEPARATOR", "LINE_FRAGMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "show_proposal.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public show_proposalParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StartContext extends ParserRuleContext {
		public ProposalContext proposal() {
			return getRuleContext(ProposalContext.class,0);
		}
		public TerminalNode EOF() { return getToken(show_proposalParser.EOF, 0); }
		public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_start; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterStart(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitStart(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitStart(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StartContext start() throws RecognitionException {
		StartContext _localctx = new StartContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_start);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(82);
			proposal();
			setState(83);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProposalContext extends ParserRuleContext {
		public HeaderContext header() {
			return getRuleContext(HeaderContext.class,0);
		}
		public ReferenceContext reference() {
			return getRuleContext(ReferenceContext.class,0);
		}
		public MainBodyContext mainBody() {
			return getRuleContext(MainBodyContext.class,0);
		}
		public PageBreakContext pageBreak() {
			return getRuleContext(PageBreakContext.class,0);
		}
		public AnnexContext annex() {
			return getRuleContext(AnnexContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(show_proposalParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(show_proposalParser.NL, i);
		}
		public ProposalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_proposal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterProposal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitProposal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitProposal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProposalContext proposal() throws RecognitionException {
		ProposalContext _localctx = new ProposalContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_proposal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(85);
			header();
			setState(89);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(86);
				match(NL);
				}
				}
				setState(91);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(92);
			reference();
			setState(96);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(93);
				match(NL);
				}
				}
				setState(98);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(99);
			mainBody();
			setState(103);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(100);
				match(NL);
				}
				}
				setState(105);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(106);
			pageBreak();
			setState(110);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(107);
				match(NL);
				}
				}
				setState(112);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(113);
			annex();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HeaderContext extends ParserRuleContext {
		public SalutationContext salutation() {
			return getRuleContext(SalutationContext.class,0);
		}
		public ClientNamesContext clientNames() {
			return getRuleContext(ClientNamesContext.class,0);
		}
		public AddressContext address() {
			return getRuleContext(AddressContext.class,0);
		}
		public VatNumberRuleContext vatNumberRule() {
			return getRuleContext(VatNumberRuleContext.class,0);
		}
		public HeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_header; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HeaderContext header() throws RecognitionException {
		HeaderContext _localctx = new HeaderContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_header);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(115);
			salutation();
			setState(116);
			clientNames();
			setState(117);
			address();
			setState(118);
			vatNumberRule();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SalutationContext extends ParserRuleContext {
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public TerminalNode KW_SALUTATION_PT() { return getToken(show_proposalParser.KW_SALUTATION_PT, 0); }
		public TerminalNode KW_SALUTATION_EN1() { return getToken(show_proposalParser.KW_SALUTATION_EN1, 0); }
		public TerminalNode KW_SALUTATION_EN2() { return getToken(show_proposalParser.KW_SALUTATION_EN2, 0); }
		public SalutationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_salutation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterSalutation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitSalutation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitSalutation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SalutationContext salutation() throws RecognitionException {
		SalutationContext _localctx = new SalutationContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_salutation);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(120);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 56L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(121);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClientNamesContext extends ParserRuleContext {
		public List<TerminalNode> PLACEHOLDER() { return getTokens(show_proposalParser.PLACEHOLDER); }
		public TerminalNode PLACEHOLDER(int i) {
			return getToken(show_proposalParser.PLACEHOLDER, i);
		}
		public List<TerminalNode> NL() { return getTokens(show_proposalParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(show_proposalParser.NL, i);
		}
		public ClientNamesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_clientNames; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterClientNames(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitClientNames(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitClientNames(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClientNamesContext clientNames() throws RecognitionException {
		ClientNamesContext _localctx = new ClientNamesContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_clientNames);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(123);
			match(PLACEHOLDER);
			setState(124);
			match(NL);
			setState(127);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				{
				setState(125);
				match(PLACEHOLDER);
				setState(126);
				match(NL);
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AddressContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public AddressContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_address; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterAddress(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitAddress(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitAddress(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AddressContext address() throws RecognitionException {
		AddressContext _localctx = new AddressContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_address);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(129);
			match(PLACEHOLDER);
			setState(130);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VatNumberRuleContext extends ParserRuleContext {
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public TerminalNode VAT() { return getToken(show_proposalParser.VAT, 0); }
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public VatNumberRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vatNumberRule; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterVatNumberRule(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitVatNumberRule(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitVatNumberRule(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VatNumberRuleContext vatNumberRule() throws RecognitionException {
		VatNumberRuleContext _localctx = new VatNumberRuleContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_vatNumberRule);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(132);
			_la = _input.LA(1);
			if ( !(_la==PLACEHOLDER || _la==VAT) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(133);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReferenceContext extends ParserRuleContext {
		public ProposalNumberContext proposalNumber() {
			return getRuleContext(ProposalNumberContext.class,0);
		}
		public TerminalNode SLASH() { return getToken(show_proposalParser.SLASH, 0); }
		public DateContext date() {
			return getRuleContext(DateContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(show_proposalParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(show_proposalParser.NL, i);
		}
		public TerminalNode KW_REFERENCE_PT() { return getToken(show_proposalParser.KW_REFERENCE_PT, 0); }
		public TerminalNode KW_REFERENCE_EN() { return getToken(show_proposalParser.KW_REFERENCE_EN, 0); }
		public TerminalNode KW_PROPOSAL_PT() { return getToken(show_proposalParser.KW_PROPOSAL_PT, 0); }
		public TerminalNode KW_PROPOSAL_EN() { return getToken(show_proposalParser.KW_PROPOSAL_EN, 0); }
		public ReferenceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_reference; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterReference(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitReference(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitReference(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReferenceContext reference() throws RecognitionException {
		ReferenceContext _localctx = new ReferenceContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_reference);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(135);
			_la = _input.LA(1);
			if ( !(_la==KW_REFERENCE_PT || _la==KW_REFERENCE_EN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(136);
			proposalNumber();
			setState(137);
			match(SLASH);
			setState(138);
			date();
			setState(139);
			match(NL);
			setState(140);
			_la = _input.LA(1);
			if ( !(_la==KW_PROPOSAL_PT || _la==KW_PROPOSAL_EN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(141);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProposalNumberContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public ProposalNumberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_proposalNumber; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterProposalNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitProposalNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitProposalNumber(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProposalNumberContext proposalNumber() throws RecognitionException {
		ProposalNumberContext _localctx = new ProposalNumberContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_proposalNumber);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(143);
			match(PLACEHOLDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DateContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public DateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_date; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterDate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitDate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitDate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DateContext date() throws RecognitionException {
		DateContext _localctx = new DateContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_date);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(145);
			match(PLACEHOLDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MainBodyContext extends ParserRuleContext {
		public IntroTextContext introText() {
			return getRuleContext(IntroTextContext.class,0);
		}
		public InsuranceInfoContext insuranceInfo() {
			return getRuleContext(InsuranceInfoContext.class,0);
		}
		public SignatureContext signature() {
			return getRuleContext(SignatureContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(show_proposalParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(show_proposalParser.NL, i);
		}
		public MainBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_mainBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterMainBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitMainBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitMainBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MainBodyContext mainBody() throws RecognitionException {
		MainBodyContext _localctx = new MainBodyContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_mainBody);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(147);
			introText();
			setState(151);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(148);
				match(NL);
				}
				}
				setState(153);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(154);
			insuranceInfo();
			setState(158);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(155);
					match(NL);
					}
					} 
				}
				setState(160);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			}
			setState(161);
			signature();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IntroTextContext extends ParserRuleContext {
		public LinkInfoContext linkInfo() {
			return getRuleContext(LinkInfoContext.class,0);
		}
		public List<ParagraphContext> paragraph() {
			return getRuleContexts(ParagraphContext.class);
		}
		public ParagraphContext paragraph(int i) {
			return getRuleContext(ParagraphContext.class,i);
		}
		public IntroTextContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_introText; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterIntroText(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitIntroText(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitIntroText(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IntroTextContext introText() throws RecognitionException {
		IntroTextContext _localctx = new IntroTextContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_introText);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(164); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(163);
					paragraph();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(166); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			setState(168);
			linkInfo();
			setState(172);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(169);
					paragraph();
					}
					} 
				}
				setState(174);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParagraphContext extends ParserRuleContext {
		public List<FullLineOfTextContext> fullLineOfText() {
			return getRuleContexts(FullLineOfTextContext.class);
		}
		public FullLineOfTextContext fullLineOfText(int i) {
			return getRuleContext(FullLineOfTextContext.class,i);
		}
		public ParagraphContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_paragraph; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterParagraph(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitParagraph(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitParagraph(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParagraphContext paragraph() throws RecognitionException {
		ParagraphContext _localctx = new ParagraphContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_paragraph);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(176); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(175);
					fullLineOfText();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(178); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LinkInfoContext extends ParserRuleContext {
		public FullLineOfTextContext fullLineOfText() {
			return getRuleContext(FullLineOfTextContext.class,0);
		}
		public LinkInfoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_linkInfo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterLinkInfo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitLinkInfo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitLinkInfo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LinkInfoContext linkInfo() throws RecognitionException {
		LinkInfoContext _localctx = new LinkInfoContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_linkInfo);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(180);
			fullLineOfText();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InsuranceInfoContext extends ParserRuleContext {
		public FullLineOfTextContext fullLineOfText() {
			return getRuleContext(FullLineOfTextContext.class,0);
		}
		public InsuranceInfoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_insuranceInfo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterInsuranceInfo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitInsuranceInfo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitInsuranceInfo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InsuranceInfoContext insuranceInfo() throws RecognitionException {
		InsuranceInfoContext _localctx = new InsuranceInfoContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_insuranceInfo);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(182);
			fullLineOfText();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SignatureContext extends ParserRuleContext {
		public ClosingTextContext closingText() {
			return getRuleContext(ClosingTextContext.class,0);
		}
		public ManagerInfoContext managerInfo() {
			return getRuleContext(ManagerInfoContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(show_proposalParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(show_proposalParser.NL, i);
		}
		public SignatureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_signature; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterSignature(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitSignature(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitSignature(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SignatureContext signature() throws RecognitionException {
		SignatureContext _localctx = new SignatureContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_signature);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(184);
			closingText();
			setState(188);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(185);
				match(NL);
				}
				}
				setState(190);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(191);
			managerInfo();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClosingTextContext extends ParserRuleContext {
		public List<TerminalNode> NL() { return getTokens(show_proposalParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(show_proposalParser.NL, i);
		}
		public TerminalNode KW_CLOSING_PT() { return getToken(show_proposalParser.KW_CLOSING_PT, 0); }
		public TerminalNode KW_CLOSING_EN() { return getToken(show_proposalParser.KW_CLOSING_EN, 0); }
		public List<FullLineOfTextContext> fullLineOfText() {
			return getRuleContexts(FullLineOfTextContext.class);
		}
		public FullLineOfTextContext fullLineOfText(int i) {
			return getRuleContext(FullLineOfTextContext.class,i);
		}
		public ClosingTextContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_closingText; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterClosingText(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitClosingText(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitClosingText(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClosingTextContext closingText() throws RecognitionException {
		ClosingTextContext _localctx = new ClosingTextContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_closingText);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(197);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 141733920770L) != 0)) {
				{
				setState(195);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case PLACEHOLDER:
				case LINE_FRAGMENT:
					{
					setState(193);
					fullLineOfText();
					}
					break;
				case NL:
					{
					setState(194);
					match(NL);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(199);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(200);
			_la = _input.LA(1);
			if ( !(_la==KW_CLOSING_PT || _la==KW_CLOSING_EN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(201);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ManagerInfoContext extends ParserRuleContext {
		public ManagerNameLineContext managerNameLine() {
			return getRuleContext(ManagerNameLineContext.class,0);
		}
		public TerminalNode KW_CRM_MANAGER() { return getToken(show_proposalParser.KW_CRM_MANAGER, 0); }
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public ManagerInfoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_managerInfo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterManagerInfo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitManagerInfo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitManagerInfo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ManagerInfoContext managerInfo() throws RecognitionException {
		ManagerInfoContext _localctx = new ManagerInfoContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_managerInfo);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(203);
			managerNameLine();
			setState(204);
			match(KW_CRM_MANAGER);
			setState(205);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ManagerNameLineContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public ManagerNameLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_managerNameLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterManagerNameLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitManagerNameLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitManagerNameLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ManagerNameLineContext managerNameLine() throws RecognitionException {
		ManagerNameLineContext _localctx = new ManagerNameLineContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_managerNameLine);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(207);
			match(PLACEHOLDER);
			setState(208);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PageBreakContext extends ParserRuleContext {
		public TerminalNode KW_PAGE_BREAK() { return getToken(show_proposalParser.KW_PAGE_BREAK, 0); }
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public PageBreakContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pageBreak; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterPageBreak(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitPageBreak(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitPageBreak(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PageBreakContext pageBreak() throws RecognitionException {
		PageBreakContext _localctx = new PageBreakContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_pageBreak);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(210);
			match(KW_PAGE_BREAK);
			setState(211);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AnnexContext extends ParserRuleContext {
		public AnnexHeaderContext annexHeader() {
			return getRuleContext(AnnexHeaderContext.class,0);
		}
		public EventDetailsContext eventDetails() {
			return getRuleContext(EventDetailsContext.class,0);
		}
		public DronesListContext dronesList() {
			return getRuleContext(DronesListContext.class,0);
		}
		public FiguresListContext figuresList() {
			return getRuleContext(FiguresListContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(show_proposalParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(show_proposalParser.NL, i);
		}
		public AnnexContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_annex; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterAnnex(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitAnnex(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitAnnex(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AnnexContext annex() throws RecognitionException {
		AnnexContext _localctx = new AnnexContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_annex);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(213);
			annexHeader();
			setState(217);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(214);
				match(NL);
				}
				}
				setState(219);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(220);
			eventDetails();
			setState(224);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(221);
				match(NL);
				}
				}
				setState(226);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(227);
			dronesList();
			setState(231);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(228);
				match(NL);
				}
				}
				setState(233);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(234);
			figuresList();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AnnexHeaderContext extends ParserRuleContext {
		public AnnexNumberContext annexNumber() {
			return getRuleContext(AnnexNumberContext.class,0);
		}
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public TerminalNode KW_ANNEX_PT() { return getToken(show_proposalParser.KW_ANNEX_PT, 0); }
		public TerminalNode KW_ANNEX_EN() { return getToken(show_proposalParser.KW_ANNEX_EN, 0); }
		public AnnexHeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_annexHeader; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterAnnexHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitAnnexHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitAnnexHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AnnexHeaderContext annexHeader() throws RecognitionException {
		AnnexHeaderContext _localctx = new AnnexHeaderContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_annexHeader);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(236);
			_la = _input.LA(1);
			if ( !(_la==KW_ANNEX_PT || _la==KW_ANNEX_EN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(237);
			annexNumber();
			setState(238);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AnnexNumberContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public AnnexNumberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_annexNumber; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterAnnexNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitAnnexNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitAnnexNumber(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AnnexNumberContext annexNumber() throws RecognitionException {
		AnnexNumberContext _localctx = new AnnexNumberContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_annexNumber);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(240);
			match(PLACEHOLDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EventDetailsContext extends ParserRuleContext {
		public LocationInfoContext locationInfo() {
			return getRuleContext(LocationInfoContext.class,0);
		}
		public DateInfoContext dateInfo() {
			return getRuleContext(DateInfoContext.class,0);
		}
		public TimeInfoContext timeInfo() {
			return getRuleContext(TimeInfoContext.class,0);
		}
		public DurationInfoContext durationInfo() {
			return getRuleContext(DurationInfoContext.class,0);
		}
		public EventDetailsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_eventDetails; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterEventDetails(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitEventDetails(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitEventDetails(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EventDetailsContext eventDetails() throws RecognitionException {
		EventDetailsContext _localctx = new EventDetailsContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_eventDetails);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(242);
			locationInfo();
			setState(243);
			dateInfo();
			setState(244);
			timeInfo();
			setState(245);
			durationInfo();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LocationInfoContext extends ParserRuleContext {
		public GpsCoordinatesContext gpsCoordinates() {
			return getRuleContext(GpsCoordinatesContext.class,0);
		}
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public TerminalNode KW_LOCATION_PT() { return getToken(show_proposalParser.KW_LOCATION_PT, 0); }
		public TerminalNode KW_LOCATION_EN() { return getToken(show_proposalParser.KW_LOCATION_EN, 0); }
		public LocationInfoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_locationInfo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterLocationInfo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitLocationInfo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitLocationInfo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LocationInfoContext locationInfo() throws RecognitionException {
		LocationInfoContext _localctx = new LocationInfoContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_locationInfo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(247);
			_la = _input.LA(1);
			if ( !(_la==KW_LOCATION_PT || _la==KW_LOCATION_EN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(248);
			gpsCoordinates();
			setState(249);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GpsCoordinatesContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public GpsCoordinatesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_gpsCoordinates; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterGpsCoordinates(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitGpsCoordinates(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitGpsCoordinates(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GpsCoordinatesContext gpsCoordinates() throws RecognitionException {
		GpsCoordinatesContext _localctx = new GpsCoordinatesContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_gpsCoordinates);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(251);
			match(PLACEHOLDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DateInfoContext extends ParserRuleContext {
		public EventDateContext eventDate() {
			return getRuleContext(EventDateContext.class,0);
		}
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public TerminalNode KW_DATE_PT() { return getToken(show_proposalParser.KW_DATE_PT, 0); }
		public TerminalNode KW_DATE_EN() { return getToken(show_proposalParser.KW_DATE_EN, 0); }
		public DateInfoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dateInfo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterDateInfo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitDateInfo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitDateInfo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DateInfoContext dateInfo() throws RecognitionException {
		DateInfoContext _localctx = new DateInfoContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_dateInfo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(253);
			_la = _input.LA(1);
			if ( !(_la==KW_DATE_PT || _la==KW_DATE_EN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(254);
			eventDate();
			setState(255);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EventDateContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public EventDateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_eventDate; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterEventDate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitEventDate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitEventDate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EventDateContext eventDate() throws RecognitionException {
		EventDateContext _localctx = new EventDateContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_eventDate);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(257);
			match(PLACEHOLDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TimeInfoContext extends ParserRuleContext {
		public EventTimeContext eventTime() {
			return getRuleContext(EventTimeContext.class,0);
		}
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public TerminalNode KW_TIME_PT() { return getToken(show_proposalParser.KW_TIME_PT, 0); }
		public TerminalNode KW_TIME_EN() { return getToken(show_proposalParser.KW_TIME_EN, 0); }
		public TimeInfoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_timeInfo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterTimeInfo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitTimeInfo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitTimeInfo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TimeInfoContext timeInfo() throws RecognitionException {
		TimeInfoContext _localctx = new TimeInfoContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_timeInfo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(259);
			_la = _input.LA(1);
			if ( !(_la==KW_TIME_PT || _la==KW_TIME_EN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(260);
			eventTime();
			setState(261);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EventTimeContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public EventTimeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_eventTime; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterEventTime(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitEventTime(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitEventTime(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EventTimeContext eventTime() throws RecognitionException {
		EventTimeContext _localctx = new EventTimeContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_eventTime);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(263);
			match(PLACEHOLDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DurationInfoContext extends ParserRuleContext {
		public DurationValueContext durationValue() {
			return getRuleContext(DurationValueContext.class,0);
		}
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public TerminalNode KW_DURATION_PT() { return getToken(show_proposalParser.KW_DURATION_PT, 0); }
		public TerminalNode KW_DURATION_EN() { return getToken(show_proposalParser.KW_DURATION_EN, 0); }
		public TerminalNode KW_MINUTES_PT() { return getToken(show_proposalParser.KW_MINUTES_PT, 0); }
		public TerminalNode KW_MINUTES_EN() { return getToken(show_proposalParser.KW_MINUTES_EN, 0); }
		public DurationInfoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_durationInfo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterDurationInfo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitDurationInfo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitDurationInfo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DurationInfoContext durationInfo() throws RecognitionException {
		DurationInfoContext _localctx = new DurationInfoContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_durationInfo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(265);
			_la = _input.LA(1);
			if ( !(_la==KW_DURATION_PT || _la==KW_DURATION_EN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(266);
			durationValue();
			setState(267);
			_la = _input.LA(1);
			if ( !(_la==KW_MINUTES_PT || _la==KW_MINUTES_EN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(268);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DurationValueContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public DurationValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_durationValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterDurationValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitDurationValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitDurationValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DurationValueContext durationValue() throws RecognitionException {
		DurationValueContext _localctx = new DurationValueContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_durationValue);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(270);
			match(PLACEHOLDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DronesListContext extends ParserRuleContext {
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public TerminalNode KW_DRONES_LIST_PT() { return getToken(show_proposalParser.KW_DRONES_LIST_PT, 0); }
		public TerminalNode KW_DRONES_LIST_EN() { return getToken(show_proposalParser.KW_DRONES_LIST_EN, 0); }
		public List<DroneEntryContext> droneEntry() {
			return getRuleContexts(DroneEntryContext.class);
		}
		public DroneEntryContext droneEntry(int i) {
			return getRuleContext(DroneEntryContext.class,i);
		}
		public DronesListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dronesList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterDronesList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitDronesList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitDronesList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DronesListContext dronesList() throws RecognitionException {
		DronesListContext _localctx = new DronesListContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_dronesList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(272);
			_la = _input.LA(1);
			if ( !(_la==KW_DRONES_LIST_PT || _la==KW_DRONES_LIST_EN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(273);
			match(NL);
			setState(275); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(274);
				droneEntry();
				}
				}
				setState(277); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==PLACEHOLDER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DroneEntryContext extends ParserRuleContext {
		public DroneModelContext droneModel() {
			return getRuleContext(DroneModelContext.class,0);
		}
		public TerminalNode DASH_SEPARATOR() { return getToken(show_proposalParser.DASH_SEPARATOR, 0); }
		public DroneQuantityContext droneQuantity() {
			return getRuleContext(DroneQuantityContext.class,0);
		}
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public TerminalNode KW_UNITS_PT() { return getToken(show_proposalParser.KW_UNITS_PT, 0); }
		public TerminalNode KW_UNITS_EN() { return getToken(show_proposalParser.KW_UNITS_EN, 0); }
		public DroneEntryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_droneEntry; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterDroneEntry(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitDroneEntry(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitDroneEntry(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneEntryContext droneEntry() throws RecognitionException {
		DroneEntryContext _localctx = new DroneEntryContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_droneEntry);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(279);
			droneModel();
			setState(280);
			match(DASH_SEPARATOR);
			setState(281);
			droneQuantity();
			setState(282);
			_la = _input.LA(1);
			if ( !(_la==KW_UNITS_PT || _la==KW_UNITS_EN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(283);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DroneModelContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public DroneModelContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_droneModel; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterDroneModel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitDroneModel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitDroneModel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneModelContext droneModel() throws RecognitionException {
		DroneModelContext _localctx = new DroneModelContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_droneModel);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(285);
			match(PLACEHOLDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DroneQuantityContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public DroneQuantityContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_droneQuantity; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterDroneQuantity(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitDroneQuantity(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitDroneQuantity(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneQuantityContext droneQuantity() throws RecognitionException {
		DroneQuantityContext _localctx = new DroneQuantityContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_droneQuantity);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(287);
			match(PLACEHOLDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FiguresListContext extends ParserRuleContext {
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public TerminalNode KW_FIGURES_LIST_PT() { return getToken(show_proposalParser.KW_FIGURES_LIST_PT, 0); }
		public TerminalNode KW_FIGURES_LIST_EN() { return getToken(show_proposalParser.KW_FIGURES_LIST_EN, 0); }
		public List<FigureEntryContext> figureEntry() {
			return getRuleContexts(FigureEntryContext.class);
		}
		public FigureEntryContext figureEntry(int i) {
			return getRuleContext(FigureEntryContext.class,i);
		}
		public FiguresListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figuresList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterFiguresList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitFiguresList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitFiguresList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FiguresListContext figuresList() throws RecognitionException {
		FiguresListContext _localctx = new FiguresListContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_figuresList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(289);
			_la = _input.LA(1);
			if ( !(_la==KW_FIGURES_LIST_PT || _la==KW_FIGURES_LIST_EN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(290);
			match(NL);
			setState(292); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(291);
				figureEntry();
				}
				}
				setState(294); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==PLACEHOLDER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FigureEntryContext extends ParserRuleContext {
		public FigurePositionContext figurePosition() {
			return getRuleContext(FigurePositionContext.class,0);
		}
		public TerminalNode DASH_SEPARATOR() { return getToken(show_proposalParser.DASH_SEPARATOR, 0); }
		public FigureNameContext figureName() {
			return getRuleContext(FigureNameContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(show_proposalParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(show_proposalParser.NL, i);
		}
		public FigureEntryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureEntry; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterFigureEntry(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitFigureEntry(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitFigureEntry(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureEntryContext figureEntry() throws RecognitionException {
		FigureEntryContext _localctx = new FigureEntryContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_figureEntry);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(296);
			figurePosition();
			setState(297);
			match(DASH_SEPARATOR);
			setState(298);
			figureName();
			setState(302);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(299);
				match(NL);
				}
				}
				setState(304);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FigurePositionContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public FigurePositionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figurePosition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterFigurePosition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitFigurePosition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitFigurePosition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigurePositionContext figurePosition() throws RecognitionException {
		FigurePositionContext _localctx = new FigurePositionContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_figurePosition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(305);
			match(PLACEHOLDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FigureNameContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(show_proposalParser.PLACEHOLDER, 0); }
		public FigureNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterFigureName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitFigureName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitFigureName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureNameContext figureName() throws RecognitionException {
		FigureNameContext _localctx = new FigureNameContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_figureName);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(307);
			match(PLACEHOLDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FullLineOfTextContext extends ParserRuleContext {
		public TerminalNode NL() { return getToken(show_proposalParser.NL, 0); }
		public List<TerminalNode> LINE_FRAGMENT() { return getTokens(show_proposalParser.LINE_FRAGMENT); }
		public TerminalNode LINE_FRAGMENT(int i) {
			return getToken(show_proposalParser.LINE_FRAGMENT, i);
		}
		public List<TerminalNode> PLACEHOLDER() { return getTokens(show_proposalParser.PLACEHOLDER); }
		public TerminalNode PLACEHOLDER(int i) {
			return getToken(show_proposalParser.PLACEHOLDER, i);
		}
		public FullLineOfTextContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fullLineOfText; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterFullLineOfText(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitFullLineOfText(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitFullLineOfText(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FullLineOfTextContext fullLineOfText() throws RecognitionException {
		FullLineOfTextContext _localctx = new FullLineOfTextContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_fullLineOfText);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(310); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(309);
				_la = _input.LA(1);
				if ( !(_la==PLACEHOLDER || _la==LINE_FRAGMENT) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(312); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==PLACEHOLDER || _la==LINE_FRAGMENT );
			setState(314);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001%\u013d\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0005"+
		"\u0001X\b\u0001\n\u0001\f\u0001[\t\u0001\u0001\u0001\u0001\u0001\u0005"+
		"\u0001_\b\u0001\n\u0001\f\u0001b\t\u0001\u0001\u0001\u0001\u0001\u0005"+
		"\u0001f\b\u0001\n\u0001\f\u0001i\t\u0001\u0001\u0001\u0001\u0001\u0005"+
		"\u0001m\b\u0001\n\u0001\f\u0001p\t\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003"+
		"\u0004\u0080\b\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\t\u0001"+
		"\t\u0001\n\u0001\n\u0005\n\u0096\b\n\n\n\f\n\u0099\t\n\u0001\n\u0001\n"+
		"\u0005\n\u009d\b\n\n\n\f\n\u00a0\t\n\u0001\n\u0001\n\u0001\u000b\u0004"+
		"\u000b\u00a5\b\u000b\u000b\u000b\f\u000b\u00a6\u0001\u000b\u0001\u000b"+
		"\u0005\u000b\u00ab\b\u000b\n\u000b\f\u000b\u00ae\t\u000b\u0001\f\u0004"+
		"\f\u00b1\b\f\u000b\f\f\f\u00b2\u0001\r\u0001\r\u0001\u000e\u0001\u000e"+
		"\u0001\u000f\u0001\u000f\u0005\u000f\u00bb\b\u000f\n\u000f\f\u000f\u00be"+
		"\t\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0005\u0010\u00c4"+
		"\b\u0010\n\u0010\f\u0010\u00c7\t\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014"+
		"\u0005\u0014\u00d8\b\u0014\n\u0014\f\u0014\u00db\t\u0014\u0001\u0014\u0001"+
		"\u0014\u0005\u0014\u00df\b\u0014\n\u0014\f\u0014\u00e2\t\u0014\u0001\u0014"+
		"\u0001\u0014\u0005\u0014\u00e6\b\u0014\n\u0014\f\u0014\u00e9\t\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0016\u0001\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0019\u0001"+
		"\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001b\u0001"+
		"\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001d\u0001"+
		"\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001"+
		"\u001f\u0001\u001f\u0001 \u0001 \u0001 \u0004 \u0114\b \u000b \f \u0115"+
		"\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001\"\u0001\"\u0001#\u0001"+
		"#\u0001$\u0001$\u0001$\u0004$\u0125\b$\u000b$\f$\u0126\u0001%\u0001%\u0001"+
		"%\u0001%\u0005%\u012d\b%\n%\f%\u0130\t%\u0001&\u0001&\u0001\'\u0001\'"+
		"\u0001(\u0004(\u0137\b(\u000b(\f(\u0138\u0001(\u0001(\u0001(\u0000\u0000"+
		")\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a"+
		"\u001c\u001e \"$&(*,.02468:<>@BDFHJLNP\u0000\u000f\u0001\u0000\u0003\u0005"+
		"\u0001\u0000 !\u0001\u0000\u0006\u0007\u0001\u0000\b\t\u0001\u0000\n\u000b"+
		"\u0001\u0000\u000e\u000f\u0001\u0000\u0010\u0011\u0001\u0000\u0012\u0013"+
		"\u0001\u0000\u0014\u0015\u0001\u0000\u0016\u0017\u0001\u0000\u0018\u0019"+
		"\u0001\u0000\u001c\u001d\u0001\u0000\u001a\u001b\u0001\u0000\u001e\u001f"+
		"\u0002\u0000  %%\u0127\u0000R\u0001\u0000\u0000\u0000\u0002U\u0001\u0000"+
		"\u0000\u0000\u0004s\u0001\u0000\u0000\u0000\u0006x\u0001\u0000\u0000\u0000"+
		"\b{\u0001\u0000\u0000\u0000\n\u0081\u0001\u0000\u0000\u0000\f\u0084\u0001"+
		"\u0000\u0000\u0000\u000e\u0087\u0001\u0000\u0000\u0000\u0010\u008f\u0001"+
		"\u0000\u0000\u0000\u0012\u0091\u0001\u0000\u0000\u0000\u0014\u0093\u0001"+
		"\u0000\u0000\u0000\u0016\u00a4\u0001\u0000\u0000\u0000\u0018\u00b0\u0001"+
		"\u0000\u0000\u0000\u001a\u00b4\u0001\u0000\u0000\u0000\u001c\u00b6\u0001"+
		"\u0000\u0000\u0000\u001e\u00b8\u0001\u0000\u0000\u0000 \u00c5\u0001\u0000"+
		"\u0000\u0000\"\u00cb\u0001\u0000\u0000\u0000$\u00cf\u0001\u0000\u0000"+
		"\u0000&\u00d2\u0001\u0000\u0000\u0000(\u00d5\u0001\u0000\u0000\u0000*"+
		"\u00ec\u0001\u0000\u0000\u0000,\u00f0\u0001\u0000\u0000\u0000.\u00f2\u0001"+
		"\u0000\u0000\u00000\u00f7\u0001\u0000\u0000\u00002\u00fb\u0001\u0000\u0000"+
		"\u00004\u00fd\u0001\u0000\u0000\u00006\u0101\u0001\u0000\u0000\u00008"+
		"\u0103\u0001\u0000\u0000\u0000:\u0107\u0001\u0000\u0000\u0000<\u0109\u0001"+
		"\u0000\u0000\u0000>\u010e\u0001\u0000\u0000\u0000@\u0110\u0001\u0000\u0000"+
		"\u0000B\u0117\u0001\u0000\u0000\u0000D\u011d\u0001\u0000\u0000\u0000F"+
		"\u011f\u0001\u0000\u0000\u0000H\u0121\u0001\u0000\u0000\u0000J\u0128\u0001"+
		"\u0000\u0000\u0000L\u0131\u0001\u0000\u0000\u0000N\u0133\u0001\u0000\u0000"+
		"\u0000P\u0136\u0001\u0000\u0000\u0000RS\u0003\u0002\u0001\u0000ST\u0005"+
		"\u0000\u0000\u0001T\u0001\u0001\u0000\u0000\u0000UY\u0003\u0004\u0002"+
		"\u0000VX\u0005\u0001\u0000\u0000WV\u0001\u0000\u0000\u0000X[\u0001\u0000"+
		"\u0000\u0000YW\u0001\u0000\u0000\u0000YZ\u0001\u0000\u0000\u0000Z\\\u0001"+
		"\u0000\u0000\u0000[Y\u0001\u0000\u0000\u0000\\`\u0003\u000e\u0007\u0000"+
		"]_\u0005\u0001\u0000\u0000^]\u0001\u0000\u0000\u0000_b\u0001\u0000\u0000"+
		"\u0000`^\u0001\u0000\u0000\u0000`a\u0001\u0000\u0000\u0000ac\u0001\u0000"+
		"\u0000\u0000b`\u0001\u0000\u0000\u0000cg\u0003\u0014\n\u0000df\u0005\u0001"+
		"\u0000\u0000ed\u0001\u0000\u0000\u0000fi\u0001\u0000\u0000\u0000ge\u0001"+
		"\u0000\u0000\u0000gh\u0001\u0000\u0000\u0000hj\u0001\u0000\u0000\u0000"+
		"ig\u0001\u0000\u0000\u0000jn\u0003&\u0013\u0000km\u0005\u0001\u0000\u0000"+
		"lk\u0001\u0000\u0000\u0000mp\u0001\u0000\u0000\u0000nl\u0001\u0000\u0000"+
		"\u0000no\u0001\u0000\u0000\u0000oq\u0001\u0000\u0000\u0000pn\u0001\u0000"+
		"\u0000\u0000qr\u0003(\u0014\u0000r\u0003\u0001\u0000\u0000\u0000st\u0003"+
		"\u0006\u0003\u0000tu\u0003\b\u0004\u0000uv\u0003\n\u0005\u0000vw\u0003"+
		"\f\u0006\u0000w\u0005\u0001\u0000\u0000\u0000xy\u0007\u0000\u0000\u0000"+
		"yz\u0005\u0001\u0000\u0000z\u0007\u0001\u0000\u0000\u0000{|\u0005 \u0000"+
		"\u0000|\u007f\u0005\u0001\u0000\u0000}~\u0005 \u0000\u0000~\u0080\u0005"+
		"\u0001\u0000\u0000\u007f}\u0001\u0000\u0000\u0000\u007f\u0080\u0001\u0000"+
		"\u0000\u0000\u0080\t\u0001\u0000\u0000\u0000\u0081\u0082\u0005 \u0000"+
		"\u0000\u0082\u0083\u0005\u0001\u0000\u0000\u0083\u000b\u0001\u0000\u0000"+
		"\u0000\u0084\u0085\u0007\u0001\u0000\u0000\u0085\u0086\u0005\u0001\u0000"+
		"\u0000\u0086\r\u0001\u0000\u0000\u0000\u0087\u0088\u0007\u0002\u0000\u0000"+
		"\u0088\u0089\u0003\u0010\b\u0000\u0089\u008a\u0005#\u0000\u0000\u008a"+
		"\u008b\u0003\u0012\t\u0000\u008b\u008c\u0005\u0001\u0000\u0000\u008c\u008d"+
		"\u0007\u0003\u0000\u0000\u008d\u008e\u0005\u0001\u0000\u0000\u008e\u000f"+
		"\u0001\u0000\u0000\u0000\u008f\u0090\u0005 \u0000\u0000\u0090\u0011\u0001"+
		"\u0000\u0000\u0000\u0091\u0092\u0005 \u0000\u0000\u0092\u0013\u0001\u0000"+
		"\u0000\u0000\u0093\u0097\u0003\u0016\u000b\u0000\u0094\u0096\u0005\u0001"+
		"\u0000\u0000\u0095\u0094\u0001\u0000\u0000\u0000\u0096\u0099\u0001\u0000"+
		"\u0000\u0000\u0097\u0095\u0001\u0000\u0000\u0000\u0097\u0098\u0001\u0000"+
		"\u0000\u0000\u0098\u009a\u0001\u0000\u0000\u0000\u0099\u0097\u0001\u0000"+
		"\u0000\u0000\u009a\u009e\u0003\u001c\u000e\u0000\u009b\u009d\u0005\u0001"+
		"\u0000\u0000\u009c\u009b\u0001\u0000\u0000\u0000\u009d\u00a0\u0001\u0000"+
		"\u0000\u0000\u009e\u009c\u0001\u0000\u0000\u0000\u009e\u009f\u0001\u0000"+
		"\u0000\u0000\u009f\u00a1\u0001\u0000\u0000\u0000\u00a0\u009e\u0001\u0000"+
		"\u0000\u0000\u00a1\u00a2\u0003\u001e\u000f\u0000\u00a2\u0015\u0001\u0000"+
		"\u0000\u0000\u00a3\u00a5\u0003\u0018\f\u0000\u00a4\u00a3\u0001\u0000\u0000"+
		"\u0000\u00a5\u00a6\u0001\u0000\u0000\u0000\u00a6\u00a4\u0001\u0000\u0000"+
		"\u0000\u00a6\u00a7\u0001\u0000\u0000\u0000\u00a7\u00a8\u0001\u0000\u0000"+
		"\u0000\u00a8\u00ac\u0003\u001a\r\u0000\u00a9\u00ab\u0003\u0018\f\u0000"+
		"\u00aa\u00a9\u0001\u0000\u0000\u0000\u00ab\u00ae\u0001\u0000\u0000\u0000"+
		"\u00ac\u00aa\u0001\u0000\u0000\u0000\u00ac\u00ad\u0001\u0000\u0000\u0000"+
		"\u00ad\u0017\u0001\u0000\u0000\u0000\u00ae\u00ac\u0001\u0000\u0000\u0000"+
		"\u00af\u00b1\u0003P(\u0000\u00b0\u00af\u0001\u0000\u0000\u0000\u00b1\u00b2"+
		"\u0001\u0000\u0000\u0000\u00b2\u00b0\u0001\u0000\u0000\u0000\u00b2\u00b3"+
		"\u0001\u0000\u0000\u0000\u00b3\u0019\u0001\u0000\u0000\u0000\u00b4\u00b5"+
		"\u0003P(\u0000\u00b5\u001b\u0001\u0000\u0000\u0000\u00b6\u00b7\u0003P"+
		"(\u0000\u00b7\u001d\u0001\u0000\u0000\u0000\u00b8\u00bc\u0003 \u0010\u0000"+
		"\u00b9\u00bb\u0005\u0001\u0000\u0000\u00ba\u00b9\u0001\u0000\u0000\u0000"+
		"\u00bb\u00be\u0001\u0000\u0000\u0000\u00bc\u00ba\u0001\u0000\u0000\u0000"+
		"\u00bc\u00bd\u0001\u0000\u0000\u0000\u00bd\u00bf\u0001\u0000\u0000\u0000"+
		"\u00be\u00bc\u0001\u0000\u0000\u0000\u00bf\u00c0\u0003\"\u0011\u0000\u00c0"+
		"\u001f\u0001\u0000\u0000\u0000\u00c1\u00c4\u0003P(\u0000\u00c2\u00c4\u0005"+
		"\u0001\u0000\u0000\u00c3\u00c1\u0001\u0000\u0000\u0000\u00c3\u00c2\u0001"+
		"\u0000\u0000\u0000\u00c4\u00c7\u0001\u0000\u0000\u0000\u00c5\u00c3\u0001"+
		"\u0000\u0000\u0000\u00c5\u00c6\u0001\u0000\u0000\u0000\u00c6\u00c8\u0001"+
		"\u0000\u0000\u0000\u00c7\u00c5\u0001\u0000\u0000\u0000\u00c8\u00c9\u0007"+
		"\u0004\u0000\u0000\u00c9\u00ca\u0005\u0001\u0000\u0000\u00ca!\u0001\u0000"+
		"\u0000\u0000\u00cb\u00cc\u0003$\u0012\u0000\u00cc\u00cd\u0005\f\u0000"+
		"\u0000\u00cd\u00ce\u0005\u0001\u0000\u0000\u00ce#\u0001\u0000\u0000\u0000"+
		"\u00cf\u00d0\u0005 \u0000\u0000\u00d0\u00d1\u0005\u0001\u0000\u0000\u00d1"+
		"%\u0001\u0000\u0000\u0000\u00d2\u00d3\u0005\r\u0000\u0000\u00d3\u00d4"+
		"\u0005\u0001\u0000\u0000\u00d4\'\u0001\u0000\u0000\u0000\u00d5\u00d9\u0003"+
		"*\u0015\u0000\u00d6\u00d8\u0005\u0001\u0000\u0000\u00d7\u00d6\u0001\u0000"+
		"\u0000\u0000\u00d8\u00db\u0001\u0000\u0000\u0000\u00d9\u00d7\u0001\u0000"+
		"\u0000\u0000\u00d9\u00da\u0001\u0000\u0000\u0000\u00da\u00dc\u0001\u0000"+
		"\u0000\u0000\u00db\u00d9\u0001\u0000\u0000\u0000\u00dc\u00e0\u0003.\u0017"+
		"\u0000\u00dd\u00df\u0005\u0001\u0000\u0000\u00de\u00dd\u0001\u0000\u0000"+
		"\u0000\u00df\u00e2\u0001\u0000\u0000\u0000\u00e0\u00de\u0001\u0000\u0000"+
		"\u0000\u00e0\u00e1\u0001\u0000\u0000\u0000\u00e1\u00e3\u0001\u0000\u0000"+
		"\u0000\u00e2\u00e0\u0001\u0000\u0000\u0000\u00e3\u00e7\u0003@ \u0000\u00e4"+
		"\u00e6\u0005\u0001\u0000\u0000\u00e5\u00e4\u0001\u0000\u0000\u0000\u00e6"+
		"\u00e9\u0001\u0000\u0000\u0000\u00e7\u00e5\u0001\u0000\u0000\u0000\u00e7"+
		"\u00e8\u0001\u0000\u0000\u0000\u00e8\u00ea\u0001\u0000\u0000\u0000\u00e9"+
		"\u00e7\u0001\u0000\u0000\u0000\u00ea\u00eb\u0003H$\u0000\u00eb)\u0001"+
		"\u0000\u0000\u0000\u00ec\u00ed\u0007\u0005\u0000\u0000\u00ed\u00ee\u0003"+
		",\u0016\u0000\u00ee\u00ef\u0005\u0001\u0000\u0000\u00ef+\u0001\u0000\u0000"+
		"\u0000\u00f0\u00f1\u0005 \u0000\u0000\u00f1-\u0001\u0000\u0000\u0000\u00f2"+
		"\u00f3\u00030\u0018\u0000\u00f3\u00f4\u00034\u001a\u0000\u00f4\u00f5\u0003"+
		"8\u001c\u0000\u00f5\u00f6\u0003<\u001e\u0000\u00f6/\u0001\u0000\u0000"+
		"\u0000\u00f7\u00f8\u0007\u0006\u0000\u0000\u00f8\u00f9\u00032\u0019\u0000"+
		"\u00f9\u00fa\u0005\u0001\u0000\u0000\u00fa1\u0001\u0000\u0000\u0000\u00fb"+
		"\u00fc\u0005 \u0000\u0000\u00fc3\u0001\u0000\u0000\u0000\u00fd\u00fe\u0007"+
		"\u0007\u0000\u0000\u00fe\u00ff\u00036\u001b\u0000\u00ff\u0100\u0005\u0001"+
		"\u0000\u0000\u01005\u0001\u0000\u0000\u0000\u0101\u0102\u0005 \u0000\u0000"+
		"\u01027\u0001\u0000\u0000\u0000\u0103\u0104\u0007\b\u0000\u0000\u0104"+
		"\u0105\u0003:\u001d\u0000\u0105\u0106\u0005\u0001\u0000\u0000\u01069\u0001"+
		"\u0000\u0000\u0000\u0107\u0108\u0005 \u0000\u0000\u0108;\u0001\u0000\u0000"+
		"\u0000\u0109\u010a\u0007\t\u0000\u0000\u010a\u010b\u0003>\u001f\u0000"+
		"\u010b\u010c\u0007\n\u0000\u0000\u010c\u010d\u0005\u0001\u0000\u0000\u010d"+
		"=\u0001\u0000\u0000\u0000\u010e\u010f\u0005 \u0000\u0000\u010f?\u0001"+
		"\u0000\u0000\u0000\u0110\u0111\u0007\u000b\u0000\u0000\u0111\u0113\u0005"+
		"\u0001\u0000\u0000\u0112\u0114\u0003B!\u0000\u0113\u0112\u0001\u0000\u0000"+
		"\u0000\u0114\u0115\u0001\u0000\u0000\u0000\u0115\u0113\u0001\u0000\u0000"+
		"\u0000\u0115\u0116\u0001\u0000\u0000\u0000\u0116A\u0001\u0000\u0000\u0000"+
		"\u0117\u0118\u0003D\"\u0000\u0118\u0119\u0005$\u0000\u0000\u0119\u011a"+
		"\u0003F#\u0000\u011a\u011b\u0007\f\u0000\u0000\u011b\u011c\u0005\u0001"+
		"\u0000\u0000\u011cC\u0001\u0000\u0000\u0000\u011d\u011e\u0005 \u0000\u0000"+
		"\u011eE\u0001\u0000\u0000\u0000\u011f\u0120\u0005 \u0000\u0000\u0120G"+
		"\u0001\u0000\u0000\u0000\u0121\u0122\u0007\r\u0000\u0000\u0122\u0124\u0005"+
		"\u0001\u0000\u0000\u0123\u0125\u0003J%\u0000\u0124\u0123\u0001\u0000\u0000"+
		"\u0000\u0125\u0126\u0001\u0000\u0000\u0000\u0126\u0124\u0001\u0000\u0000"+
		"\u0000\u0126\u0127\u0001\u0000\u0000\u0000\u0127I\u0001\u0000\u0000\u0000"+
		"\u0128\u0129\u0003L&\u0000\u0129\u012a\u0005$\u0000\u0000\u012a\u012e"+
		"\u0003N\'\u0000\u012b\u012d\u0005\u0001\u0000\u0000\u012c\u012b\u0001"+
		"\u0000\u0000\u0000\u012d\u0130\u0001\u0000\u0000\u0000\u012e\u012c\u0001"+
		"\u0000\u0000\u0000\u012e\u012f\u0001\u0000\u0000\u0000\u012fK\u0001\u0000"+
		"\u0000\u0000\u0130\u012e\u0001\u0000\u0000\u0000\u0131\u0132\u0005 \u0000"+
		"\u0000\u0132M\u0001\u0000\u0000\u0000\u0133\u0134\u0005 \u0000\u0000\u0134"+
		"O\u0001\u0000\u0000\u0000\u0135\u0137\u0007\u000e\u0000\u0000\u0136\u0135"+
		"\u0001\u0000\u0000\u0000\u0137\u0138\u0001\u0000\u0000\u0000\u0138\u0136"+
		"\u0001\u0000\u0000\u0000\u0138\u0139\u0001\u0000\u0000\u0000\u0139\u013a"+
		"\u0001\u0000\u0000\u0000\u013a\u013b\u0005\u0001\u0000\u0000\u013bQ\u0001"+
		"\u0000\u0000\u0000\u0014Y`gn\u007f\u0097\u009e\u00a6\u00ac\u00b2\u00bc"+
		"\u00c3\u00c5\u00d9\u00e0\u00e7\u0115\u0126\u012e\u0138";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}