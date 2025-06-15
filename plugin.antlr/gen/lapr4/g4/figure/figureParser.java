// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/figure.g4 by ANTLR 4.13.2
package lapr4.g4.generated.figure;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;

/**
 * The type Figure parser.
 */
@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class figureParser extends Parser {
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
     * The T __ 13.
     */
    T__13=14, /**
     * The T __ 14.
     */
    T__14=15, /**
     * The T __ 15.
     */
    T__15=16, /**
     * The T __ 16.
     */
    T__16=17,
    /**
     * The T __ 17.
     */
    T__17=18, /**
     * The T __ 18.
     */
    T__18=19, /**
     * The Type.
     */
    TYPE=20, /**
     * The Fname.
     */
    FNAME=21, /**
     * The Const.
     */
    CONST=22, /**
     * The Color.
     */
    COLOR=23, /**
     * The Varname.
     */
    VARNAME=24,
    /**
     * The String.
     */
    STRING=25, /**
     * The Number.
     */
    NUMBER=26, /**
     * The Boolean.
     */
    BOOLEAN=27, /**
     * The Version.
     */
    VERSION=28, /**
     * The Ws.
     */
    WS=29;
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
     * The Rule math expr.
     */
    RULE_mathExpr = 6, /**
     * The Rule math term.
     */
    RULE_mathTerm = 7,
    /**
     * The Rule math factor.
     */
    RULE_mathFactor = 8, /**
     * The Rule constructor.
     */
    RULE_constructor = 9, /**
     * The Rule args.
     */
    RULE_args = 10, /**
     * The Rule arg.
     */
    RULE_arg = 11,
    /**
     * The Rule commands.
     */
    RULE_commands = 12, /**
     * The Rule command.
     */
    RULE_command = 13, /**
     * The Rule obj function call.
     */
    RULE_objFunctionCall = 14, /**
     * The Rule dsl function.
     */
    RULE_dslFunction = 15,
    /**
     * The Rule function call.
     */
    RULE_functionCall = 16, /**
     * The Rule block.
     */
    RULE_block = 17;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "script", "version", "declaration", "value", "position", "mathExpr", 
			"mathTerm", "mathFactor", "constructor", "args", "arg", "commands", "command", 
			"objFunctionCall", "dslFunction", "functionCall", "block"
		};
	}

    /**
     * The constant ruleNames.
     */
    public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'DSL'", "'version'", "';'", "'='", "'('", "','", "')'", "'+'", 
			"'-'", "'*'", "'/'", "'%'", "'.'", "'before'", "'endbefore'", "'group'", 
			"'endgroup'", "'after'", "'endafter'", null, null, "'PI'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, "TYPE", "FNAME", "CONST", 
			"COLOR", "VARNAME", "STRING", "NUMBER", "BOOLEAN", "VERSION", "WS"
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
	public String getGrammarFileName() { return "figure.g4"; }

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
     * Instantiates a new Figure parser.
     *
     * @param input the input
     */
    public figureParser(TokenStream input) {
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
        public TerminalNode EOF() { return getToken(figureParser.EOF, 0); }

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
			if ( listener instanceof figureListener ) ((figureListener)listener).enterStart(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitStart(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitStart(this);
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
			setState(36);
			script();
			setState(37);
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
         * Commands commands context.
         *
         * @return the commands context
         */
        public CommandsContext commands() {
			return getRuleContext(CommandsContext.class,0);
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
			if ( listener instanceof figureListener ) ((figureListener)listener).enterScript(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitScript(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitScript(this);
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
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(39);
			version();
			setState(41); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(40);
				declaration();
				}
				}
				setState(43); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==TYPE );
			setState(45);
			commands();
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
         * Version terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode VERSION() { return getToken(figureParser.VERSION, 0); }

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
			if ( listener instanceof figureListener ) ((figureListener)listener).enterVersion(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitVersion(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitVersion(this);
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
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(47);
			match(T__0);
			setState(48);
			match(T__1);
			setState(49);
			match(VERSION);
			setState(50);
			match(T__2);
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
        public TerminalNode TYPE() { return getToken(figureParser.TYPE, 0); }

        /**
         * Varname terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode VARNAME() { return getToken(figureParser.VARNAME, 0); }

        /**
         * Constructor constructor context.
         *
         * @return the constructor context
         */
        public ConstructorContext constructor() {
			return getRuleContext(ConstructorContext.class,0);
		}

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
			if ( listener instanceof figureListener ) ((figureListener)listener).enterDeclaration(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitDeclaration(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitDeclaration(this);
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
			setState(57);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__3:
				{
				{
				setState(54);
				match(T__3);
				setState(55);
				value();
				}
				}
				break;
			case T__4:
				{
				setState(56);
				constructor();
				}
				break;
			case T__2:
				break;
			default:
				break;
			}
			setState(59);
			match(T__2);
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
        public TerminalNode NUMBER() { return getToken(figureParser.NUMBER, 0); }

        /**
         * String terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode STRING() { return getToken(figureParser.STRING, 0); }

        /**
         * Position position context.
         *
         * @return the position context
         */
        public PositionContext position() {
			return getRuleContext(PositionContext.class,0);
		}

        /**
         * Varname terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode VARNAME() { return getToken(figureParser.VARNAME, 0); }

        /**
         * Math expr math expr context.
         *
         * @return the math expr context
         */
        public MathExprContext mathExpr() {
			return getRuleContext(MathExprContext.class,0);
		}

        /**
         * Boolean terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode BOOLEAN() { return getToken(figureParser.BOOLEAN, 0); }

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
			if ( listener instanceof figureListener ) ((figureListener)listener).enterValue(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitValue(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitValue(this);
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
			setState(67);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(61);
				match(NUMBER);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(62);
				match(STRING);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(63);
				position();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(64);
				match(VARNAME);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(65);
				mathExpr();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(66);
				match(BOOLEAN);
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
        public List<TerminalNode> NUMBER() { return getTokens(figureParser.NUMBER); }

        /**
         * Number terminal node.
         *
         * @param i the
         * @return the terminal node
         */
        public TerminalNode NUMBER(int i) {
			return getToken(figureParser.NUMBER, i);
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
			if ( listener instanceof figureListener ) ((figureListener)listener).enterPosition(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitPosition(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitPosition(this);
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
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(69);
			match(T__4);
			setState(70);
			match(NUMBER);
			setState(71);
			match(T__5);
			setState(72);
			match(NUMBER);
			setState(73);
			match(T__5);
			setState(74);
			match(NUMBER);
			setState(75);
			match(T__6);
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
			if ( listener instanceof figureListener ) ((figureListener)listener).enterMathExpr(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitMathExpr(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitMathExpr(this);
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
		enterRule(_localctx, 12, RULE_mathExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(77);
			mathTerm();
			setState(82);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__7 || _la==T__8) {
				{
				{
				setState(78);
				_la = _input.LA(1);
				if ( !(_la==T__7 || _la==T__8) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(79);
				mathTerm();
				}
				}
				setState(84);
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
			if ( listener instanceof figureListener ) ((figureListener)listener).enterMathTerm(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitMathTerm(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitMathTerm(this);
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
		enterRule(_localctx, 14, RULE_mathTerm);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(85);
			mathFactor();
			setState(90);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 7168L) != 0)) {
				{
				{
				setState(86);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 7168L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(87);
				mathFactor();
				}
				}
				setState(92);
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
        public TerminalNode NUMBER() { return getToken(figureParser.NUMBER, 0); }

        /**
         * Varname terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode VARNAME() { return getToken(figureParser.VARNAME, 0); }

        /**
         * Const terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode CONST() { return getToken(figureParser.CONST, 0); }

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
			if ( listener instanceof figureListener ) ((figureListener)listener).enterMathFactor(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitMathFactor(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitMathFactor(this);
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
		enterRule(_localctx, 16, RULE_mathFactor);
		try {
			setState(100);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMBER:
				enterOuterAlt(_localctx, 1);
				{
				setState(93);
				match(NUMBER);
				}
				break;
			case VARNAME:
				enterOuterAlt(_localctx, 2);
				{
				setState(94);
				match(VARNAME);
				}
				break;
			case CONST:
				enterOuterAlt(_localctx, 3);
				{
				setState(95);
				match(CONST);
				}
				break;
			case T__4:
				enterOuterAlt(_localctx, 4);
				{
				setState(96);
				match(T__4);
				setState(97);
				mathExpr();
				setState(98);
				match(T__6);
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
     * The type Constructor context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class ConstructorContext extends ParserRuleContext {
        /**
         * Args args context.
         *
         * @return the args context
         */
        public ArgsContext args() {
			return getRuleContext(ArgsContext.class,0);
		}

        /**
         * Instantiates a new Constructor context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public ConstructorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_constructor; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).enterConstructor(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitConstructor(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitConstructor(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Constructor constructor context.
     *
     * @return the constructor context
     * @throws RecognitionException the recognition exception
     */
    public final ConstructorContext constructor() throws RecognitionException {
		ConstructorContext _localctx = new ConstructorContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_constructor);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(102);
			match(T__4);
			setState(103);
			args();
			setState(104);
			match(T__6);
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
			if ( listener instanceof figureListener ) ((figureListener)listener).enterArgs(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitArgs(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitArgs(this);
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
		enterRule(_localctx, 20, RULE_args);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(106);
			arg();
			setState(111);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__5) {
				{
				{
				setState(107);
				match(T__5);
				setState(108);
				arg();
				}
				}
				setState(113);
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
         * Varname terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode VARNAME() { return getToken(figureParser.VARNAME, 0); }

        /**
         * Position position context.
         *
         * @return the position context
         */
        public PositionContext position() {
			return getRuleContext(PositionContext.class,0);
		}

        /**
         * String terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode STRING() { return getToken(figureParser.STRING, 0); }

        /**
         * Number terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode NUMBER() { return getToken(figureParser.NUMBER, 0); }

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
        public TerminalNode COLOR() { return getToken(figureParser.COLOR, 0); }

        /**
         * Boolean terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode BOOLEAN() { return getToken(figureParser.BOOLEAN, 0); }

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
			if ( listener instanceof figureListener ) ((figureListener)listener).enterArg(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitArg(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitArg(this);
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
		enterRule(_localctx, 22, RULE_arg);
		try {
			setState(121);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(114);
				match(VARNAME);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(115);
				position();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(116);
				match(STRING);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(117);
				match(NUMBER);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(118);
				mathExpr();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(119);
				match(COLOR);
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(120);
				match(BOOLEAN);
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
     * The type Commands context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class CommandsContext extends ParserRuleContext {
        /**
         * Command list.
         *
         * @return the list
         */
        public List<CommandContext> command() {
			return getRuleContexts(CommandContext.class);
		}

        /**
         * Command command context.
         *
         * @param i the
         * @return the command context
         */
        public CommandContext command(int i) {
			return getRuleContext(CommandContext.class,i);
		}

        /**
         * Block list.
         *
         * @return the list
         */
        public List<BlockContext> block() {
			return getRuleContexts(BlockContext.class);
		}

        /**
         * Block block context.
         *
         * @param i the
         * @return the block context
         */
        public BlockContext block(int i) {
			return getRuleContext(BlockContext.class,i);
		}

        /**
         * Instantiates a new Commands context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public CommandsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_commands; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).enterCommands(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitCommands(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitCommands(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Commands commands context.
     *
     * @return the commands context
     * @throws RecognitionException the recognition exception
     */
    public final CommandsContext commands() throws RecognitionException {
		CommandsContext _localctx = new CommandsContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_commands);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(127);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 19218432L) != 0)) {
				{
				setState(125);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case FNAME:
				case VARNAME:
					{
					setState(123);
					command();
					}
					break;
				case T__13:
				case T__15:
				case T__17:
					{
					setState(124);
					block();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(129);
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
     * The type Command context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class CommandContext extends ParserRuleContext {
        /**
         * Obj function call obj function call context.
         *
         * @return the obj function call context
         */
        public ObjFunctionCallContext objFunctionCall() {
			return getRuleContext(ObjFunctionCallContext.class,0);
		}

        /**
         * Dsl function dsl function context.
         *
         * @return the dsl function context
         */
        public DslFunctionContext dslFunction() {
			return getRuleContext(DslFunctionContext.class,0);
		}

        /**
         * Instantiates a new Command context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public CommandContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_command; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).enterCommand(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitCommand(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitCommand(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Command command context.
     *
     * @return the command context
     * @throws RecognitionException the recognition exception
     */
    public final CommandContext command() throws RecognitionException {
		CommandContext _localctx = new CommandContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_command);
		try {
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(132);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VARNAME:
				{
				setState(130);
				objFunctionCall();
				}
				break;
			case FNAME:
				{
				setState(131);
				dslFunction();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(134);
			match(T__2);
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
     * The type Obj function call context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class ObjFunctionCallContext extends ParserRuleContext {
        /**
         * Varname terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode VARNAME() { return getToken(figureParser.VARNAME, 0); }

        /**
         * Function call function call context.
         *
         * @return the function call context
         */
        public FunctionCallContext functionCall() {
			return getRuleContext(FunctionCallContext.class,0);
		}

        /**
         * Instantiates a new Obj function call context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public ObjFunctionCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_objFunctionCall; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).enterObjFunctionCall(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitObjFunctionCall(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitObjFunctionCall(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Obj function call obj function call context.
     *
     * @return the obj function call context
     * @throws RecognitionException the recognition exception
     */
    public final ObjFunctionCallContext objFunctionCall() throws RecognitionException {
		ObjFunctionCallContext _localctx = new ObjFunctionCallContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_objFunctionCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(136);
			match(VARNAME);
			setState(137);
			match(T__12);
			setState(138);
			functionCall();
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
     * The type Dsl function context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class DslFunctionContext extends ParserRuleContext {
        /**
         * Function call function call context.
         *
         * @return the function call context
         */
        public FunctionCallContext functionCall() {
			return getRuleContext(FunctionCallContext.class,0);
		}

        /**
         * Instantiates a new Dsl function context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public DslFunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_dslFunction; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).enterDslFunction(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitDslFunction(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitDslFunction(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Dsl function dsl function context.
     *
     * @return the dsl function context
     * @throws RecognitionException the recognition exception
     */
    public final DslFunctionContext dslFunction() throws RecognitionException {
		DslFunctionContext _localctx = new DslFunctionContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_dslFunction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(140);
			functionCall();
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
        public TerminalNode FNAME() { return getToken(figureParser.FNAME, 0); }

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
			if ( listener instanceof figureListener ) ((figureListener)listener).enterFunctionCall(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitFunctionCall(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitFunctionCall(this);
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
		enterRule(_localctx, 32, RULE_functionCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(142);
			match(FNAME);
			setState(147);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__4) {
				{
				setState(143);
				match(T__4);
				setState(144);
				args();
				setState(145);
				match(T__6);
				}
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
     * The type Block context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
        /**
         * Commands commands context.
         *
         * @return the commands context
         */
        public CommandsContext commands() {
			return getRuleContext(CommandsContext.class,0);
		}

        /**
         * Instantiates a new Block context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_block; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).enterBlock(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof figureListener ) ((figureListener)listener).exitBlock(this);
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
			if ( visitor instanceof figureVisitor ) return ((figureVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Block block context.
     *
     * @return the block context
     * @throws RecognitionException the recognition exception
     */
    public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_block);
		try {
			setState(161);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__13:
				enterOuterAlt(_localctx, 1);
				{
				setState(149);
				match(T__13);
				setState(150);
				commands();
				setState(151);
				match(T__14);
				}
				break;
			case T__15:
				enterOuterAlt(_localctx, 2);
				{
				setState(153);
				match(T__15);
				setState(154);
				commands();
				setState(155);
				match(T__16);
				}
				break;
			case T__17:
				enterOuterAlt(_localctx, 3);
				{
				setState(157);
				match(T__17);
				setState(158);
				commands();
				setState(159);
				match(T__18);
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
     * The constant _serializedATN.
     */
    public static final String _serializedATN =
		"\u0004\u0001\u001d\u00a4\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0004\u0001*\b\u0001\u000b"+
		"\u0001\f\u0001+\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0003\u0003:\b\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003"+
		"\u0004D\b\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0005\u0006Q\b\u0006\n\u0006\f\u0006T\t\u0006\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0005\u0007Y\b\u0007\n\u0007\f\u0007\\\t\u0007\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\be\b\b\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0005\nn\b\n\n\n\f"+
		"\nq\t\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0003\u000bz\b\u000b\u0001\f\u0001\f\u0005\f~\b\f\n"+
		"\f\f\f\u0081\t\f\u0001\r\u0001\r\u0003\r\u0085\b\r\u0001\r\u0001\r\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u0094"+
		"\b\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0003\u0011\u00a2\b\u0011\u0001\u0011\u0000\u0000\u0012\u0000\u0002"+
		"\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e"+
		" \"\u0000\u0002\u0001\u0000\b\t\u0001\u0000\n\f\u00ab\u0000$\u0001\u0000"+
		"\u0000\u0000\u0002\'\u0001\u0000\u0000\u0000\u0004/\u0001\u0000\u0000"+
		"\u0000\u00064\u0001\u0000\u0000\u0000\bC\u0001\u0000\u0000\u0000\nE\u0001"+
		"\u0000\u0000\u0000\fM\u0001\u0000\u0000\u0000\u000eU\u0001\u0000\u0000"+
		"\u0000\u0010d\u0001\u0000\u0000\u0000\u0012f\u0001\u0000\u0000\u0000\u0014"+
		"j\u0001\u0000\u0000\u0000\u0016y\u0001\u0000\u0000\u0000\u0018\u007f\u0001"+
		"\u0000\u0000\u0000\u001a\u0084\u0001\u0000\u0000\u0000\u001c\u0088\u0001"+
		"\u0000\u0000\u0000\u001e\u008c\u0001\u0000\u0000\u0000 \u008e\u0001\u0000"+
		"\u0000\u0000\"\u00a1\u0001\u0000\u0000\u0000$%\u0003\u0002\u0001\u0000"+
		"%&\u0005\u0000\u0000\u0001&\u0001\u0001\u0000\u0000\u0000\')\u0003\u0004"+
		"\u0002\u0000(*\u0003\u0006\u0003\u0000)(\u0001\u0000\u0000\u0000*+\u0001"+
		"\u0000\u0000\u0000+)\u0001\u0000\u0000\u0000+,\u0001\u0000\u0000\u0000"+
		",-\u0001\u0000\u0000\u0000-.\u0003\u0018\f\u0000.\u0003\u0001\u0000\u0000"+
		"\u0000/0\u0005\u0001\u0000\u000001\u0005\u0002\u0000\u000012\u0005\u001c"+
		"\u0000\u000023\u0005\u0003\u0000\u00003\u0005\u0001\u0000\u0000\u0000"+
		"45\u0005\u0014\u0000\u000059\u0005\u0018\u0000\u000067\u0005\u0004\u0000"+
		"\u00007:\u0003\b\u0004\u00008:\u0003\u0012\t\u000096\u0001\u0000\u0000"+
		"\u000098\u0001\u0000\u0000\u00009:\u0001\u0000\u0000\u0000:;\u0001\u0000"+
		"\u0000\u0000;<\u0005\u0003\u0000\u0000<\u0007\u0001\u0000\u0000\u0000"+
		"=D\u0005\u001a\u0000\u0000>D\u0005\u0019\u0000\u0000?D\u0003\n\u0005\u0000"+
		"@D\u0005\u0018\u0000\u0000AD\u0003\f\u0006\u0000BD\u0005\u001b\u0000\u0000"+
		"C=\u0001\u0000\u0000\u0000C>\u0001\u0000\u0000\u0000C?\u0001\u0000\u0000"+
		"\u0000C@\u0001\u0000\u0000\u0000CA\u0001\u0000\u0000\u0000CB\u0001\u0000"+
		"\u0000\u0000D\t\u0001\u0000\u0000\u0000EF\u0005\u0005\u0000\u0000FG\u0005"+
		"\u001a\u0000\u0000GH\u0005\u0006\u0000\u0000HI\u0005\u001a\u0000\u0000"+
		"IJ\u0005\u0006\u0000\u0000JK\u0005\u001a\u0000\u0000KL\u0005\u0007\u0000"+
		"\u0000L\u000b\u0001\u0000\u0000\u0000MR\u0003\u000e\u0007\u0000NO\u0007"+
		"\u0000\u0000\u0000OQ\u0003\u000e\u0007\u0000PN\u0001\u0000\u0000\u0000"+
		"QT\u0001\u0000\u0000\u0000RP\u0001\u0000\u0000\u0000RS\u0001\u0000\u0000"+
		"\u0000S\r\u0001\u0000\u0000\u0000TR\u0001\u0000\u0000\u0000UZ\u0003\u0010"+
		"\b\u0000VW\u0007\u0001\u0000\u0000WY\u0003\u0010\b\u0000XV\u0001\u0000"+
		"\u0000\u0000Y\\\u0001\u0000\u0000\u0000ZX\u0001\u0000\u0000\u0000Z[\u0001"+
		"\u0000\u0000\u0000[\u000f\u0001\u0000\u0000\u0000\\Z\u0001\u0000\u0000"+
		"\u0000]e\u0005\u001a\u0000\u0000^e\u0005\u0018\u0000\u0000_e\u0005\u0016"+
		"\u0000\u0000`a\u0005\u0005\u0000\u0000ab\u0003\f\u0006\u0000bc\u0005\u0007"+
		"\u0000\u0000ce\u0001\u0000\u0000\u0000d]\u0001\u0000\u0000\u0000d^\u0001"+
		"\u0000\u0000\u0000d_\u0001\u0000\u0000\u0000d`\u0001\u0000\u0000\u0000"+
		"e\u0011\u0001\u0000\u0000\u0000fg\u0005\u0005\u0000\u0000gh\u0003\u0014"+
		"\n\u0000hi\u0005\u0007\u0000\u0000i\u0013\u0001\u0000\u0000\u0000jo\u0003"+
		"\u0016\u000b\u0000kl\u0005\u0006\u0000\u0000ln\u0003\u0016\u000b\u0000"+
		"mk\u0001\u0000\u0000\u0000nq\u0001\u0000\u0000\u0000om\u0001\u0000\u0000"+
		"\u0000op\u0001\u0000\u0000\u0000p\u0015\u0001\u0000\u0000\u0000qo\u0001"+
		"\u0000\u0000\u0000rz\u0005\u0018\u0000\u0000sz\u0003\n\u0005\u0000tz\u0005"+
		"\u0019\u0000\u0000uz\u0005\u001a\u0000\u0000vz\u0003\f\u0006\u0000wz\u0005"+
		"\u0017\u0000\u0000xz\u0005\u001b\u0000\u0000yr\u0001\u0000\u0000\u0000"+
		"ys\u0001\u0000\u0000\u0000yt\u0001\u0000\u0000\u0000yu\u0001\u0000\u0000"+
		"\u0000yv\u0001\u0000\u0000\u0000yw\u0001\u0000\u0000\u0000yx\u0001\u0000"+
		"\u0000\u0000z\u0017\u0001\u0000\u0000\u0000{~\u0003\u001a\r\u0000|~\u0003"+
		"\"\u0011\u0000}{\u0001\u0000\u0000\u0000}|\u0001\u0000\u0000\u0000~\u0081"+
		"\u0001\u0000\u0000\u0000\u007f}\u0001\u0000\u0000\u0000\u007f\u0080\u0001"+
		"\u0000\u0000\u0000\u0080\u0019\u0001\u0000\u0000\u0000\u0081\u007f\u0001"+
		"\u0000\u0000\u0000\u0082\u0085\u0003\u001c\u000e\u0000\u0083\u0085\u0003"+
		"\u001e\u000f\u0000\u0084\u0082\u0001\u0000\u0000\u0000\u0084\u0083\u0001"+
		"\u0000\u0000\u0000\u0085\u0086\u0001\u0000\u0000\u0000\u0086\u0087\u0005"+
		"\u0003\u0000\u0000\u0087\u001b\u0001\u0000\u0000\u0000\u0088\u0089\u0005"+
		"\u0018\u0000\u0000\u0089\u008a\u0005\r\u0000\u0000\u008a\u008b\u0003 "+
		"\u0010\u0000\u008b\u001d\u0001\u0000\u0000\u0000\u008c\u008d\u0003 \u0010"+
		"\u0000\u008d\u001f\u0001\u0000\u0000\u0000\u008e\u0093\u0005\u0015\u0000"+
		"\u0000\u008f\u0090\u0005\u0005\u0000\u0000\u0090\u0091\u0003\u0014\n\u0000"+
		"\u0091\u0092\u0005\u0007\u0000\u0000\u0092\u0094\u0001\u0000\u0000\u0000"+
		"\u0093\u008f\u0001\u0000\u0000\u0000\u0093\u0094\u0001\u0000\u0000\u0000"+
		"\u0094!\u0001\u0000\u0000\u0000\u0095\u0096\u0005\u000e\u0000\u0000\u0096"+
		"\u0097\u0003\u0018\f\u0000\u0097\u0098\u0005\u000f\u0000\u0000\u0098\u00a2"+
		"\u0001\u0000\u0000\u0000\u0099\u009a\u0005\u0010\u0000\u0000\u009a\u009b"+
		"\u0003\u0018\f\u0000\u009b\u009c\u0005\u0011\u0000\u0000\u009c\u00a2\u0001"+
		"\u0000\u0000\u0000\u009d\u009e\u0005\u0012\u0000\u0000\u009e\u009f\u0003"+
		"\u0018\f\u0000\u009f\u00a0\u0005\u0013\u0000\u0000\u00a0\u00a2\u0001\u0000"+
		"\u0000\u0000\u00a1\u0095\u0001\u0000\u0000\u0000\u00a1\u0099\u0001\u0000"+
		"\u0000\u0000\u00a1\u009d\u0001\u0000\u0000\u0000\u00a2#\u0001\u0000\u0000"+
		"\u0000\r+9CRZdoy}\u007f\u0084\u0093\u00a1";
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