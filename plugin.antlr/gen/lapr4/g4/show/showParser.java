// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/show.g4 by ANTLR 4.13.2
package lapr4.g4.generated.show;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;

/**
 * The type Show parser.
 */
@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class showParser extends Parser {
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
     * The T __ 19.
     */
    T__19=20, /**
     * The T __ 20.
     */
    T__20=21, /**
     * The T __ 21.
     */
    T__21=22, /**
     * The T __ 22.
     */
    T__22=23, /**
     * The T __ 23.
     */
    T__23=24,
    /**
     * The T __ 24.
     */
    T__24=25, /**
     * The T __ 25.
     */
    T__25=26, /**
     * The T __ 26.
     */
    T__26=27, /**
     * The T __ 27.
     */
    T__27=28, /**
     * The T __ 28.
     */
    T__28=29, /**
     * The T __ 29.
     */
    T__29=30, /**
     * The T __ 30.
     */
    T__30=31,
    /**
     * The Type.
     */
    TYPE=32, /**
     * The Figure element type.
     */
    FIGURE_ELEMENT_TYPE=33, /**
     * The Figure type.
     */
    FIGURE_TYPE=34, /**
     * The Function name.
     */
    FUNCTION_NAME=35, /**
     * The Constant.
     */
    CONSTANT=36,
    /**
     * The Color.
     */
    COLOR=37, /**
     * The Identifier.
     */
    IDENTIFIER=38, /**
     * The String.
     */
    STRING=39, /**
     * The Positivenumber.
     */
    POSITIVENUMBER=40, /**
     * The Number.
     */
    NUMBER=41, /**
     * The Boolean.
     */
    BOOLEAN=42,
    /**
     * The Version.
     */
    VERSION=43, /**
     * The Ws.
     */
    WS=44;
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
     * The Rule show definitions.
     */
    RULE_showDefinitions = 3,
    /**
     * The Rule show definition.
     */
    RULE_showDefinition = 4, /**
     * The Rule variable declarations.
     */
    RULE_variableDeclarations = 5, /**
     * The Rule variable declaration.
     */
    RULE_variableDeclaration = 6,
    /**
     * The Rule value.
     */
    RULE_value = 7, /**
     * The Rule position.
     */
    RULE_position = 8, /**
     * The Rule math expr.
     */
    RULE_mathExpr = 9, /**
     * The Rule math term.
     */
    RULE_mathTerm = 10,
    /**
     * The Rule math factor.
     */
    RULE_mathFactor = 11, /**
     * The Rule constructor.
     */
    RULE_constructor = 12, /**
     * The Rule args.
     */
    RULE_args = 13, /**
     * The Rule arg.
     */
    RULE_arg = 14,
    /**
     * The Rule show block.
     */
    RULE_showBlock = 15, /**
     * The Rule show element.
     */
    RULE_showElement = 16, /**
     * The Rule figure block.
     */
    RULE_figureBlock = 17, /**
     * The Rule figure content.
     */
    RULE_figureContent = 18,
    /**
     * The Rule figure property.
     */
    RULE_figureProperty = 19, /**
     * The Rule figure element.
     */
    RULE_figureElement = 20, /**
     * The Rule transition block.
     */
    RULE_transitionBlock = 21,
    /**
     * The Rule transition content.
     */
    RULE_transitionContent = 22, /**
     * The Rule finish configuration.
     */
    RULE_finishConfiguration = 23, /**
     * The Rule commands.
     */
    RULE_commands = 24,
    /**
     * The Rule command.
     */
    RULE_command = 25, /**
     * The Rule object method.
     */
    RULE_objectMethod = 26, /**
     * The Rule function.
     */
    RULE_function = 27, /**
     * The Rule block.
     */
    RULE_block = 28;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "script", "version", "showDefinitions", "showDefinition", "variableDeclarations", 
			"variableDeclaration", "value", "position", "mathExpr", "mathTerm", "mathFactor", 
			"constructor", "args", "arg", "showBlock", "showElement", "figureBlock", 
			"figureContent", "figureProperty", "figureElement", "transitionBlock", 
			"transitionContent", "finishConfiguration", "commands", "command", "objectMethod", 
			"function", "block"
		};
	}

    /**
     * The constant ruleNames.
     */
    public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'DSL'", "'version'", "';'", "'ShowDescription'", "'ShowTime'", 
			"'Duration'", "'DroneCount'", "'ExclusivityContract'", "'='", "'('", 
			"','", "')'", "'+'", "'-'", "'*'", "'/'", "'%'", "'Show'", "'{'", "'}'", 
			"'Figure'", "'Type'", "'Transition'", "'FinishConfiguration'", "'.'", 
			"'before'", "'endbefore'", "'group'", "'endgroup'", "'after'", "'endafter'", 
			null, null, null, null, "'PI'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, "TYPE", "FIGURE_ELEMENT_TYPE", 
			"FIGURE_TYPE", "FUNCTION_NAME", "CONSTANT", "COLOR", "IDENTIFIER", "STRING", 
			"POSITIVENUMBER", "NUMBER", "BOOLEAN", "VERSION", "WS"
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
	public String getGrammarFileName() { return "show.g4"; }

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
     * Instantiates a new Show parser.
     *
     * @param input the input
     */
    public showParser(TokenStream input) {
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
        public TerminalNode EOF() { return getToken(showParser.EOF, 0); }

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
			if ( listener instanceof showListener ) ((showListener)listener).enterStart(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitStart(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitStart(this);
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
			setState(58);
			script();
			setState(59);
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
         * Show definitions show definitions context.
         *
         * @return the show definitions context
         */
        public ShowDefinitionsContext showDefinitions() {
			return getRuleContext(ShowDefinitionsContext.class,0);
		}

        /**
         * Variable declarations variable declarations context.
         *
         * @return the variable declarations context
         */
        public VariableDeclarationsContext variableDeclarations() {
			return getRuleContext(VariableDeclarationsContext.class,0);
		}

        /**
         * Show block show block context.
         *
         * @return the show block context
         */
        public ShowBlockContext showBlock() {
			return getRuleContext(ShowBlockContext.class,0);
		}

        /**
         * Finish configuration finish configuration context.
         *
         * @return the finish configuration context
         */
        public FinishConfigurationContext finishConfiguration() {
			return getRuleContext(FinishConfigurationContext.class,0);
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
			if ( listener instanceof showListener ) ((showListener)listener).enterScript(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitScript(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitScript(this);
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
			setState(61);
			version();
			setState(62);
			showDefinitions();
			setState(63);
			variableDeclarations();
			setState(64);
			showBlock();
			setState(66);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__23) {
				{
				setState(65);
				finishConfiguration();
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
     * The type Version context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class VersionContext extends ParserRuleContext {
        /**
         * Version terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode VERSION() { return getToken(showParser.VERSION, 0); }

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
			if ( listener instanceof showListener ) ((showListener)listener).enterVersion(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitVersion(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitVersion(this);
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
			setState(68);
			match(T__0);
			setState(69);
			match(T__1);
			setState(70);
			match(VERSION);
			setState(71);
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
     * The type Show definitions context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class ShowDefinitionsContext extends ParserRuleContext {
        /**
         * Show definition list.
         *
         * @return the list
         */
        public List<ShowDefinitionContext> showDefinition() {
			return getRuleContexts(ShowDefinitionContext.class);
		}

        /**
         * Show definition show definition context.
         *
         * @param i the
         * @return the show definition context
         */
        public ShowDefinitionContext showDefinition(int i) {
			return getRuleContext(ShowDefinitionContext.class,i);
		}

        /**
         * Instantiates a new Show definitions context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public ShowDefinitionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_showDefinitions; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterShowDefinitions(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitShowDefinitions(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitShowDefinitions(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Show definitions show definitions context.
     *
     * @return the show definitions context
     * @throws RecognitionException the recognition exception
     */
    public final ShowDefinitionsContext showDefinitions() throws RecognitionException {
		ShowDefinitionsContext _localctx = new ShowDefinitionsContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_showDefinitions);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(74); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(73);
				showDefinition();
				}
				}
				setState(76); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 496L) != 0) );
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
     * The type Show definition context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class ShowDefinitionContext extends ParserRuleContext {
        /**
         * String terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode STRING() { return getToken(showParser.STRING, 0); }

        /**
         * Positivenumber terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode POSITIVENUMBER() { return getToken(showParser.POSITIVENUMBER, 0); }

        /**
         * Instantiates a new Show definition context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public ShowDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_showDefinition; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterShowDefinition(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitShowDefinition(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitShowDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Show definition show definition context.
     *
     * @return the show definition context
     * @throws RecognitionException the recognition exception
     */
    public final ShowDefinitionContext showDefinition() throws RecognitionException {
		ShowDefinitionContext _localctx = new ShowDefinitionContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_showDefinition);
		try {
			setState(93);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__3:
				enterOuterAlt(_localctx, 1);
				{
				setState(78);
				match(T__3);
				setState(79);
				match(STRING);
				setState(80);
				match(T__2);
				}
				break;
			case T__4:
				enterOuterAlt(_localctx, 2);
				{
				setState(81);
				match(T__4);
				setState(82);
				match(STRING);
				setState(83);
				match(T__2);
				}
				break;
			case T__5:
				enterOuterAlt(_localctx, 3);
				{
				setState(84);
				match(T__5);
				setState(85);
				match(POSITIVENUMBER);
				setState(86);
				match(T__2);
				}
				break;
			case T__6:
				enterOuterAlt(_localctx, 4);
				{
				setState(87);
				match(T__6);
				setState(88);
				match(POSITIVENUMBER);
				setState(89);
				match(T__2);
				}
				break;
			case T__7:
				enterOuterAlt(_localctx, 5);
				{
				setState(90);
				match(T__7);
				setState(91);
				match(STRING);
				setState(92);
				match(T__2);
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
     * The type Variable declarations context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationsContext extends ParserRuleContext {
        /**
         * Variable declaration list.
         *
         * @return the list
         */
        public List<VariableDeclarationContext> variableDeclaration() {
			return getRuleContexts(VariableDeclarationContext.class);
		}

        /**
         * Variable declaration variable declaration context.
         *
         * @param i the
         * @return the variable declaration context
         */
        public VariableDeclarationContext variableDeclaration(int i) {
			return getRuleContext(VariableDeclarationContext.class,i);
		}

        /**
         * Instantiates a new Variable declarations context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public VariableDeclarationsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_variableDeclarations; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterVariableDeclarations(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitVariableDeclarations(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitVariableDeclarations(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Variable declarations variable declarations context.
     *
     * @return the variable declarations context
     * @throws RecognitionException the recognition exception
     */
    public final VariableDeclarationsContext variableDeclarations() throws RecognitionException {
		VariableDeclarationsContext _localctx = new VariableDeclarationsContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_variableDeclarations);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(96); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(95);
				variableDeclaration();
				}
				}
				setState(98); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==TYPE );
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
     * The type Variable declaration context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationContext extends ParserRuleContext {
        /**
         * Type terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode TYPE() { return getToken(showParser.TYPE, 0); }

        /**
         * Identifier terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode IDENTIFIER() { return getToken(showParser.IDENTIFIER, 0); }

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
         * Instantiates a new Variable declaration context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_variableDeclaration; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterVariableDeclaration(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitVariableDeclaration(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitVariableDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Variable declaration variable declaration context.
     *
     * @return the variable declaration context
     * @throws RecognitionException the recognition exception
     */
    public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_variableDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(100);
			match(TYPE);
			setState(101);
			match(IDENTIFIER);
			setState(105);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__8:
				{
				{
				setState(102);
				match(T__8);
				setState(103);
				value();
				}
				}
				break;
			case T__9:
				{
				setState(104);
				constructor();
				}
				break;
			case T__2:
				break;
			default:
				break;
			}
			setState(107);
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
         * Positivenumber terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode POSITIVENUMBER() { return getToken(showParser.POSITIVENUMBER, 0); }

        /**
         * Number terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode NUMBER() { return getToken(showParser.NUMBER, 0); }

        /**
         * String terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode STRING() { return getToken(showParser.STRING, 0); }

        /**
         * Position position context.
         *
         * @return the position context
         */
        public PositionContext position() {
			return getRuleContext(PositionContext.class,0);
		}

        /**
         * Identifier terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode IDENTIFIER() { return getToken(showParser.IDENTIFIER, 0); }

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
        public TerminalNode BOOLEAN() { return getToken(showParser.BOOLEAN, 0); }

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
			if ( listener instanceof showListener ) ((showListener)listener).enterValue(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitValue(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitValue(this);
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
		enterRule(_localctx, 14, RULE_value);
		try {
			setState(116);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(109);
				match(POSITIVENUMBER);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(110);
				match(NUMBER);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(111);
				match(STRING);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(112);
				position();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(113);
				match(IDENTIFIER);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(114);
				mathExpr();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(115);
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
         * Positivenumber list.
         *
         * @return the list
         */
        public List<TerminalNode> POSITIVENUMBER() { return getTokens(showParser.POSITIVENUMBER); }

        /**
         * Positivenumber terminal node.
         *
         * @param i the
         * @return the terminal node
         */
        public TerminalNode POSITIVENUMBER(int i) {
			return getToken(showParser.POSITIVENUMBER, i);
		}

        /**
         * Number list.
         *
         * @return the list
         */
        public List<TerminalNode> NUMBER() { return getTokens(showParser.NUMBER); }

        /**
         * Number terminal node.
         *
         * @param i the
         * @return the terminal node
         */
        public TerminalNode NUMBER(int i) {
			return getToken(showParser.NUMBER, i);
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
			if ( listener instanceof showListener ) ((showListener)listener).enterPosition(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitPosition(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitPosition(this);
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
		enterRule(_localctx, 16, RULE_position);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(118);
			match(T__9);
			setState(119);
			_la = _input.LA(1);
			if ( !(_la==POSITIVENUMBER || _la==NUMBER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(120);
			match(T__10);
			setState(121);
			_la = _input.LA(1);
			if ( !(_la==POSITIVENUMBER || _la==NUMBER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(122);
			match(T__10);
			setState(123);
			_la = _input.LA(1);
			if ( !(_la==POSITIVENUMBER || _la==NUMBER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(124);
			match(T__11);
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
			if ( listener instanceof showListener ) ((showListener)listener).enterMathExpr(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitMathExpr(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitMathExpr(this);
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
		enterRule(_localctx, 18, RULE_mathExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(126);
			mathTerm();
			setState(131);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__12 || _la==T__13) {
				{
				{
				setState(127);
				_la = _input.LA(1);
				if ( !(_la==T__12 || _la==T__13) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(128);
				mathTerm();
				}
				}
				setState(133);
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
			if ( listener instanceof showListener ) ((showListener)listener).enterMathTerm(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitMathTerm(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitMathTerm(this);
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
		enterRule(_localctx, 20, RULE_mathTerm);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(134);
			mathFactor();
			setState(139);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 229376L) != 0)) {
				{
				{
				setState(135);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 229376L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(136);
				mathFactor();
				}
				}
				setState(141);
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
         * Positivenumber terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode POSITIVENUMBER() { return getToken(showParser.POSITIVENUMBER, 0); }

        /**
         * Number terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode NUMBER() { return getToken(showParser.NUMBER, 0); }

        /**
         * Identifier terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode IDENTIFIER() { return getToken(showParser.IDENTIFIER, 0); }

        /**
         * Constant terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode CONSTANT() { return getToken(showParser.CONSTANT, 0); }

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
			if ( listener instanceof showListener ) ((showListener)listener).enterMathFactor(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitMathFactor(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitMathFactor(this);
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
		enterRule(_localctx, 22, RULE_mathFactor);
		try {
			setState(150);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case POSITIVENUMBER:
				enterOuterAlt(_localctx, 1);
				{
				setState(142);
				match(POSITIVENUMBER);
				}
				break;
			case NUMBER:
				enterOuterAlt(_localctx, 2);
				{
				setState(143);
				match(NUMBER);
				}
				break;
			case IDENTIFIER:
				enterOuterAlt(_localctx, 3);
				{
				setState(144);
				match(IDENTIFIER);
				}
				break;
			case CONSTANT:
				enterOuterAlt(_localctx, 4);
				{
				setState(145);
				match(CONSTANT);
				}
				break;
			case T__9:
				enterOuterAlt(_localctx, 5);
				{
				setState(146);
				match(T__9);
				setState(147);
				mathExpr();
				setState(148);
				match(T__11);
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
			if ( listener instanceof showListener ) ((showListener)listener).enterConstructor(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitConstructor(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitConstructor(this);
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
		enterRule(_localctx, 24, RULE_constructor);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(152);
			match(T__9);
			setState(153);
			args();
			setState(154);
			match(T__11);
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
			if ( listener instanceof showListener ) ((showListener)listener).enterArgs(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitArgs(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitArgs(this);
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
		enterRule(_localctx, 26, RULE_args);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(156);
			arg();
			setState(161);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__10) {
				{
				{
				setState(157);
				match(T__10);
				setState(158);
				arg();
				}
				}
				setState(163);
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
         * Identifier terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode IDENTIFIER() { return getToken(showParser.IDENTIFIER, 0); }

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
        public TerminalNode STRING() { return getToken(showParser.STRING, 0); }

        /**
         * Positivenumber terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode POSITIVENUMBER() { return getToken(showParser.POSITIVENUMBER, 0); }

        /**
         * Number terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode NUMBER() { return getToken(showParser.NUMBER, 0); }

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
        public TerminalNode COLOR() { return getToken(showParser.COLOR, 0); }

        /**
         * Boolean terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode BOOLEAN() { return getToken(showParser.BOOLEAN, 0); }

        /**
         * Value value context.
         *
         * @return the value context
         */
        public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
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
			if ( listener instanceof showListener ) ((showListener)listener).enterArg(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitArg(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitArg(this);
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
		enterRule(_localctx, 28, RULE_arg);
		try {
			setState(175);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(164);
				match(IDENTIFIER);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(165);
				position();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(166);
				match(STRING);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(167);
				match(POSITIVENUMBER);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(168);
				match(NUMBER);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(169);
				mathExpr();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(170);
				match(COLOR);
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(171);
				match(BOOLEAN);
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(172);
				match(IDENTIFIER);
				setState(173);
				match(T__8);
				setState(174);
				value();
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
     * The type Show block context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class ShowBlockContext extends ParserRuleContext {
        /**
         * Show element list.
         *
         * @return the list
         */
        public List<ShowElementContext> showElement() {
			return getRuleContexts(ShowElementContext.class);
		}

        /**
         * Show element show element context.
         *
         * @param i the
         * @return the show element context
         */
        public ShowElementContext showElement(int i) {
			return getRuleContext(ShowElementContext.class,i);
		}

        /**
         * Instantiates a new Show block context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public ShowBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_showBlock; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterShowBlock(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitShowBlock(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitShowBlock(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Show block show block context.
     *
     * @return the show block context
     * @throws RecognitionException the recognition exception
     */
    public final ShowBlockContext showBlock() throws RecognitionException {
		ShowBlockContext _localctx = new ShowBlockContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_showBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(177);
			match(T__17);
			setState(178);
			match(T__18);
			setState(182);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__20 || _la==T__22) {
				{
				{
				setState(179);
				showElement();
				}
				}
				setState(184);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(185);
			match(T__19);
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
     * The type Show element context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class ShowElementContext extends ParserRuleContext {
        /**
         * Figure block figure block context.
         *
         * @return the figure block context
         */
        public FigureBlockContext figureBlock() {
			return getRuleContext(FigureBlockContext.class,0);
		}

        /**
         * Transition block transition block context.
         *
         * @return the transition block context
         */
        public TransitionBlockContext transitionBlock() {
			return getRuleContext(TransitionBlockContext.class,0);
		}

        /**
         * Instantiates a new Show element context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public ShowElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_showElement; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterShowElement(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitShowElement(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitShowElement(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Show element show element context.
     *
     * @return the show element context
     * @throws RecognitionException the recognition exception
     */
    public final ShowElementContext showElement() throws RecognitionException {
		ShowElementContext _localctx = new ShowElementContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_showElement);
		try {
			setState(189);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__20:
				enterOuterAlt(_localctx, 1);
				{
				setState(187);
				figureBlock();
				}
				break;
			case T__22:
				enterOuterAlt(_localctx, 2);
				{
				setState(188);
				transitionBlock();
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
     * The type Figure block context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class FigureBlockContext extends ParserRuleContext {
        /**
         * String terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode STRING() { return getToken(showParser.STRING, 0); }

        /**
         * Figure content figure content context.
         *
         * @return the figure content context
         */
        public FigureContentContext figureContent() {
			return getRuleContext(FigureContentContext.class,0);
		}

        /**
         * Instantiates a new Figure block context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public FigureBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_figureBlock; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterFigureBlock(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitFigureBlock(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitFigureBlock(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Figure block figure block context.
     *
     * @return the figure block context
     * @throws RecognitionException the recognition exception
     */
    public final FigureBlockContext figureBlock() throws RecognitionException {
		FigureBlockContext _localctx = new FigureBlockContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_figureBlock);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(191);
			match(T__20);
			setState(192);
			match(STRING);
			setState(193);
			match(T__18);
			setState(194);
			figureContent();
			setState(195);
			match(T__19);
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
     * The type Figure content context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class FigureContentContext extends ParserRuleContext {
        /**
         * Figure property list.
         *
         * @return the list
         */
        public List<FigurePropertyContext> figureProperty() {
			return getRuleContexts(FigurePropertyContext.class);
		}

        /**
         * Figure property figure property context.
         *
         * @param i the
         * @return the figure property context
         */
        public FigurePropertyContext figureProperty(int i) {
			return getRuleContext(FigurePropertyContext.class,i);
		}

        /**
         * Figure element list.
         *
         * @return the list
         */
        public List<FigureElementContext> figureElement() {
			return getRuleContexts(FigureElementContext.class);
		}

        /**
         * Figure element figure element context.
         *
         * @param i the
         * @return the figure element context
         */
        public FigureElementContext figureElement(int i) {
			return getRuleContext(FigureElementContext.class,i);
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
         * Instantiates a new Figure content context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public FigureContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_figureContent; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterFigureContent(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitFigureContent(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitFigureContent(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Figure content figure content context.
     *
     * @return the figure content context
     * @throws RecognitionException the recognition exception
     */
    public final FigureContentContext figureContent() throws RecognitionException {
		FigureContentContext _localctx = new FigureContentContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_figureContent);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(200);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__5 || _la==T__21) {
				{
				{
				setState(197);
				figureProperty();
				}
				}
				setState(202);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(206);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==FIGURE_ELEMENT_TYPE) {
				{
				{
				setState(203);
				figureElement();
				}
				}
				setState(208);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(213);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 310646931456L) != 0)) {
				{
				setState(211);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T__25:
				case T__27:
				case T__29:
					{
					setState(209);
					block();
					}
					break;
				case FUNCTION_NAME:
				case IDENTIFIER:
					{
					setState(210);
					command();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(215);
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
     * The type Figure property context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class FigurePropertyContext extends ParserRuleContext {
        /**
         * Positivenumber terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode POSITIVENUMBER() { return getToken(showParser.POSITIVENUMBER, 0); }

        /**
         * Figure type terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode FIGURE_TYPE() { return getToken(showParser.FIGURE_TYPE, 0); }

        /**
         * Instantiates a new Figure property context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public FigurePropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_figureProperty; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterFigureProperty(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitFigureProperty(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitFigureProperty(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Figure property figure property context.
     *
     * @return the figure property context
     * @throws RecognitionException the recognition exception
     */
    public final FigurePropertyContext figureProperty() throws RecognitionException {
		FigurePropertyContext _localctx = new FigurePropertyContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_figureProperty);
		try {
			setState(222);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__5:
				enterOuterAlt(_localctx, 1);
				{
				setState(216);
				match(T__5);
				setState(217);
				match(POSITIVENUMBER);
				setState(218);
				match(T__2);
				}
				break;
			case T__21:
				enterOuterAlt(_localctx, 2);
				{
				setState(219);
				match(T__21);
				setState(220);
				match(FIGURE_TYPE);
				setState(221);
				match(T__2);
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
     * The type Figure element context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class FigureElementContext extends ParserRuleContext {
        /**
         * Figure element type terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode FIGURE_ELEMENT_TYPE() { return getToken(showParser.FIGURE_ELEMENT_TYPE, 0); }

        /**
         * Identifier terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode IDENTIFIER() { return getToken(showParser.IDENTIFIER, 0); }

        /**
         * Constructor constructor context.
         *
         * @return the constructor context
         */
        public ConstructorContext constructor() {
			return getRuleContext(ConstructorContext.class,0);
		}

        /**
         * Instantiates a new Figure element context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public FigureElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_figureElement; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterFigureElement(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitFigureElement(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitFigureElement(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Figure element figure element context.
     *
     * @return the figure element context
     * @throws RecognitionException the recognition exception
     */
    public final FigureElementContext figureElement() throws RecognitionException {
		FigureElementContext _localctx = new FigureElementContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_figureElement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(224);
			match(FIGURE_ELEMENT_TYPE);
			setState(225);
			match(IDENTIFIER);
			setState(226);
			constructor();
			setState(227);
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
     * The type Transition block context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class TransitionBlockContext extends ParserRuleContext {
        /**
         * Transition content transition content context.
         *
         * @return the transition content context
         */
        public TransitionContentContext transitionContent() {
			return getRuleContext(TransitionContentContext.class,0);
		}

        /**
         * Instantiates a new Transition block context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public TransitionBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_transitionBlock; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterTransitionBlock(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitTransitionBlock(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitTransitionBlock(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Transition block transition block context.
     *
     * @return the transition block context
     * @throws RecognitionException the recognition exception
     */
    public final TransitionBlockContext transitionBlock() throws RecognitionException {
		TransitionBlockContext _localctx = new TransitionBlockContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_transitionBlock);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(229);
			match(T__22);
			setState(230);
			match(T__18);
			setState(231);
			transitionContent();
			setState(232);
			match(T__19);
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
     * The type Transition content context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class TransitionContentContext extends ParserRuleContext {
        /**
         * Positivenumber terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode POSITIVENUMBER() { return getToken(showParser.POSITIVENUMBER, 0); }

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
         * Instantiates a new Transition content context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public TransitionContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_transitionContent; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterTransitionContent(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitTransitionContent(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitTransitionContent(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Transition content transition content context.
     *
     * @return the transition content context
     * @throws RecognitionException the recognition exception
     */
    public final TransitionContentContext transitionContent() throws RecognitionException {
		TransitionContentContext _localctx = new TransitionContentContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_transitionContent);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(237);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__5) {
				{
				setState(234);
				match(T__5);
				setState(235);
				match(POSITIVENUMBER);
				setState(236);
				match(T__2);
				}
			}

			setState(243);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 310646931456L) != 0)) {
				{
				setState(241);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T__25:
				case T__27:
				case T__29:
					{
					setState(239);
					block();
					}
					break;
				case FUNCTION_NAME:
				case IDENTIFIER:
					{
					setState(240);
					command();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(245);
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
     * The type Finish configuration context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class FinishConfigurationContext extends ParserRuleContext {
        /**
         * Commands commands context.
         *
         * @return the commands context
         */
        public CommandsContext commands() {
			return getRuleContext(CommandsContext.class,0);
		}

        /**
         * Instantiates a new Finish configuration context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public FinishConfigurationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_finishConfiguration; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterFinishConfiguration(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitFinishConfiguration(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitFinishConfiguration(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Finish configuration finish configuration context.
     *
     * @return the finish configuration context
     * @throws RecognitionException the recognition exception
     */
    public final FinishConfigurationContext finishConfiguration() throws RecognitionException {
		FinishConfigurationContext _localctx = new FinishConfigurationContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_finishConfiguration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(246);
			match(T__23);
			setState(247);
			match(T__18);
			setState(248);
			commands();
			setState(249);
			match(T__19);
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
			if ( listener instanceof showListener ) ((showListener)listener).enterCommands(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitCommands(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitCommands(this);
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
		enterRule(_localctx, 48, RULE_commands);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(255);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 310646931456L) != 0)) {
				{
				setState(253);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case FUNCTION_NAME:
				case IDENTIFIER:
					{
					setState(251);
					command();
					}
					break;
				case T__25:
				case T__27:
				case T__29:
					{
					setState(252);
					block();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(257);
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
         * Object method object method context.
         *
         * @return the object method context
         */
        public ObjectMethodContext objectMethod() {
			return getRuleContext(ObjectMethodContext.class,0);
		}

        /**
         * Function function context.
         *
         * @return the function context
         */
        public FunctionContext function() {
			return getRuleContext(FunctionContext.class,0);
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
			if ( listener instanceof showListener ) ((showListener)listener).enterCommand(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitCommand(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitCommand(this);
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
		enterRule(_localctx, 50, RULE_command);
		try {
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(260);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				{
				setState(258);
				objectMethod();
				}
				break;
			case FUNCTION_NAME:
				{
				setState(259);
				function();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(262);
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
     * The type Object method context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class ObjectMethodContext extends ParserRuleContext {
        /**
         * Identifier terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode IDENTIFIER() { return getToken(showParser.IDENTIFIER, 0); }

        /**
         * Function function context.
         *
         * @return the function context
         */
        public FunctionContext function() {
			return getRuleContext(FunctionContext.class,0);
		}

        /**
         * Instantiates a new Object method context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public ObjectMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_objectMethod; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterObjectMethod(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitObjectMethod(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitObjectMethod(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Object method object method context.
     *
     * @return the object method context
     * @throws RecognitionException the recognition exception
     */
    public final ObjectMethodContext objectMethod() throws RecognitionException {
		ObjectMethodContext _localctx = new ObjectMethodContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_objectMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(264);
			match(IDENTIFIER);
			setState(265);
			match(T__24);
			setState(266);
			function();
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
     * The type Function context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class FunctionContext extends ParserRuleContext {
        /**
         * Function name terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode FUNCTION_NAME() { return getToken(showParser.FUNCTION_NAME, 0); }

        /**
         * Args args context.
         *
         * @return the args context
         */
        public ArgsContext args() {
			return getRuleContext(ArgsContext.class,0);
		}

        /**
         * Instantiates a new Function context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public FunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_function; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).enterFunction(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitFunction(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitFunction(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Function function context.
     *
     * @return the function context
     * @throws RecognitionException the recognition exception
     */
    public final FunctionContext function() throws RecognitionException {
		FunctionContext _localctx = new FunctionContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_function);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(268);
			match(FUNCTION_NAME);
			setState(273);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__9) {
				{
				setState(269);
				match(T__9);
				setState(270);
				args();
				setState(271);
				match(T__11);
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
			if ( listener instanceof showListener ) ((showListener)listener).enterBlock(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof showListener ) ((showListener)listener).exitBlock(this);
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
			if ( visitor instanceof showVisitor ) return ((showVisitor<? extends T>)visitor).visitBlock(this);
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
		enterRule(_localctx, 56, RULE_block);
		try {
			setState(287);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__25:
				enterOuterAlt(_localctx, 1);
				{
				setState(275);
				match(T__25);
				setState(276);
				commands();
				setState(277);
				match(T__26);
				}
				break;
			case T__27:
				enterOuterAlt(_localctx, 2);
				{
				setState(279);
				match(T__27);
				setState(280);
				commands();
				setState(281);
				match(T__28);
				}
				break;
			case T__29:
				enterOuterAlt(_localctx, 3);
				{
				setState(283);
				match(T__29);
				setState(284);
				commands();
				setState(285);
				match(T__30);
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
		"\u0004\u0001,\u0122\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001C\b\u0001"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003"+
		"\u0004\u0003K\b\u0003\u000b\u0003\f\u0003L\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0003\u0004^\b\u0004\u0001\u0005\u0004\u0005a\b\u0005\u000b\u0005"+
		"\f\u0005b\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0003\u0006j\b\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007"+
		"u\b\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\t\u0001\t\u0001\t\u0005\t\u0082\b\t\n\t\f\t\u0085\t\t\u0001\n"+
		"\u0001\n\u0001\n\u0005\n\u008a\b\n\n\n\f\n\u008d\t\n\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0003\u000b\u0097\b\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\r\u0001\r\u0001\r\u0005\r\u00a0\b\r\n\r\f\r\u00a3\t\r\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00b0\b\u000e\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0005\u000f\u00b5\b\u000f\n\u000f\f\u000f"+
		"\u00b8\t\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0003\u0010"+
		"\u00be\b\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0012\u0005\u0012\u00c7\b\u0012\n\u0012\f\u0012\u00ca"+
		"\t\u0012\u0001\u0012\u0005\u0012\u00cd\b\u0012\n\u0012\f\u0012\u00d0\t"+
		"\u0012\u0001\u0012\u0001\u0012\u0005\u0012\u00d4\b\u0012\n\u0012\f\u0012"+
		"\u00d7\t\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0003\u0013\u00df\b\u0013\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0003\u0016\u00ee\b\u0016"+
		"\u0001\u0016\u0001\u0016\u0005\u0016\u00f2\b\u0016\n\u0016\f\u0016\u00f5"+
		"\t\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0018\u0001\u0018\u0005\u0018\u00fe\b\u0018\n\u0018\f\u0018\u0101\t\u0018"+
		"\u0001\u0019\u0001\u0019\u0003\u0019\u0105\b\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001b\u0001\u001b"+
		"\u0001\u001b\u0001\u001b\u0001\u001b\u0003\u001b\u0112\b\u001b\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0003\u001c"+
		"\u0120\b\u001c\u0001\u001c\u0000\u0000\u001d\u0000\u0002\u0004\u0006\b"+
		"\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02"+
		"468\u0000\u0003\u0001\u0000()\u0001\u0000\r\u000e\u0001\u0000\u000f\u0011"+
		"\u0132\u0000:\u0001\u0000\u0000\u0000\u0002=\u0001\u0000\u0000\u0000\u0004"+
		"D\u0001\u0000\u0000\u0000\u0006J\u0001\u0000\u0000\u0000\b]\u0001\u0000"+
		"\u0000\u0000\n`\u0001\u0000\u0000\u0000\fd\u0001\u0000\u0000\u0000\u000e"+
		"t\u0001\u0000\u0000\u0000\u0010v\u0001\u0000\u0000\u0000\u0012~\u0001"+
		"\u0000\u0000\u0000\u0014\u0086\u0001\u0000\u0000\u0000\u0016\u0096\u0001"+
		"\u0000\u0000\u0000\u0018\u0098\u0001\u0000\u0000\u0000\u001a\u009c\u0001"+
		"\u0000\u0000\u0000\u001c\u00af\u0001\u0000\u0000\u0000\u001e\u00b1\u0001"+
		"\u0000\u0000\u0000 \u00bd\u0001\u0000\u0000\u0000\"\u00bf\u0001\u0000"+
		"\u0000\u0000$\u00c8\u0001\u0000\u0000\u0000&\u00de\u0001\u0000\u0000\u0000"+
		"(\u00e0\u0001\u0000\u0000\u0000*\u00e5\u0001\u0000\u0000\u0000,\u00ed"+
		"\u0001\u0000\u0000\u0000.\u00f6\u0001\u0000\u0000\u00000\u00ff\u0001\u0000"+
		"\u0000\u00002\u0104\u0001\u0000\u0000\u00004\u0108\u0001\u0000\u0000\u0000"+
		"6\u010c\u0001\u0000\u0000\u00008\u011f\u0001\u0000\u0000\u0000:;\u0003"+
		"\u0002\u0001\u0000;<\u0005\u0000\u0000\u0001<\u0001\u0001\u0000\u0000"+
		"\u0000=>\u0003\u0004\u0002\u0000>?\u0003\u0006\u0003\u0000?@\u0003\n\u0005"+
		"\u0000@B\u0003\u001e\u000f\u0000AC\u0003.\u0017\u0000BA\u0001\u0000\u0000"+
		"\u0000BC\u0001\u0000\u0000\u0000C\u0003\u0001\u0000\u0000\u0000DE\u0005"+
		"\u0001\u0000\u0000EF\u0005\u0002\u0000\u0000FG\u0005+\u0000\u0000GH\u0005"+
		"\u0003\u0000\u0000H\u0005\u0001\u0000\u0000\u0000IK\u0003\b\u0004\u0000"+
		"JI\u0001\u0000\u0000\u0000KL\u0001\u0000\u0000\u0000LJ\u0001\u0000\u0000"+
		"\u0000LM\u0001\u0000\u0000\u0000M\u0007\u0001\u0000\u0000\u0000NO\u0005"+
		"\u0004\u0000\u0000OP\u0005\'\u0000\u0000P^\u0005\u0003\u0000\u0000QR\u0005"+
		"\u0005\u0000\u0000RS\u0005\'\u0000\u0000S^\u0005\u0003\u0000\u0000TU\u0005"+
		"\u0006\u0000\u0000UV\u0005(\u0000\u0000V^\u0005\u0003\u0000\u0000WX\u0005"+
		"\u0007\u0000\u0000XY\u0005(\u0000\u0000Y^\u0005\u0003\u0000\u0000Z[\u0005"+
		"\b\u0000\u0000[\\\u0005\'\u0000\u0000\\^\u0005\u0003\u0000\u0000]N\u0001"+
		"\u0000\u0000\u0000]Q\u0001\u0000\u0000\u0000]T\u0001\u0000\u0000\u0000"+
		"]W\u0001\u0000\u0000\u0000]Z\u0001\u0000\u0000\u0000^\t\u0001\u0000\u0000"+
		"\u0000_a\u0003\f\u0006\u0000`_\u0001\u0000\u0000\u0000ab\u0001\u0000\u0000"+
		"\u0000b`\u0001\u0000\u0000\u0000bc\u0001\u0000\u0000\u0000c\u000b\u0001"+
		"\u0000\u0000\u0000de\u0005 \u0000\u0000ei\u0005&\u0000\u0000fg\u0005\t"+
		"\u0000\u0000gj\u0003\u000e\u0007\u0000hj\u0003\u0018\f\u0000if\u0001\u0000"+
		"\u0000\u0000ih\u0001\u0000\u0000\u0000ij\u0001\u0000\u0000\u0000jk\u0001"+
		"\u0000\u0000\u0000kl\u0005\u0003\u0000\u0000l\r\u0001\u0000\u0000\u0000"+
		"mu\u0005(\u0000\u0000nu\u0005)\u0000\u0000ou\u0005\'\u0000\u0000pu\u0003"+
		"\u0010\b\u0000qu\u0005&\u0000\u0000ru\u0003\u0012\t\u0000su\u0005*\u0000"+
		"\u0000tm\u0001\u0000\u0000\u0000tn\u0001\u0000\u0000\u0000to\u0001\u0000"+
		"\u0000\u0000tp\u0001\u0000\u0000\u0000tq\u0001\u0000\u0000\u0000tr\u0001"+
		"\u0000\u0000\u0000ts\u0001\u0000\u0000\u0000u\u000f\u0001\u0000\u0000"+
		"\u0000vw\u0005\n\u0000\u0000wx\u0007\u0000\u0000\u0000xy\u0005\u000b\u0000"+
		"\u0000yz\u0007\u0000\u0000\u0000z{\u0005\u000b\u0000\u0000{|\u0007\u0000"+
		"\u0000\u0000|}\u0005\f\u0000\u0000}\u0011\u0001\u0000\u0000\u0000~\u0083"+
		"\u0003\u0014\n\u0000\u007f\u0080\u0007\u0001\u0000\u0000\u0080\u0082\u0003"+
		"\u0014\n\u0000\u0081\u007f\u0001\u0000\u0000\u0000\u0082\u0085\u0001\u0000"+
		"\u0000\u0000\u0083\u0081\u0001\u0000\u0000\u0000\u0083\u0084\u0001\u0000"+
		"\u0000\u0000\u0084\u0013\u0001\u0000\u0000\u0000\u0085\u0083\u0001\u0000"+
		"\u0000\u0000\u0086\u008b\u0003\u0016\u000b\u0000\u0087\u0088\u0007\u0002"+
		"\u0000\u0000\u0088\u008a\u0003\u0016\u000b\u0000\u0089\u0087\u0001\u0000"+
		"\u0000\u0000\u008a\u008d\u0001\u0000\u0000\u0000\u008b\u0089\u0001\u0000"+
		"\u0000\u0000\u008b\u008c\u0001\u0000\u0000\u0000\u008c\u0015\u0001\u0000"+
		"\u0000\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008e\u0097\u0005(\u0000"+
		"\u0000\u008f\u0097\u0005)\u0000\u0000\u0090\u0097\u0005&\u0000\u0000\u0091"+
		"\u0097\u0005$\u0000\u0000\u0092\u0093\u0005\n\u0000\u0000\u0093\u0094"+
		"\u0003\u0012\t\u0000\u0094\u0095\u0005\f\u0000\u0000\u0095\u0097\u0001"+
		"\u0000\u0000\u0000\u0096\u008e\u0001\u0000\u0000\u0000\u0096\u008f\u0001"+
		"\u0000\u0000\u0000\u0096\u0090\u0001\u0000\u0000\u0000\u0096\u0091\u0001"+
		"\u0000\u0000\u0000\u0096\u0092\u0001\u0000\u0000\u0000\u0097\u0017\u0001"+
		"\u0000\u0000\u0000\u0098\u0099\u0005\n\u0000\u0000\u0099\u009a\u0003\u001a"+
		"\r\u0000\u009a\u009b\u0005\f\u0000\u0000\u009b\u0019\u0001\u0000\u0000"+
		"\u0000\u009c\u00a1\u0003\u001c\u000e\u0000\u009d\u009e\u0005\u000b\u0000"+
		"\u0000\u009e\u00a0\u0003\u001c\u000e\u0000\u009f\u009d\u0001\u0000\u0000"+
		"\u0000\u00a0\u00a3\u0001\u0000\u0000\u0000\u00a1\u009f\u0001\u0000\u0000"+
		"\u0000\u00a1\u00a2\u0001\u0000\u0000\u0000\u00a2\u001b\u0001\u0000\u0000"+
		"\u0000\u00a3\u00a1\u0001\u0000\u0000\u0000\u00a4\u00b0\u0005&\u0000\u0000"+
		"\u00a5\u00b0\u0003\u0010\b\u0000\u00a6\u00b0\u0005\'\u0000\u0000\u00a7"+
		"\u00b0\u0005(\u0000\u0000\u00a8\u00b0\u0005)\u0000\u0000\u00a9\u00b0\u0003"+
		"\u0012\t\u0000\u00aa\u00b0\u0005%\u0000\u0000\u00ab\u00b0\u0005*\u0000"+
		"\u0000\u00ac\u00ad\u0005&\u0000\u0000\u00ad\u00ae\u0005\t\u0000\u0000"+
		"\u00ae\u00b0\u0003\u000e\u0007\u0000\u00af\u00a4\u0001\u0000\u0000\u0000"+
		"\u00af\u00a5\u0001\u0000\u0000\u0000\u00af\u00a6\u0001\u0000\u0000\u0000"+
		"\u00af\u00a7\u0001\u0000\u0000\u0000\u00af\u00a8\u0001\u0000\u0000\u0000"+
		"\u00af\u00a9\u0001\u0000\u0000\u0000\u00af\u00aa\u0001\u0000\u0000\u0000"+
		"\u00af\u00ab\u0001\u0000\u0000\u0000\u00af\u00ac\u0001\u0000\u0000\u0000"+
		"\u00b0\u001d\u0001\u0000\u0000\u0000\u00b1\u00b2\u0005\u0012\u0000\u0000"+
		"\u00b2\u00b6\u0005\u0013\u0000\u0000\u00b3\u00b5\u0003 \u0010\u0000\u00b4"+
		"\u00b3\u0001\u0000\u0000\u0000\u00b5\u00b8\u0001\u0000\u0000\u0000\u00b6"+
		"\u00b4\u0001\u0000\u0000\u0000\u00b6\u00b7\u0001\u0000\u0000\u0000\u00b7"+
		"\u00b9\u0001\u0000\u0000\u0000\u00b8\u00b6\u0001\u0000\u0000\u0000\u00b9"+
		"\u00ba\u0005\u0014\u0000\u0000\u00ba\u001f\u0001\u0000\u0000\u0000\u00bb"+
		"\u00be\u0003\"\u0011\u0000\u00bc\u00be\u0003*\u0015\u0000\u00bd\u00bb"+
		"\u0001\u0000\u0000\u0000\u00bd\u00bc\u0001\u0000\u0000\u0000\u00be!\u0001"+
		"\u0000\u0000\u0000\u00bf\u00c0\u0005\u0015\u0000\u0000\u00c0\u00c1\u0005"+
		"\'\u0000\u0000\u00c1\u00c2\u0005\u0013\u0000\u0000\u00c2\u00c3\u0003$"+
		"\u0012\u0000\u00c3\u00c4\u0005\u0014\u0000\u0000\u00c4#\u0001\u0000\u0000"+
		"\u0000\u00c5\u00c7\u0003&\u0013\u0000\u00c6\u00c5\u0001\u0000\u0000\u0000"+
		"\u00c7\u00ca\u0001\u0000\u0000\u0000\u00c8\u00c6\u0001\u0000\u0000\u0000"+
		"\u00c8\u00c9\u0001\u0000\u0000\u0000\u00c9\u00ce\u0001\u0000\u0000\u0000"+
		"\u00ca\u00c8\u0001\u0000\u0000\u0000\u00cb\u00cd\u0003(\u0014\u0000\u00cc"+
		"\u00cb\u0001\u0000\u0000\u0000\u00cd\u00d0\u0001\u0000\u0000\u0000\u00ce"+
		"\u00cc\u0001\u0000\u0000\u0000\u00ce\u00cf\u0001\u0000\u0000\u0000\u00cf"+
		"\u00d5\u0001\u0000\u0000\u0000\u00d0\u00ce\u0001\u0000\u0000\u0000\u00d1"+
		"\u00d4\u00038\u001c\u0000\u00d2\u00d4\u00032\u0019\u0000\u00d3\u00d1\u0001"+
		"\u0000\u0000\u0000\u00d3\u00d2\u0001\u0000\u0000\u0000\u00d4\u00d7\u0001"+
		"\u0000\u0000\u0000\u00d5\u00d3\u0001\u0000\u0000\u0000\u00d5\u00d6\u0001"+
		"\u0000\u0000\u0000\u00d6%\u0001\u0000\u0000\u0000\u00d7\u00d5\u0001\u0000"+
		"\u0000\u0000\u00d8\u00d9\u0005\u0006\u0000\u0000\u00d9\u00da\u0005(\u0000"+
		"\u0000\u00da\u00df\u0005\u0003\u0000\u0000\u00db\u00dc\u0005\u0016\u0000"+
		"\u0000\u00dc\u00dd\u0005\"\u0000\u0000\u00dd\u00df\u0005\u0003\u0000\u0000"+
		"\u00de\u00d8\u0001\u0000\u0000\u0000\u00de\u00db\u0001\u0000\u0000\u0000"+
		"\u00df\'\u0001\u0000\u0000\u0000\u00e0\u00e1\u0005!\u0000\u0000\u00e1"+
		"\u00e2\u0005&\u0000\u0000\u00e2\u00e3\u0003\u0018\f\u0000\u00e3\u00e4"+
		"\u0005\u0003\u0000\u0000\u00e4)\u0001\u0000\u0000\u0000\u00e5\u00e6\u0005"+
		"\u0017\u0000\u0000\u00e6\u00e7\u0005\u0013\u0000\u0000\u00e7\u00e8\u0003"+
		",\u0016\u0000\u00e8\u00e9\u0005\u0014\u0000\u0000\u00e9+\u0001\u0000\u0000"+
		"\u0000\u00ea\u00eb\u0005\u0006\u0000\u0000\u00eb\u00ec\u0005(\u0000\u0000"+
		"\u00ec\u00ee\u0005\u0003\u0000\u0000\u00ed\u00ea\u0001\u0000\u0000\u0000"+
		"\u00ed\u00ee\u0001\u0000\u0000\u0000\u00ee\u00f3\u0001\u0000\u0000\u0000"+
		"\u00ef\u00f2\u00038\u001c\u0000\u00f0\u00f2\u00032\u0019\u0000\u00f1\u00ef"+
		"\u0001\u0000\u0000\u0000\u00f1\u00f0\u0001\u0000\u0000\u0000\u00f2\u00f5"+
		"\u0001\u0000\u0000\u0000\u00f3\u00f1\u0001\u0000\u0000\u0000\u00f3\u00f4"+
		"\u0001\u0000\u0000\u0000\u00f4-\u0001\u0000\u0000\u0000\u00f5\u00f3\u0001"+
		"\u0000\u0000\u0000\u00f6\u00f7\u0005\u0018\u0000\u0000\u00f7\u00f8\u0005"+
		"\u0013\u0000\u0000\u00f8\u00f9\u00030\u0018\u0000\u00f9\u00fa\u0005\u0014"+
		"\u0000\u0000\u00fa/\u0001\u0000\u0000\u0000\u00fb\u00fe\u00032\u0019\u0000"+
		"\u00fc\u00fe\u00038\u001c\u0000\u00fd\u00fb\u0001\u0000\u0000\u0000\u00fd"+
		"\u00fc\u0001\u0000\u0000\u0000\u00fe\u0101\u0001\u0000\u0000\u0000\u00ff"+
		"\u00fd\u0001\u0000\u0000\u0000\u00ff\u0100\u0001\u0000\u0000\u0000\u0100"+
		"1\u0001\u0000\u0000\u0000\u0101\u00ff\u0001\u0000\u0000\u0000\u0102\u0105"+
		"\u00034\u001a\u0000\u0103\u0105\u00036\u001b\u0000\u0104\u0102\u0001\u0000"+
		"\u0000\u0000\u0104\u0103\u0001\u0000\u0000\u0000\u0105\u0106\u0001\u0000"+
		"\u0000\u0000\u0106\u0107\u0005\u0003\u0000\u0000\u01073\u0001\u0000\u0000"+
		"\u0000\u0108\u0109\u0005&\u0000\u0000\u0109\u010a\u0005\u0019\u0000\u0000"+
		"\u010a\u010b\u00036\u001b\u0000\u010b5\u0001\u0000\u0000\u0000\u010c\u0111"+
		"\u0005#\u0000\u0000\u010d\u010e\u0005\n\u0000\u0000\u010e\u010f\u0003"+
		"\u001a\r\u0000\u010f\u0110\u0005\f\u0000\u0000\u0110\u0112\u0001\u0000"+
		"\u0000\u0000\u0111\u010d\u0001\u0000\u0000\u0000\u0111\u0112\u0001\u0000"+
		"\u0000\u0000\u01127\u0001\u0000\u0000\u0000\u0113\u0114\u0005\u001a\u0000"+
		"\u0000\u0114\u0115\u00030\u0018\u0000\u0115\u0116\u0005\u001b\u0000\u0000"+
		"\u0116\u0120\u0001\u0000\u0000\u0000\u0117\u0118\u0005\u001c\u0000\u0000"+
		"\u0118\u0119\u00030\u0018\u0000\u0119\u011a\u0005\u001d\u0000\u0000\u011a"+
		"\u0120\u0001\u0000\u0000\u0000\u011b\u011c\u0005\u001e\u0000\u0000\u011c"+
		"\u011d\u00030\u0018\u0000\u011d\u011e\u0005\u001f\u0000\u0000\u011e\u0120"+
		"\u0001\u0000\u0000\u0000\u011f\u0113\u0001\u0000\u0000\u0000\u011f\u0117"+
		"\u0001\u0000\u0000\u0000\u011f\u011b\u0001\u0000\u0000\u0000\u01209\u0001"+
		"\u0000\u0000\u0000\u001aBL]bit\u0083\u008b\u0096\u00a1\u00af\u00b6\u00bd"+
		"\u00c8\u00ce\u00d3\u00d5\u00de\u00ed\u00f1\u00f3\u00fd\u00ff\u0104\u0111"+
		"\u011f";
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