// $ANTLR 3.5.2 T.g 2024-04-28 14:33:04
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
	public static final int FKEY=9;
	public static final int ID=10;
	public static final int MANEJAR=11;
	public static final int NUMERICO=12;
	public static final int TABLA=13;
	public static final int TERMINAR=14;
	public static final int WS=15;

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
			// T.g:119:11: ( 'terminar' )
			// T.g:119:13: 'terminar'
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
			// T.g:120:11: ( 'numerico' )
			// T.g:120:13: 'numerico'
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
			// T.g:121:11: ( 'alfabetico' )
			// T.g:121:13: 'alfabetico'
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
			// T.g:122:11: ( 'fecha' )
			// T.g:122:13: 'fecha'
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
			// T.g:123:7: ( 'tabla' )
			// T.g:123:9: 'tabla'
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
			// T.g:124:9: ( 'comenzar' )
			// T.g:124:11: 'comenzar'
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
			// T.g:125:11: ( 'finalizar' )
			// T.g:125:13: 'finalizar'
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

	// $ANTLR start "MANEJAR"
	public final void mMANEJAR() throws RecognitionException {
		try {
			int _type = MANEJAR;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:126:10: ( 'manejar' )
			// T.g:126:12: 'manejar'
			{
			match("manejar"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "MANEJAR"

	// $ANTLR start "CONSTRUIR"
	public final void mCONSTRUIR() throws RecognitionException {
		try {
			int _type = CONSTRUIR;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:127:11: ( 'construir' )
			// T.g:127:13: 'construir'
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

	// $ANTLR start "FKEY"
	public final void mFKEY() throws RecognitionException {
		try {
			int _type = FKEY;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:128:6: ( ( 'heredada de ' ) ( 'a' .. 'z' | 'A' .. 'Z' | '_' )* )
			// T.g:128:8: ( 'heredada de ' ) ( 'a' .. 'z' | 'A' .. 'Z' | '_' )*
			{
			// T.g:128:8: ( 'heredada de ' )
			// T.g:128:9: 'heredada de '
			{
			match("heredada de "); 

			}

			// T.g:128:25: ( 'a' .. 'z' | 'A' .. 'Z' | '_' )*
			loop1:
			while (true) {
				int alt1=2;
				int LA1_0 = input.LA(1);
				if ( ((LA1_0 >= 'A' && LA1_0 <= 'Z')||LA1_0=='_'||(LA1_0 >= 'a' && LA1_0 <= 'z')) ) {
					alt1=1;
				}

				switch (alt1) {
				case 1 :
					// T.g:
					{
					if ( (input.LA(1) >= 'A' && input.LA(1) <= 'Z')||input.LA(1)=='_'||(input.LA(1) >= 'a' && input.LA(1) <= 'z') ) {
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
	// $ANTLR end "FKEY"

	// $ANTLR start "ID"
	public final void mID() throws RecognitionException {
		try {
			int _type = ID;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// T.g:129:7: ( ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )* )
			// T.g:129:9: ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )*
			{
			if ( (input.LA(1) >= 'A' && input.LA(1) <= 'Z')||input.LA(1)=='_'||(input.LA(1) >= 'a' && input.LA(1) <= 'z') ) {
				input.consume();
			}
			else {
				MismatchedSetException mse = new MismatchedSetException(null,input);
				recover(mse);
				throw mse;
			}
			// T.g:129:33: ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )*
			loop2:
			while (true) {
				int alt2=2;
				int LA2_0 = input.LA(1);
				if ( ((LA2_0 >= '0' && LA2_0 <= '9')||(LA2_0 >= 'A' && LA2_0 <= 'Z')||LA2_0=='_'||(LA2_0 >= 'a' && LA2_0 <= 'z')) ) {
					alt2=1;
				}

				switch (alt2) {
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
					break loop2;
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
			// T.g:130:6: ( ( ' ' | '\\n' | '\\t' | '\\r' )+ )
			// T.g:130:7: ( ' ' | '\\n' | '\\t' | '\\r' )+
			{
			// T.g:130:7: ( ' ' | '\\n' | '\\t' | '\\r' )+
			int cnt3=0;
			loop3:
			while (true) {
				int alt3=2;
				int LA3_0 = input.LA(1);
				if ( ((LA3_0 >= '\t' && LA3_0 <= '\n')||LA3_0=='\r'||LA3_0==' ') ) {
					alt3=1;
				}

				switch (alt3) {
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
					if ( cnt3 >= 1 ) break loop3;
					EarlyExitException eee = new EarlyExitException(3, input);
					throw eee;
				}
				cnt3++;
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
		// T.g:1:8: ( TERMINAR | NUMERICO | ALFABETICO | FECHA | TABLA | COMENZAR | FINALIZAR | MANEJAR | CONSTRUIR | FKEY | ID | WS )
		int alt4=12;
		alt4 = dfa4.predict(input);
		switch (alt4) {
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
				// T.g:1:70: MANEJAR
				{
				mMANEJAR(); 

				}
				break;
			case 9 :
				// T.g:1:78: CONSTRUIR
				{
				mCONSTRUIR(); 

				}
				break;
			case 10 :
				// T.g:1:88: FKEY
				{
				mFKEY(); 

				}
				break;
			case 11 :
				// T.g:1:93: ID
				{
				mID(); 

				}
				break;
			case 12 :
				// T.g:1:96: WS
				{
				mWS(); 

				}
				break;

		}
	}


	protected DFA4 dfa4 = new DFA4(this);
	static final String DFA4_eotS =
		"\1\uffff\7\10\2\uffff\36\10\1\62\2\10\1\65\6\10\1\uffff\2\10\1\uffff\13"+
		"\10\1\111\1\10\1\113\1\114\2\10\1\117\1\10\1\uffff\1\10\2\uffff\1\10\1"+
		"\123\1\uffff\1\124\1\uffff\1\125\3\uffff";
	static final String DFA4_eofS =
		"\126\uffff";
	static final String DFA4_minS =
		"\1\11\1\141\1\165\1\154\1\145\1\157\1\141\1\145\2\uffff\1\162\1\142\1"+
		"\155\1\146\1\143\1\156\1\155\1\156\1\162\1\155\1\154\1\145\1\141\1\150"+
		"\1\141\1\145\1\163\2\145\1\151\1\141\1\162\1\142\1\141\1\154\1\156\1\164"+
		"\1\152\1\144\1\156\1\60\1\151\1\145\1\60\1\151\1\172\1\162\3\141\1\uffff"+
		"\1\143\1\164\1\uffff\1\172\1\141\1\165\1\162\1\144\1\162\1\157\1\151\1"+
		"\141\1\162\1\151\1\60\1\141\2\60\1\143\1\162\1\60\1\162\1\uffff\1\40\2"+
		"\uffff\1\157\1\60\1\uffff\1\60\1\uffff\1\60\3\uffff";
	static final String DFA4_maxS =
		"\1\172\1\145\1\165\1\154\1\151\1\157\1\141\1\145\2\uffff\1\162\1\142\1"+
		"\155\1\146\1\143\3\156\1\162\1\155\1\154\1\145\1\141\1\150\1\141\1\145"+
		"\1\163\2\145\1\151\1\141\1\162\1\142\1\141\1\154\1\156\1\164\1\152\1\144"+
		"\1\156\1\172\1\151\1\145\1\172\1\151\1\172\1\162\3\141\1\uffff\1\143\1"+
		"\164\1\uffff\1\172\1\141\1\165\1\162\1\144\1\162\1\157\1\151\1\141\1\162"+
		"\1\151\1\172\1\141\2\172\1\143\1\162\1\172\1\162\1\uffff\1\40\2\uffff"+
		"\1\157\1\172\1\uffff\1\172\1\uffff\1\172\3\uffff";
	static final String DFA4_acceptS =
		"\10\uffff\1\13\1\14\50\uffff\1\5\2\uffff\1\4\23\uffff\1\10\1\uffff\1\1"+
		"\1\2\2\uffff\1\6\1\uffff\1\12\1\uffff\1\7\1\11\1\3";
	static final String DFA4_specialS =
		"\126\uffff}>";
	static final String[] DFA4_transitionS = {
			"\2\11\2\uffff\1\11\22\uffff\1\11\40\uffff\32\10\4\uffff\1\10\1\uffff"+
			"\1\3\1\10\1\5\2\10\1\4\1\10\1\7\4\10\1\6\1\2\5\10\1\1\6\10",
			"\1\13\3\uffff\1\12",
			"\1\14",
			"\1\15",
			"\1\16\3\uffff\1\17",
			"\1\20",
			"\1\21",
			"\1\22",
			"",
			"",
			"\1\23",
			"\1\24",
			"\1\25",
			"\1\26",
			"\1\27",
			"\1\30",
			"\1\31\1\32",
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
			"\1\55",
			"\1\56",
			"\1\57",
			"\1\60",
			"\1\61",
			"\12\10\7\uffff\32\10\4\uffff\1\10\1\uffff\32\10",
			"\1\63",
			"\1\64",
			"\12\10\7\uffff\32\10\4\uffff\1\10\1\uffff\32\10",
			"\1\66",
			"\1\67",
			"\1\70",
			"\1\71",
			"\1\72",
			"\1\73",
			"",
			"\1\74",
			"\1\75",
			"",
			"\1\76",
			"\1\77",
			"\1\100",
			"\1\101",
			"\1\102",
			"\1\103",
			"\1\104",
			"\1\105",
			"\1\106",
			"\1\107",
			"\1\110",
			"\12\10\7\uffff\32\10\4\uffff\1\10\1\uffff\32\10",
			"\1\112",
			"\12\10\7\uffff\32\10\4\uffff\1\10\1\uffff\32\10",
			"\12\10\7\uffff\32\10\4\uffff\1\10\1\uffff\32\10",
			"\1\115",
			"\1\116",
			"\12\10\7\uffff\32\10\4\uffff\1\10\1\uffff\32\10",
			"\1\120",
			"",
			"\1\121",
			"",
			"",
			"\1\122",
			"\12\10\7\uffff\32\10\4\uffff\1\10\1\uffff\32\10",
			"",
			"\12\10\7\uffff\32\10\4\uffff\1\10\1\uffff\32\10",
			"",
			"\12\10\7\uffff\32\10\4\uffff\1\10\1\uffff\32\10",
			"",
			"",
			""
	};

	static final short[] DFA4_eot = DFA.unpackEncodedString(DFA4_eotS);
	static final short[] DFA4_eof = DFA.unpackEncodedString(DFA4_eofS);
	static final char[] DFA4_min = DFA.unpackEncodedStringToUnsignedChars(DFA4_minS);
	static final char[] DFA4_max = DFA.unpackEncodedStringToUnsignedChars(DFA4_maxS);
	static final short[] DFA4_accept = DFA.unpackEncodedString(DFA4_acceptS);
	static final short[] DFA4_special = DFA.unpackEncodedString(DFA4_specialS);
	static final short[][] DFA4_transition;

	static {
		int numStates = DFA4_transitionS.length;
		DFA4_transition = new short[numStates][];
		for (int i=0; i<numStates; i++) {
			DFA4_transition[i] = DFA.unpackEncodedString(DFA4_transitionS[i]);
		}
	}

	protected class DFA4 extends DFA {

		public DFA4(BaseRecognizer recognizer) {
			this.recognizer = recognizer;
			this.decisionNumber = 4;
			this.eot = DFA4_eot;
			this.eof = DFA4_eof;
			this.min = DFA4_min;
			this.max = DFA4_max;
			this.accept = DFA4_accept;
			this.special = DFA4_special;
			this.transition = DFA4_transition;
		}
		@Override
		public String getDescription() {
			return "1:1: Tokens : ( TERMINAR | NUMERICO | ALFABETICO | FECHA | TABLA | COMENZAR | FINALIZAR | MANEJAR | CONSTRUIR | FKEY | ID | WS );";
		}
	}

}
