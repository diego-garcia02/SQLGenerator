// $ANTLR 3.5.2 T.g 2024-04-24 18:47:45
package sqlgenerator;
import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class TLexer extends Lexer {
	public static final int EOF=-1;
	public static final int ALFABETICO=4;
	public static final int COMENZAR=5;
	public static final int CONSTRUIR=6;
	public static final int FECHA=7;
	public static final int FINALIZAR=8;
	public static final int ID=9;
	public static final int NUMERICO=10;
	public static final int TABLA=11;
	public static final int TERMINAR=12;
	public static final int UTILIZAR=13;
	public static final int WS=14;

	// delegates
	// delegators
	public Lexer[] getDelegates() {
		return new Lexer[] {};
	}

	public TLexer() {} 
	public TLexer(CharStream input) {
		this(input, new RecognizerSharedState());
	}
	public TLexer(CharStream input, RecognizerSharedState state) {
		super(input,state);
	}
	@Override public String getGrammarFileName() { return "T.g"; }

	// $ANTLR start "TERMINAR"
	public final void mTERMINAR() throws RecognitionException {
		try {
			int _type = TERMINAR;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:75:11: ( 'terminar' )
			// T.g:75:13: 'terminar'
			{
			match("terminar"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "TERMINAR"

	// $ANTLR start "NUMERICO"
	public final void mNUMERICO() throws RecognitionException {
		try {
			int _type = NUMERICO;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:76:11: ( 'numerico' )
			// T.g:76:13: 'numerico'
			{
			match("numerico"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "NUMERICO"

	// $ANTLR start "ALFABETICO"
	public final void mALFABETICO() throws RecognitionException {
		try {
			int _type = ALFABETICO;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:77:11: ( 'alfabetico' )
			// T.g:77:13: 'alfabetico'
			{
			match("alfabetico"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "ALFABETICO"

	// $ANTLR start "FECHA"
	public final void mFECHA() throws RecognitionException {
		try {
			int _type = FECHA;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:78:11: ( 'fecha' )
			// T.g:78:13: 'fecha'
			{
			match("fecha"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "FECHA"

	// $ANTLR start "TABLA"
	public final void mTABLA() throws RecognitionException {
		try {
			int _type = TABLA;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:79:7: ( 'tabla' )
			// T.g:79:9: 'tabla'
			{
			match("tabla"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "TABLA"

	// $ANTLR start "COMENZAR"
	public final void mCOMENZAR() throws RecognitionException {
		try {
			int _type = COMENZAR;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:80:9: ( 'comenzar' )
			// T.g:80:11: 'comenzar'
			{
			match("comenzar"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "COMENZAR"

	// $ANTLR start "FINALIZAR"
	public final void mFINALIZAR() throws RecognitionException {
		try {
			int _type = FINALIZAR;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:81:11: ( 'finalizar' )
			// T.g:81:13: 'finalizar'
			{
			match("finalizar"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "FINALIZAR"

	// $ANTLR start "UTILIZAR"
	public final void mUTILIZAR() throws RecognitionException {
		try {
			int _type = UTILIZAR;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:82:11: ( 'utilizar' )
			// T.g:82:13: 'utilizar'
			{
			match("utilizar"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "UTILIZAR"

	// $ANTLR start "CONSTRUIR"
	public final void mCONSTRUIR() throws RecognitionException {
		try {
			int _type = CONSTRUIR;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:83:11: ( 'construir' )
			// T.g:83:13: 'construir'
			{
			match("construir"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "CONSTRUIR"

	// $ANTLR start "ID"
	public final void mID() throws RecognitionException {
		try {
			int _type = ID;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:84:7: ( ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )* )
			// T.g:84:9: ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )*
			{
			if ( (input.LA(1) >= 'A' && input.LA(1) <= 'Z')||input.LA(1)=='_'||(input.LA(1) >= 'a' && input.LA(1) <= 'z') ) {
				input.consume();
			}
			else {
				MismatchedSetException mse = new MismatchedSetException(null,input);
				recover(mse);
				throw mse;
			}
			// T.g:84:33: ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )*
			loop1:
			while (true) {
				int alt1=2;
				int LA1_0 = input.LA(1);
				if ( ((LA1_0 >= '0' && LA1_0 <= '9')||(LA1_0 >= 'A' && LA1_0 <= 'Z')||LA1_0=='_'||(LA1_0 >= 'a' && LA1_0 <= 'z')) ) {
					alt1=1;
				}

				switch (alt1) {
				case 1 :
					// T.g:
					{
					if ( (input.LA(1) >= '0' && input.LA(1) <= '9')||(input.LA(1) >= 'A' && input.LA(1) <= 'Z')||input.LA(1)=='_'||(input.LA(1) >= 'a' && input.LA(1) <= 'z') ) {
						input.consume();
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						recover(mse);
						throw mse;
					}
					}
					break;

				default :
					break loop1;
				}
			}

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "ID"

	// $ANTLR start "WS"
	public final void mWS() throws RecognitionException {
		try {
			int _type = WS;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:85:6: ( ( ' ' | '\\n' | '\\t' | '\\r' )+ )
			// T.g:85:7: ( ' ' | '\\n' | '\\t' | '\\r' )+
			{
			// T.g:85:7: ( ' ' | '\\n' | '\\t' | '\\r' )+
			int cnt2=0;
			loop2:
			while (true) {
				int alt2=2;
				int LA2_0 = input.LA(1);
				if ( ((LA2_0 >= '\t' && LA2_0 <= '\n')||LA2_0=='\r'||LA2_0==' ') ) {
					alt2=1;
				}

				switch (alt2) {
				case 1 :
					// T.g:
					{
					if ( (input.LA(1) >= '\t' && input.LA(1) <= '\n')||input.LA(1)=='\r'||input.LA(1)==' ' ) {
						input.consume();
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						recover(mse);
						throw mse;
					}
					}
					break;

				default :
					if ( cnt2 >= 1 ) break loop2;
					EarlyExitException eee = new EarlyExitException(2, input);
					throw eee;
				}
				cnt2++;
			}

			_channel=HIDDEN; 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "WS"

	@Override
	public void mTokens() throws RecognitionException {
		// T.g:1:8: ( TERMINAR | NUMERICO | ALFABETICO | FECHA | TABLA | COMENZAR | FINALIZAR | UTILIZAR | CONSTRUIR | ID | WS )
		int alt3=11;
		alt3 = dfa3.predict(input);
		switch (alt3) {
			case 1 :
				// T.g:1:10: TERMINAR
				{
				mTERMINAR(); 

				}
				break;
			case 2 :
				// T.g:1:19: NUMERICO
				{
				mNUMERICO(); 

				}
				break;
			case 3 :
				// T.g:1:28: ALFABETICO
				{
				mALFABETICO(); 

				}
				break;
			case 4 :
				// T.g:1:39: FECHA
				{
				mFECHA(); 

				}
				break;
			case 5 :
				// T.g:1:45: TABLA
				{
				mTABLA(); 

				}
				break;
			case 6 :
				// T.g:1:51: COMENZAR
				{
				mCOMENZAR(); 

				}
				break;
			case 7 :
				// T.g:1:60: FINALIZAR
				{
				mFINALIZAR(); 

				}
				break;
			case 8 :
				// T.g:1:70: UTILIZAR
				{
				mUTILIZAR(); 

				}
				break;
			case 9 :
				// T.g:1:79: CONSTRUIR
				{
				mCONSTRUIR(); 

				}
				break;
			case 10 :
				// T.g:1:89: ID
				{
				mID(); 

				}
				break;
			case 11 :
				// T.g:1:92: WS
				{
				mWS(); 

				}
				break;

		}
	}


	protected DFA3 dfa3 = new DFA3(this);
	static final String DFA3_eotS =
		"\1\uffff\6\7\2\uffff\33\7\1\55\2\7\1\60\5\7\1\uffff\2\7\1\uffff\13\7\1"+
		"\103\1\104\2\7\1\107\1\7\1\111\2\uffff\1\7\1\113\1\uffff\1\114\1\uffff"+
		"\1\115\3\uffff";
	static final String DFA3_eofS =
		"\116\uffff";
	static final String DFA3_minS =
		"\1\11\1\141\1\165\1\154\1\145\1\157\1\164\2\uffff\1\162\1\142\1\155\1"+
		"\146\1\143\1\156\1\155\1\151\1\155\1\154\1\145\1\141\1\150\1\141\1\145"+
		"\1\163\1\154\1\151\1\141\1\162\1\142\1\141\1\154\1\156\1\164\1\151\1\156"+
		"\1\60\1\151\1\145\1\60\1\151\1\172\1\162\1\172\1\141\1\uffff\1\143\1\164"+
		"\1\uffff\1\172\1\141\1\165\1\141\1\162\1\157\1\151\1\141\1\162\1\151\1"+
		"\162\2\60\1\143\1\162\1\60\1\162\1\60\2\uffff\1\157\1\60\1\uffff\1\60"+
		"\1\uffff\1\60\3\uffff";
	static final String DFA3_maxS =
		"\1\172\1\145\1\165\1\154\1\151\1\157\1\164\2\uffff\1\162\1\142\1\155\1"+
		"\146\1\143\2\156\1\151\1\155\1\154\1\145\1\141\1\150\1\141\1\145\1\163"+
		"\1\154\1\151\1\141\1\162\1\142\1\141\1\154\1\156\1\164\1\151\1\156\1\172"+
		"\1\151\1\145\1\172\1\151\1\172\1\162\1\172\1\141\1\uffff\1\143\1\164\1"+
		"\uffff\1\172\1\141\1\165\1\141\1\162\1\157\1\151\1\141\1\162\1\151\1\162"+
		"\2\172\1\143\1\162\1\172\1\162\1\172\2\uffff\1\157\1\172\1\uffff\1\172"+
		"\1\uffff\1\172\3\uffff";
	static final String DFA3_acceptS =
		"\7\uffff\1\12\1\13\44\uffff\1\5\2\uffff\1\4\22\uffff\1\1\1\2\2\uffff\1"+
		"\6\1\uffff\1\10\1\uffff\1\7\1\11\1\3";
	static final String DFA3_specialS =
		"\116\uffff}>";
	static final String[] DFA3_transitionS = {
			"\2\10\2\uffff\1\10\22\uffff\1\10\40\uffff\32\7\4\uffff\1\7\1\uffff\1"+
			"\3\1\7\1\5\2\7\1\4\7\7\1\2\5\7\1\1\1\6\5\7",
			"\1\12\3\uffff\1\11",
			"\1\13",
			"\1\14",
			"\1\15\3\uffff\1\16",
			"\1\17",
			"\1\20",
			"",
			"",
			"\1\21",
			"\1\22",
			"\1\23",
			"\1\24",
			"\1\25",
			"\1\26",
			"\1\27\1\30",
			"\1\31",
			"\1\32",
			"\1\33",
			"\1\34",
			"\1\35",
			"\1\36",
			"\1\37",
			"\1\40",
			"\1\41",
			"\1\42",
			"\1\43",
			"\1\44",
			"\1\45",
			"\1\46",
			"\1\47",
			"\1\50",
			"\1\51",
			"\1\52",
			"\1\53",
			"\1\54",
			"\12\7\7\uffff\32\7\4\uffff\1\7\1\uffff\32\7",
			"\1\56",
			"\1\57",
			"\12\7\7\uffff\32\7\4\uffff\1\7\1\uffff\32\7",
			"\1\61",
			"\1\62",
			"\1\63",
			"\1\64",
			"\1\65",
			"",
			"\1\66",
			"\1\67",
			"",
			"\1\70",
			"\1\71",
			"\1\72",
			"\1\73",
			"\1\74",
			"\1\75",
			"\1\76",
			"\1\77",
			"\1\100",
			"\1\101",
			"\1\102",
			"\12\7\7\uffff\32\7\4\uffff\1\7\1\uffff\32\7",
			"\12\7\7\uffff\32\7\4\uffff\1\7\1\uffff\32\7",
			"\1\105",
			"\1\106",
			"\12\7\7\uffff\32\7\4\uffff\1\7\1\uffff\32\7",
			"\1\110",
			"\12\7\7\uffff\32\7\4\uffff\1\7\1\uffff\32\7",
			"",
			"",
			"\1\112",
			"\12\7\7\uffff\32\7\4\uffff\1\7\1\uffff\32\7",
			"",
			"\12\7\7\uffff\32\7\4\uffff\1\7\1\uffff\32\7",
			"",
			"\12\7\7\uffff\32\7\4\uffff\1\7\1\uffff\32\7",
			"",
			"",
			""
	};

	static final short[] DFA3_eot = DFA.unpackEncodedString(DFA3_eotS);
	static final short[] DFA3_eof = DFA.unpackEncodedString(DFA3_eofS);
	static final char[] DFA3_min = DFA.unpackEncodedStringToUnsignedChars(DFA3_minS);
	static final char[] DFA3_max = DFA.unpackEncodedStringToUnsignedChars(DFA3_maxS);
	static final short[] DFA3_accept = DFA.unpackEncodedString(DFA3_acceptS);
	static final short[] DFA3_special = DFA.unpackEncodedString(DFA3_specialS);
	static final short[][] DFA3_transition;

	static {
		int numStates = DFA3_transitionS.length;
		DFA3_transition = new short[numStates][];
		for (int i=0; i<numStates; i++) {
			DFA3_transition[i] = DFA.unpackEncodedString(DFA3_transitionS[i]);
		}
	}

	protected class DFA3 extends DFA {

		public DFA3(BaseRecognizer recognizer) {
			this.recognizer = recognizer;
			this.decisionNumber = 3;
			this.eot = DFA3_eot;
			this.eof = DFA3_eof;
			this.min = DFA3_min;
			this.max = DFA3_max;
			this.accept = DFA3_accept;
			this.special = DFA3_special;
			this.transition = DFA3_transition;
		}
		@Override
		public String getDescription() {
			return "1:1: Tokens : ( TERMINAR | NUMERICO | ALFABETICO | FECHA | TABLA | COMENZAR | FINALIZAR | UTILIZAR | CONSTRUIR | ID | WS );";
		}
	}

}
