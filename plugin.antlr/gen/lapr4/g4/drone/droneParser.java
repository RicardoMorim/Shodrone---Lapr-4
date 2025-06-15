// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/drone.g4 by ANTLR 4.13.2
package lapr4.g4;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

/**
 * The type Drone parser.
 */
@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class droneParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

    /**
     * The constant _decisionToDFA.
     */
    protected static final DFA[] _decisionToDFA;
    /**
     * The constant _sharedContextCache.
     */
    protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
    /**
     * The constant T__0.
     */
    public static final int
		T__0=1, /**
     * The T __ 1.
     */
    T__1=2, /**
     * The T __ 2.
     */
    T__2=3, /**
     * The T __ 3.
     */
    T__3=4, /**
     * The T __ 4.
     */
    T__4=5, /**
     * The T __ 5.
     */
    T__5=6, /**
     * The T __ 6.
     */
    T__6=7, /**
     * The T __ 7.
     */
    T__7=8, /**
     * The T __ 8.
     */
    T__8=9,
    /**
     * The T __ 9.
     */
    T__9=10, /**
     * The T __ 10.
     */
    T__10=11, /**
     * The T __ 11.
     */
    T__11=12, /**
     * The T __ 12.
     */
    T__12=13, /**
     * The Dronetype.
     */
    DRONETYPE=14, /**
     * The Type.
     */
    TYPE=15, /**
     * The Fname.
     */
    FNAME=16,
    /**
     * The Const.
     */
    CONST=17, /**
     * The Color.
     */
    COLOR=18, /**
     * The Varname.
     */
    VARNAME=19, /**
     * The Negative.
     */
    NEGATIVE=20, /**
     * The Number.
     */
    NUMBER=21, /**
     * The Ws.
     */
    WS=22;
    /**
     * The constant RULE_start.
     */
    public static final int
		RULE_start = 0, /**
     * The Rule script.
     */
    RULE_script = 1, /**
     * The Rule version.
     */
    RULE_version = 2, /**
     * The Rule declaration.
     */
    RULE_declaration = 3,
    /**
     * The Rule value.
     */
    RULE_value = 4, /**
     * The Rule position.
     */
    RULE_position = 5, /**
     * The Rule array of positions.
     */
    RULE_arrayOfPositions = 6, /**
     * The Rule vector op.
     */
    RULE_vectorOp = 7,
    /**
     * The Rule math expr.
     */
    RULE_mathExpr = 8, /**
     * The Rule math term.
     */
    RULE_mathTerm = 9, /**
     * The Rule math factor.
     */
    RULE_mathFactor = 10, /**
     * The Rule instructions.
     */
    RULE_instructions = 11,
    /**
     * The Rule instruction.
     */
    RULE_instruction = 12, /**
     * The Rule error recovery.
     */
    RULE_errorRecovery = 13, /**
     * The Rule function call.
     */
    RULE_functionCall = 14,
    /**
     * The Rule args.
     */
    RULE_args = 15, /**
     * The Rule arg.
     */
    RULE_arg = 16;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "script", "version", "declaration", "value", "position", "arrayOfPositions", 
			"vectorOp", "mathExpr", "mathTerm", "mathFactor", "instructions", "instruction", 
			"errorRecovery", "functionCall", "args", "arg"
		};
	}

    /**
     * The constant ruleNames.
     */
    public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'programming'", "'language'", "'version'", "'='", "';'", "'('", 
			"','", "')'", "'-'", "'+'", "'*'", "'/'", "'%'", null, null, null, "'PI'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, "DRONETYPE", "TYPE", "FNAME", "CONST", "COLOR", "VARNAME", 
			"NEGATIVE", "NUMBER", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
    /**
     * The constant VOCABULARY.
     */
    public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

    /**
     * The constant tokenNames.
     *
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

    /**
     * Get token names string [ ].
     *
     * @return the string [ ]
     */
    @Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

    /**
     * Gets vocabulary.
     *
     * @return the vocabulary
     */
    @Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

    /**
     * Gets grammar file name.
     *
     * @return the grammar file name
     */
    @Override
	public String getGrammarFileName() { return "drone.g4"; }

    /**
     * Get rule names string [ ].
     *
     * @return the string [ ]
     */
    @Override
	public String[] getRuleNames() { return ruleNames; }

    /**
     * Gets serialized atn.
     *
     * @return the serialized atn
     */
    @Override
	public String getSerializedATN() { return _serializedATN; }

    /**
     * Gets atn.
     *
     * @return the atn
     */
    @Override
	public ATN getATN() { return _ATN; }

    /**
     * Instantiates a new Drone parser.
     *
     * @param input the input
     */
    public droneParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

    /**
     * The type Start context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class StartContext extends ParserRuleContext {
        /**
         * Script script context.
         *
         * @return the script context
         */
        public ScriptContext script() {
			return getRuleContext(ScriptContext.class,0);
		}

        /**
         * Eof terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode EOF() { return getToken(droneParser.EOF, 0); }

        /**
         * Instantiates a new Start context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_start; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterStart(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitStart(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitStart(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Start start context.
     *
     * @return the start context
     * @throws RecognitionException the recognition exception
     */
    public final StartContext start() throws RecognitionException {
		StartContext _localctx = new StartContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_start);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(34);
			script();
			setState(35);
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

    /**
     * The type Script context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class ScriptContext extends ParserRuleContext {
        /**
         * Version version context.
         *
         * @return the version context
         */
        public VersionContext version() {
			return getRuleContext(VersionContext.class,0);
		}

        /**
         * Instructions instructions context.
         *
         * @return the instructions context
         */
        public InstructionsContext instructions() {
			return getRuleContext(InstructionsContext.class,0);
		}

        /**
         * Declaration list.
         *
         * @return the list
         */
        public List<DeclarationContext> declaration() {
			return getRuleContexts(DeclarationContext.class);
		}

        /**
         * Declaration declaration context.
         *
         * @param i the
         * @return the declaration context
         */
        public DeclarationContext declaration(int i) {
			return getRuleContext(DeclarationContext.class,i);
		}

        /**
         * Instantiates a new Script context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public ScriptContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_script; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterScript(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitScript(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitScript(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Script script context.
     *
     * @return the script context
     * @throws RecognitionException the recognition exception
     */
    public final ScriptContext script() throws RecognitionException {
		ScriptContext _localctx = new ScriptContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_script);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(37);
			version();
			setState(41);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(38);
					declaration();
					}
					} 
				}
				setState(43);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			setState(44);
			instructions();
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

    /**
     * The type Version context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class VersionContext extends ParserRuleContext {
        /**
         * Dronetype terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode DRONETYPE() { return getToken(droneParser.DRONETYPE, 0); }

        /**
         * Number terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode NUMBER() { return getToken(droneParser.NUMBER, 0); }

        /**
         * Negative terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode NEGATIVE() { return getToken(droneParser.NEGATIVE, 0); }

        /**
         * Instantiates a new Version context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public VersionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_version; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterVersion(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitVersion(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitVersion(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Version version context.
     *
     * @return the version context
     * @throws RecognitionException the recognition exception
     */
    public final VersionContext version() throws RecognitionException {
		VersionContext _localctx = new VersionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_version);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(46);
			match(DRONETYPE);
			setState(47);
			match(T__0);
			setState(48);
			match(T__1);
			setState(49);
			match(T__2);
			setState(50);
			_la = _input.LA(1);
			if ( !(_la==NEGATIVE || _la==NUMBER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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

    /**
     * The type Declaration context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class DeclarationContext extends ParserRuleContext {
        /**
         * Type terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode TYPE() { return getToken(droneParser.TYPE, 0); }

        /**
         * Varname terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode VARNAME() { return getToken(droneParser.VARNAME, 0); }

        /**
         * Value value context.
         *
         * @return the value context
         */
        public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}

        /**
         * Instantiates a new Declaration context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public DeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_declaration; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterDeclaration(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitDeclaration(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Declaration declaration context.
     *
     * @return the declaration context
     * @throws RecognitionException the recognition exception
     */
    public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_declaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(52);
			match(TYPE);
			setState(53);
			match(VARNAME);
			setState(54);
			match(T__3);
			setState(55);
			value();
			setState(56);
			match(T__4);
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

    /**
     * The type Value context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class ValueContext extends ParserRuleContext {
        /**
         * Number terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode NUMBER() { return getToken(droneParser.NUMBER, 0); }

        /**
         * Negative terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode NEGATIVE() { return getToken(droneParser.NEGATIVE, 0); }

        /**
         * Position position context.
         *
         * @return the position context
         */
        public PositionContext position() {
			return getRuleContext(PositionContext.class,0);
		}

        /**
         * Array of positions array of positions context.
         *
         * @return the array of positions context
         */
        public ArrayOfPositionsContext arrayOfPositions() {
			return getRuleContext(ArrayOfPositionsContext.class,0);
		}

        /**
         * Vector op vector op context.
         *
         * @return the vector op context
         */
        public VectorOpContext vectorOp() {
			return getRuleContext(VectorOpContext.class,0);
		}

        /**
         * Varname terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode VARNAME() { return getToken(droneParser.VARNAME, 0); }

        /**
         * Math expr math expr context.
         *
         * @return the math expr context
         */
        public MathExprContext mathExpr() {
			return getRuleContext(MathExprContext.class,0);
		}

        /**
         * Instantiates a new Value context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_value; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterValue(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitValue(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitValue(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Value value context.
     *
     * @return the value context
     * @throws RecognitionException the recognition exception
     */
    public final ValueContext value() throws RecognitionException {
		ValueContext _localctx = new ValueContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_value);
		try {
			setState(65);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(58);
				match(NUMBER);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(59);
				match(NEGATIVE);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(60);
				position();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(61);
				arrayOfPositions();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(62);
				vectorOp();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(63);
				match(VARNAME);
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(64);
				mathExpr();
				}
				break;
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

    /**
     * The type Position context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class PositionContext extends ParserRuleContext {
        /**
         * Number list.
         *
         * @return the list
         */
        public List<TerminalNode> NUMBER() { return getTokens(droneParser.NUMBER); }

        /**
         * Number terminal node.
         *
         * @param i the
         * @return the terminal node
         */
        public TerminalNode NUMBER(int i) {
			return getToken(droneParser.NUMBER, i);
		}

        /**
         * Negative list.
         *
         * @return the list
         */
        public List<TerminalNode> NEGATIVE() { return getTokens(droneParser.NEGATIVE); }

        /**
         * Negative terminal node.
         *
         * @param i the
         * @return the terminal node
         */
        public TerminalNode NEGATIVE(int i) {
			return getToken(droneParser.NEGATIVE, i);
		}

        /**
         * Instantiates a new Position context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public PositionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_position; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterPosition(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitPosition(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitPosition(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Position position context.
     *
     * @return the position context
     * @throws RecognitionException the recognition exception
     */
    public final PositionContext position() throws RecognitionException {
		PositionContext _localctx = new PositionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_position);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(67);
			match(T__5);
			setState(68);
			_la = _input.LA(1);
			if ( !(_la==NEGATIVE || _la==NUMBER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(69);
			match(T__6);
			setState(70);
			_la = _input.LA(1);
			if ( !(_la==NEGATIVE || _la==NUMBER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(71);
			match(T__6);
			setState(72);
			_la = _input.LA(1);
			if ( !(_la==NEGATIVE || _la==NUMBER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(73);
			match(T__7);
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

    /**
     * The type Array of positions context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class ArrayOfPositionsContext extends ParserRuleContext {
        /**
         * Position list.
         *
         * @return the list
         */
        public List<PositionContext> position() {
			return getRuleContexts(PositionContext.class);
		}

        /**
         * Position position context.
         *
         * @param i the
         * @return the position context
         */
        public PositionContext position(int i) {
			return getRuleContext(PositionContext.class,i);
		}

        /**
         * Instantiates a new Array of positions context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public ArrayOfPositionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_arrayOfPositions; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterArrayOfPositions(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitArrayOfPositions(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitArrayOfPositions(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Array of positions array of positions context.
     *
     * @return the array of positions context
     * @throws RecognitionException the recognition exception
     */
    public final ArrayOfPositionsContext arrayOfPositions() throws RecognitionException {
		ArrayOfPositionsContext _localctx = new ArrayOfPositionsContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_arrayOfPositions);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(75);
			match(T__5);
			setState(76);
			position();
			setState(81);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__6) {
				{
				{
				setState(77);
				match(T__6);
				setState(78);
				position();
				}
				}
				setState(83);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(84);
			match(T__7);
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

    /**
     * The type Vector op context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class VectorOpContext extends ParserRuleContext {
        /**
         * Position list.
         *
         * @return the list
         */
        public List<PositionContext> position() {
			return getRuleContexts(PositionContext.class);
		}

        /**
         * Position position context.
         *
         * @param i the
         * @return the position context
         */
        public PositionContext position(int i) {
			return getRuleContext(PositionContext.class,i);
		}

        /**
         * Instantiates a new Vector op context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public VectorOpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_vectorOp; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterVectorOp(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitVectorOp(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitVectorOp(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Vector op vector op context.
     *
     * @return the vector op context
     * @throws RecognitionException the recognition exception
     */
    public final VectorOpContext vectorOp() throws RecognitionException {
		VectorOpContext _localctx = new VectorOpContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_vectorOp);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(86);
			position();
			setState(87);
			_la = _input.LA(1);
			if ( !(_la==T__8 || _la==T__9) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(88);
			position();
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

    /**
     * The type Math expr context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class MathExprContext extends ParserRuleContext {
        /**
         * Math term list.
         *
         * @return the list
         */
        public List<MathTermContext> mathTerm() {
			return getRuleContexts(MathTermContext.class);
		}

        /**
         * Math term math term context.
         *
         * @param i the
         * @return the math term context
         */
        public MathTermContext mathTerm(int i) {
			return getRuleContext(MathTermContext.class,i);
		}

        /**
         * Instantiates a new Math expr context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public MathExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_mathExpr; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterMathExpr(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitMathExpr(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitMathExpr(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Math expr math expr context.
     *
     * @return the math expr context
     * @throws RecognitionException the recognition exception
     */
    public final MathExprContext mathExpr() throws RecognitionException {
		MathExprContext _localctx = new MathExprContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_mathExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(90);
			mathTerm();
			setState(95);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__8 || _la==T__9) {
				{
				{
				setState(91);
				_la = _input.LA(1);
				if ( !(_la==T__8 || _la==T__9) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(92);
				mathTerm();
				}
				}
				setState(97);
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

    /**
     * The type Math term context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class MathTermContext extends ParserRuleContext {
        /**
         * Math factor list.
         *
         * @return the list
         */
        public List<MathFactorContext> mathFactor() {
			return getRuleContexts(MathFactorContext.class);
		}

        /**
         * Math factor math factor context.
         *
         * @param i the
         * @return the math factor context
         */
        public MathFactorContext mathFactor(int i) {
			return getRuleContext(MathFactorContext.class,i);
		}

        /**
         * Instantiates a new Math term context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public MathTermContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_mathTerm; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterMathTerm(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitMathTerm(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitMathTerm(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Math term math term context.
     *
     * @return the math term context
     * @throws RecognitionException the recognition exception
     */
    public final MathTermContext mathTerm() throws RecognitionException {
		MathTermContext _localctx = new MathTermContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_mathTerm);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(98);
			mathFactor();
			setState(103);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 14336L) != 0)) {
				{
				{
				setState(99);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 14336L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(100);
				mathFactor();
				}
				}
				setState(105);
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

    /**
     * The type Math factor context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class MathFactorContext extends ParserRuleContext {
        /**
         * Number terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode NUMBER() { return getToken(droneParser.NUMBER, 0); }

        /**
         * Negative terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode NEGATIVE() { return getToken(droneParser.NEGATIVE, 0); }

        /**
         * Varname terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode VARNAME() { return getToken(droneParser.VARNAME, 0); }

        /**
         * Const terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode CONST() { return getToken(droneParser.CONST, 0); }

        /**
         * Math expr math expr context.
         *
         * @return the math expr context
         */
        public MathExprContext mathExpr() {
			return getRuleContext(MathExprContext.class,0);
		}

        /**
         * Instantiates a new Math factor context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public MathFactorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_mathFactor; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterMathFactor(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitMathFactor(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitMathFactor(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Math factor math factor context.
     *
     * @return the math factor context
     * @throws RecognitionException the recognition exception
     */
    public final MathFactorContext mathFactor() throws RecognitionException {
		MathFactorContext _localctx = new MathFactorContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_mathFactor);
		try {
			setState(114);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMBER:
				enterOuterAlt(_localctx, 1);
				{
				setState(106);
				match(NUMBER);
				}
				break;
			case NEGATIVE:
				enterOuterAlt(_localctx, 2);
				{
				setState(107);
				match(NEGATIVE);
				}
				break;
			case VARNAME:
				enterOuterAlt(_localctx, 3);
				{
				setState(108);
				match(VARNAME);
				}
				break;
			case CONST:
				enterOuterAlt(_localctx, 4);
				{
				setState(109);
				match(CONST);
				}
				break;
			case T__5:
				enterOuterAlt(_localctx, 5);
				{
				setState(110);
				match(T__5);
				setState(111);
				mathExpr();
				setState(112);
				match(T__7);
				}
				break;
			default:
				throw new NoViableAltException(this);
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

    /**
     * The type Instructions context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class InstructionsContext extends ParserRuleContext {
        /**
         * Instruction list.
         *
         * @return the list
         */
        public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}

        /**
         * Instruction instruction context.
         *
         * @param i the
         * @return the instruction context
         */
        public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}

        /**
         * Error recovery list.
         *
         * @return the list
         */
        public List<ErrorRecoveryContext> errorRecovery() {
			return getRuleContexts(ErrorRecoveryContext.class);
		}

        /**
         * Error recovery error recovery context.
         *
         * @param i the
         * @return the error recovery context
         */
        public ErrorRecoveryContext errorRecovery(int i) {
			return getRuleContext(ErrorRecoveryContext.class,i);
		}

        /**
         * Instantiates a new Instructions context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public InstructionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_instructions; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterInstructions(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitInstructions(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitInstructions(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Instructions instructions context.
     *
     * @return the instructions context
     * @throws RecognitionException the recognition exception
     */
    public final InstructionsContext instructions() throws RecognitionException {
		InstructionsContext _localctx = new InstructionsContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_instructions);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(120);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			while ( _alt!=1 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1+1 ) {
					{
					setState(118);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
					case 1:
						{
						setState(116);
						instruction();
						}
						break;
					case 2:
						{
						setState(117);
						errorRecovery();
						}
						break;
					}
					} 
				}
				setState(122);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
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

    /**
     * The type Instruction context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class InstructionContext extends ParserRuleContext {
        /**
         * Function call function call context.
         *
         * @return the function call context
         */
        public FunctionCallContext functionCall() {
			return getRuleContext(FunctionCallContext.class,0);
		}

        /**
         * Instantiates a new Instruction context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public InstructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_instruction; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterInstruction(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitInstruction(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitInstruction(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Instruction instruction context.
     *
     * @return the instruction context
     * @throws RecognitionException the recognition exception
     */
    public final InstructionContext instruction() throws RecognitionException {
		InstructionContext _localctx = new InstructionContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_instruction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(123);
			functionCall();
			setState(124);
			match(T__4);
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

    /**
     * The type Error recovery context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class ErrorRecoveryContext extends ParserRuleContext {
        /**
         * Instantiates a new Error recovery context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public ErrorRecoveryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_errorRecovery; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterErrorRecovery(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitErrorRecovery(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitErrorRecovery(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Error recovery error recovery context.
     *
     * @return the error recovery context
     * @throws RecognitionException the recognition exception
     */
    public final ErrorRecoveryContext errorRecovery() throws RecognitionException {
		ErrorRecoveryContext _localctx = new ErrorRecoveryContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_errorRecovery);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(129);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8388574L) != 0)) {
				{
				{
				setState(126);
				_la = _input.LA(1);
				if ( _la <= 0 || (_la==T__4) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(131);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(132);
			match(T__4);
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

    /**
     * The type Function call context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class FunctionCallContext extends ParserRuleContext {
        /**
         * Fname terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode FNAME() { return getToken(droneParser.FNAME, 0); }

        /**
         * Args args context.
         *
         * @return the args context
         */
        public ArgsContext args() {
			return getRuleContext(ArgsContext.class,0);
		}

        /**
         * Instantiates a new Function call context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public FunctionCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_functionCall; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterFunctionCall(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitFunctionCall(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitFunctionCall(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Function call function call context.
     *
     * @return the function call context
     * @throws RecognitionException the recognition exception
     */
    public final FunctionCallContext functionCall() throws RecognitionException {
		FunctionCallContext _localctx = new FunctionCallContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_functionCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(134);
			match(FNAME);
			setState(135);
			match(T__5);
			setState(137);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4063296L) != 0)) {
				{
				setState(136);
				args();
				}
			}

			setState(139);
			match(T__7);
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

    /**
     * The type Args context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class ArgsContext extends ParserRuleContext {
        /**
         * Arg list.
         *
         * @return the list
         */
        public List<ArgContext> arg() {
			return getRuleContexts(ArgContext.class);
		}

        /**
         * Arg arg context.
         *
         * @param i the
         * @return the arg context
         */
        public ArgContext arg(int i) {
			return getRuleContext(ArgContext.class,i);
		}

        /**
         * Instantiates a new Args context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public ArgsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_args; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterArgs(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitArgs(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitArgs(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Args args context.
     *
     * @return the args context
     * @throws RecognitionException the recognition exception
     */
    public final ArgsContext args() throws RecognitionException {
		ArgsContext _localctx = new ArgsContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_args);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(141);
			arg();
			setState(146);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__6) {
				{
				{
				setState(142);
				match(T__6);
				setState(143);
				arg();
				}
				}
				setState(148);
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

    /**
     * The type Arg context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class ArgContext extends ParserRuleContext {
        /**
         * Position position context.
         *
         * @return the position context
         */
        public PositionContext position() {
			return getRuleContext(PositionContext.class,0);
		}

        /**
         * Number terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode NUMBER() { return getToken(droneParser.NUMBER, 0); }

        /**
         * Negative terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode NEGATIVE() { return getToken(droneParser.NEGATIVE, 0); }

        /**
         * Varname terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode VARNAME() { return getToken(droneParser.VARNAME, 0); }

        /**
         * Math expr math expr context.
         *
         * @return the math expr context
         */
        public MathExprContext mathExpr() {
			return getRuleContext(MathExprContext.class,0);
		}

        /**
         * Color terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode COLOR() { return getToken(droneParser.COLOR, 0); }

        /**
         * Array of positions array of positions context.
         *
         * @return the array of positions context
         */
        public ArrayOfPositionsContext arrayOfPositions() {
			return getRuleContext(ArrayOfPositionsContext.class,0);
		}

        /**
         * Instantiates a new Arg context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public ArgContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_arg; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).enterArg(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof droneListener ) ((droneListener)listener).exitArg(this);
		}

        /**
         * Accept t.
         *
         * @param <T>     the type parameter
         * @param visitor the visitor
         * @return the t
         */
        @Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof droneVisitor ) return ((droneVisitor<? extends T>)visitor).visitArg(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Arg arg context.
     *
     * @return the arg context
     * @throws RecognitionException the recognition exception
     */
    public final ArgContext arg() throws RecognitionException {
		ArgContext _localctx = new ArgContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_arg);
		try {
			setState(156);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(149);
				position();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(150);
				match(NUMBER);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(151);
				match(NEGATIVE);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(152);
				match(VARNAME);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(153);
				mathExpr();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(154);
				match(COLOR);
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(155);
				arrayOfPositions();
				}
				break;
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

    /**
     * The constant _serializedATN.
     */
    public static final String _serializedATN =
		"\u0004\u0001\u0016\u009f\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0001\u0001\u0001\u0005\u0001(\b\u0001\n\u0001\f\u0001+\t\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0003\u0004B\b\u0004\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006P\b"+
		"\u0006\n\u0006\f\u0006S\t\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0005\b^\b\b\n"+
		"\b\f\ba\t\b\u0001\t\u0001\t\u0001\t\u0005\tf\b\t\n\t\f\ti\t\t\u0001\n"+
		"\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003\ns\b\n"+
		"\u0001\u000b\u0001\u000b\u0005\u000bw\b\u000b\n\u000b\f\u000bz\t\u000b"+
		"\u0001\f\u0001\f\u0001\f\u0001\r\u0005\r\u0080\b\r\n\r\f\r\u0083\t\r\u0001"+
		"\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u008a\b\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0005\u000f"+
		"\u0091\b\u000f\n\u000f\f\u000f\u0094\t\u000f\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u009d"+
		"\b\u0010\u0001\u0010\u0001x\u0000\u0011\u0000\u0002\u0004\u0006\b\n\f"+
		"\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \u0000\u0004\u0001"+
		"\u0000\u0014\u0015\u0001\u0000\t\n\u0001\u0000\u000b\r\u0001\u0000\u0005"+
		"\u0005\u00a6\u0000\"\u0001\u0000\u0000\u0000\u0002%\u0001\u0000\u0000"+
		"\u0000\u0004.\u0001\u0000\u0000\u0000\u00064\u0001\u0000\u0000\u0000\b"+
		"A\u0001\u0000\u0000\u0000\nC\u0001\u0000\u0000\u0000\fK\u0001\u0000\u0000"+
		"\u0000\u000eV\u0001\u0000\u0000\u0000\u0010Z\u0001\u0000\u0000\u0000\u0012"+
		"b\u0001\u0000\u0000\u0000\u0014r\u0001\u0000\u0000\u0000\u0016x\u0001"+
		"\u0000\u0000\u0000\u0018{\u0001\u0000\u0000\u0000\u001a\u0081\u0001\u0000"+
		"\u0000\u0000\u001c\u0086\u0001\u0000\u0000\u0000\u001e\u008d\u0001\u0000"+
		"\u0000\u0000 \u009c\u0001\u0000\u0000\u0000\"#\u0003\u0002\u0001\u0000"+
		"#$\u0005\u0000\u0000\u0001$\u0001\u0001\u0000\u0000\u0000%)\u0003\u0004"+
		"\u0002\u0000&(\u0003\u0006\u0003\u0000\'&\u0001\u0000\u0000\u0000(+\u0001"+
		"\u0000\u0000\u0000)\'\u0001\u0000\u0000\u0000)*\u0001\u0000\u0000\u0000"+
		"*,\u0001\u0000\u0000\u0000+)\u0001\u0000\u0000\u0000,-\u0003\u0016\u000b"+
		"\u0000-\u0003\u0001\u0000\u0000\u0000./\u0005\u000e\u0000\u0000/0\u0005"+
		"\u0001\u0000\u000001\u0005\u0002\u0000\u000012\u0005\u0003\u0000\u0000"+
		"23\u0007\u0000\u0000\u00003\u0005\u0001\u0000\u0000\u000045\u0005\u000f"+
		"\u0000\u000056\u0005\u0013\u0000\u000067\u0005\u0004\u0000\u000078\u0003"+
		"\b\u0004\u000089\u0005\u0005\u0000\u00009\u0007\u0001\u0000\u0000\u0000"+
		":B\u0005\u0015\u0000\u0000;B\u0005\u0014\u0000\u0000<B\u0003\n\u0005\u0000"+
		"=B\u0003\f\u0006\u0000>B\u0003\u000e\u0007\u0000?B\u0005\u0013\u0000\u0000"+
		"@B\u0003\u0010\b\u0000A:\u0001\u0000\u0000\u0000A;\u0001\u0000\u0000\u0000"+
		"A<\u0001\u0000\u0000\u0000A=\u0001\u0000\u0000\u0000A>\u0001\u0000\u0000"+
		"\u0000A?\u0001\u0000\u0000\u0000A@\u0001\u0000\u0000\u0000B\t\u0001\u0000"+
		"\u0000\u0000CD\u0005\u0006\u0000\u0000DE\u0007\u0000\u0000\u0000EF\u0005"+
		"\u0007\u0000\u0000FG\u0007\u0000\u0000\u0000GH\u0005\u0007\u0000\u0000"+
		"HI\u0007\u0000\u0000\u0000IJ\u0005\b\u0000\u0000J\u000b\u0001\u0000\u0000"+
		"\u0000KL\u0005\u0006\u0000\u0000LQ\u0003\n\u0005\u0000MN\u0005\u0007\u0000"+
		"\u0000NP\u0003\n\u0005\u0000OM\u0001\u0000\u0000\u0000PS\u0001\u0000\u0000"+
		"\u0000QO\u0001\u0000\u0000\u0000QR\u0001\u0000\u0000\u0000RT\u0001\u0000"+
		"\u0000\u0000SQ\u0001\u0000\u0000\u0000TU\u0005\b\u0000\u0000U\r\u0001"+
		"\u0000\u0000\u0000VW\u0003\n\u0005\u0000WX\u0007\u0001\u0000\u0000XY\u0003"+
		"\n\u0005\u0000Y\u000f\u0001\u0000\u0000\u0000Z_\u0003\u0012\t\u0000[\\"+
		"\u0007\u0001\u0000\u0000\\^\u0003\u0012\t\u0000][\u0001\u0000\u0000\u0000"+
		"^a\u0001\u0000\u0000\u0000_]\u0001\u0000\u0000\u0000_`\u0001\u0000\u0000"+
		"\u0000`\u0011\u0001\u0000\u0000\u0000a_\u0001\u0000\u0000\u0000bg\u0003"+
		"\u0014\n\u0000cd\u0007\u0002\u0000\u0000df\u0003\u0014\n\u0000ec\u0001"+
		"\u0000\u0000\u0000fi\u0001\u0000\u0000\u0000ge\u0001\u0000\u0000\u0000"+
		"gh\u0001\u0000\u0000\u0000h\u0013\u0001\u0000\u0000\u0000ig\u0001\u0000"+
		"\u0000\u0000js\u0005\u0015\u0000\u0000ks\u0005\u0014\u0000\u0000ls\u0005"+
		"\u0013\u0000\u0000ms\u0005\u0011\u0000\u0000no\u0005\u0006\u0000\u0000"+
		"op\u0003\u0010\b\u0000pq\u0005\b\u0000\u0000qs\u0001\u0000\u0000\u0000"+
		"rj\u0001\u0000\u0000\u0000rk\u0001\u0000\u0000\u0000rl\u0001\u0000\u0000"+
		"\u0000rm\u0001\u0000\u0000\u0000rn\u0001\u0000\u0000\u0000s\u0015\u0001"+
		"\u0000\u0000\u0000tw\u0003\u0018\f\u0000uw\u0003\u001a\r\u0000vt\u0001"+
		"\u0000\u0000\u0000vu\u0001\u0000\u0000\u0000wz\u0001\u0000\u0000\u0000"+
		"xy\u0001\u0000\u0000\u0000xv\u0001\u0000\u0000\u0000y\u0017\u0001\u0000"+
		"\u0000\u0000zx\u0001\u0000\u0000\u0000{|\u0003\u001c\u000e\u0000|}\u0005"+
		"\u0005\u0000\u0000}\u0019\u0001\u0000\u0000\u0000~\u0080\b\u0003\u0000"+
		"\u0000\u007f~\u0001\u0000\u0000\u0000\u0080\u0083\u0001\u0000\u0000\u0000"+
		"\u0081\u007f\u0001\u0000\u0000\u0000\u0081\u0082\u0001\u0000\u0000\u0000"+
		"\u0082\u0084\u0001\u0000\u0000\u0000\u0083\u0081\u0001\u0000\u0000\u0000"+
		"\u0084\u0085\u0005\u0005\u0000\u0000\u0085\u001b\u0001\u0000\u0000\u0000"+
		"\u0086\u0087\u0005\u0010\u0000\u0000\u0087\u0089\u0005\u0006\u0000\u0000"+
		"\u0088\u008a\u0003\u001e\u000f\u0000\u0089\u0088\u0001\u0000\u0000\u0000"+
		"\u0089\u008a\u0001\u0000\u0000\u0000\u008a\u008b\u0001\u0000\u0000\u0000"+
		"\u008b\u008c\u0005\b\u0000\u0000\u008c\u001d\u0001\u0000\u0000\u0000\u008d"+
		"\u0092\u0003 \u0010\u0000\u008e\u008f\u0005\u0007\u0000\u0000\u008f\u0091"+
		"\u0003 \u0010\u0000\u0090\u008e\u0001\u0000\u0000\u0000\u0091\u0094\u0001"+
		"\u0000\u0000\u0000\u0092\u0090\u0001\u0000\u0000\u0000\u0092\u0093\u0001"+
		"\u0000\u0000\u0000\u0093\u001f\u0001\u0000\u0000\u0000\u0094\u0092\u0001"+
		"\u0000\u0000\u0000\u0095\u009d\u0003\n\u0005\u0000\u0096\u009d\u0005\u0015"+
		"\u0000\u0000\u0097\u009d\u0005\u0014\u0000\u0000\u0098\u009d\u0005\u0013"+
		"\u0000\u0000\u0099\u009d\u0003\u0010\b\u0000\u009a\u009d\u0005\u0012\u0000"+
		"\u0000\u009b\u009d\u0003\f\u0006\u0000\u009c\u0095\u0001\u0000\u0000\u0000"+
		"\u009c\u0096\u0001\u0000\u0000\u0000\u009c\u0097\u0001\u0000\u0000\u0000"+
		"\u009c\u0098\u0001\u0000\u0000\u0000\u009c\u0099\u0001\u0000\u0000\u0000"+
		"\u009c\u009a\u0001\u0000\u0000\u0000\u009c\u009b\u0001\u0000\u0000\u0000"+
		"\u009d!\u0001\u0000\u0000\u0000\f)AQ_grvx\u0081\u0089\u0092\u009c";
    /**
     * The constant _ATN.
     */
    public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}