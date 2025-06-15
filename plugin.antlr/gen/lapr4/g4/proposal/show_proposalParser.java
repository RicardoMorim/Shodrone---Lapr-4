// Generated from C:/Users/Ricar/Desktop/sprint3Lapr4/sem4pi-2024-2025-sem4pi_2024_2025_g02/plugin.antlr/src/main/java/lapr4/g4/show_proposal.g4 by ANTLR 4.13.2
package lapr4.g4.generated.proposal;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;

/**
 * The type Show proposal parser.
 */
@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class show_proposalParser extends Parser {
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
     * The constant ATTRIBUTE.
     */
    public static final int
		ATTRIBUTE=1, /**
     * The Content.
     */
    CONTENT=2, /**
     * The Ws.
     */
    WS=3;
    /**
     * The constant RULE_start.
     */
    public static final int
		RULE_start = 0, /**
     * The Rule att.
     */
    RULE_att = 1;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "att"
		};
	}

    /**
     * The constant ruleNames.
     */
    public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "ATTRIBUTE", "CONTENT", "WS"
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
	public String getGrammarFileName() { return "show_proposal.g4"; }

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
     * Instantiates a new Show proposal parser.
     *
     * @param input the input
     */
    public show_proposalParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

    /**
     * The type Start context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class StartContext extends ParserRuleContext {
        /**
         * Content list.
         *
         * @return the list
         */
        public List<TerminalNode> CONTENT() { return getTokens(show_proposalParser.CONTENT); }

        /**
         * Content terminal node.
         *
         * @param i the
         * @return the terminal node
         */
        public TerminalNode CONTENT(int i) {
			return getToken(show_proposalParser.CONTENT, i);
		}

        /**
         * Att list.
         *
         * @return the list
         */
        public List<AttContext> att() {
			return getRuleContexts(AttContext.class);
		}

        /**
         * Att att context.
         *
         * @param i the
         * @return the att context
         */
        public AttContext att(int i) {
			return getRuleContext(AttContext.class,i);
		}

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
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterStart(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitStart(this);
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
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitStart(this);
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
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(6); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				setState(6);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case CONTENT:
					{
					setState(4);
					match(CONTENT);
					}
					break;
				case ATTRIBUTE:
					{
					setState(5);
					att();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(8); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==ATTRIBUTE || _la==CONTENT );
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
     * The type Att context.
     */
    @SuppressWarnings("CheckReturnValue")
	public static class AttContext extends ParserRuleContext {
        /**
         * Attribute terminal node.
         *
         * @return the terminal node
         */
        public TerminalNode ATTRIBUTE() { return getToken(show_proposalParser.ATTRIBUTE, 0); }

        /**
         * Instantiates a new Att context.
         *
         * @param parent        the parent
         * @param invokingState the invoking state
         */
        public AttContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

        /**
         * Gets rule index.
         *
         * @return the rule index
         */
        @Override public int getRuleIndex() { return RULE_att; }

        /**
         * Enter rule.
         *
         * @param listener the listener
         */
        @Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).enterAtt(this);
		}

        /**
         * Exit rule.
         *
         * @param listener the listener
         */
        @Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof show_proposalListener ) ((show_proposalListener)listener).exitAtt(this);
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
			if ( visitor instanceof show_proposalVisitor ) return ((show_proposalVisitor<? extends T>)visitor).visitAtt(this);
			else return visitor.visitChildren(this);
		}
	}

    /**
     * Att att context.
     *
     * @return the att context
     * @throws RecognitionException the recognition exception
     */
    public final AttContext att() throws RecognitionException {
		AttContext _localctx = new AttContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_att);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(10);
			match(ATTRIBUTE);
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
		"\u0004\u0001\u0003\r\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0001"+
		"\u0000\u0001\u0000\u0004\u0000\u0007\b\u0000\u000b\u0000\f\u0000\b\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0002\u0000\u0002\u0000\u0000"+
		"\f\u0000\u0006\u0001\u0000\u0000\u0000\u0002\n\u0001\u0000\u0000\u0000"+
		"\u0004\u0007\u0005\u0002\u0000\u0000\u0005\u0007\u0003\u0002\u0001\u0000"+
		"\u0006\u0004\u0001\u0000\u0000\u0000\u0006\u0005\u0001\u0000\u0000\u0000"+
		"\u0007\b\u0001\u0000\u0000\u0000\b\u0006\u0001\u0000\u0000\u0000\b\t\u0001"+
		"\u0000\u0000\u0000\t\u0001\u0001\u0000\u0000\u0000\n\u000b\u0005\u0001"+
		"\u0000\u0000\u000b\u0003\u0001\u0000\u0000\u0000\u0002\u0006\b";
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