// $ANTLR 3.5.2 T.g 2024-04-24 20:00:33
package sqlgenerator;
import java.util.ArrayList;
import java.util.List;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class TParser extends Parser {
	public static final String[] tokenNames = new String[] {
		"<invalid>", "<EOR>", "<DOWN>", "<UP>", "ALFABETICO", "COMENZAR", "CONSTRUIR", 
		"FECHA", "FINALIZAR", "ID", "NUMERICO", "TABLA", "TERMINAR", "UTILIZAR", 
		"WS"
	};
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
	public Parser[] getDelegates() {
		return new Parser[] {};
	}

	// delegators


	public TParser(TokenStream input) {
		this(input, new RecognizerSharedState());
	}
	public TParser(TokenStream input, RecognizerSharedState state) {
		super(input, state);
	}

	@Override public String[] getTokenNames() { return TParser.tokenNames; }
	@Override public String getGrammarFileName() { return "T.g"; }

	   List <Tabla> tablas = new ArrayList<Tabla>();  
	             Tabla tablaActual = null;

	private javax.swing.JTextArea salida;
        private javax.swing.JTextArea salidaErrores;

        
        public void setSalida(javax.swing.JTextArea _salida){
            salida = _salida;
        }
        public void setSalidaErrores(javax.swing.JTextArea _salidaErrores){
            salidaErrores = _salidaErrores;
        }
	// $ANTLR start "inicio"
	// T.g:14:1: inicio : construir utilizar ( tabla )+ terminar ;
	public final void inicio() throws RecognitionException {
		try {
			// T.g:14:8: ( construir utilizar ( tabla )+ terminar )
			// T.g:14:11: construir utilizar ( tabla )+ terminar
			{
			pushFollow(FOLLOW_construir_in_inicio22);
			construir();
			state._fsp--;

			pushFollow(FOLLOW_utilizar_in_inicio24);
			utilizar();
			state._fsp--;

			// T.g:14:30: ( tabla )+
			int cnt1=0;
			loop1:
			while (true) {
				int alt1=2;
				int LA1_0 = input.LA(1);
				if ( (LA1_0==TABLA) ) {
					alt1=1;
				}

				switch (alt1) {
				case 1 :
					// T.g:14:30: tabla
					{
					pushFollow(FOLLOW_tabla_in_inicio26);
					tabla();
					state._fsp--;

					}
					break;

				default :
					if ( cnt1 >= 1 ) break loop1;
					EarlyExitException eee = new EarlyExitException(1, input);
					throw eee;
				}
				cnt1++;
			}

			pushFollow(FOLLOW_terminar_in_inicio29);
			terminar();
			state._fsp--;

			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "inicio"



	// $ANTLR start "construir"
	// T.g:16:1: construir : CONSTRUIR ID ;
	public final void construir() throws RecognitionException {
		Token ID1=null;

		try {
			// T.g:16:11: ( CONSTRUIR ID )
			// T.g:16:13: CONSTRUIR ID
			{
			match(input,CONSTRUIR,FOLLOW_CONSTRUIR_in_construir37); 
			ID1=(Token)match(input,ID,FOLLOW_ID_in_construir39); 
			salida.append("CREATE DATABASE "+(ID1!=null?ID1.getText():null)+"\n");
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "construir"



	// $ANTLR start "utilizar"
	// T.g:18:1: utilizar : UTILIZAR ID ;
	public final void utilizar() throws RecognitionException {
		Token ID2=null;

		try {
			// T.g:18:13: ( UTILIZAR ID )
			// T.g:18:15: UTILIZAR ID
			{
			match(input,UTILIZAR,FOLLOW_UTILIZAR_in_utilizar53); 
			ID2=(Token)match(input,ID,FOLLOW_ID_in_utilizar56); 
			salida.append("USE DATABASE "+(ID2!=null?ID2.getText():null)+"\n"); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "utilizar"



	// $ANTLR start "tabla"
	// T.g:23:1: tabla : TABLA ID COMENZAR ( campo )+ FINALIZAR ;
	public final void tabla() throws RecognitionException {
		Token ID3=null;

		try {
			// T.g:23:10: ( TABLA ID COMENZAR ( campo )+ FINALIZAR )
			// T.g:23:12: TABLA ID COMENZAR ( campo )+ FINALIZAR
			{
			match(input,TABLA,FOLLOW_TABLA_in_tabla72); 
			ID3=(Token)match(input,ID,FOLLOW_ID_in_tabla74); 
			match(input,COMENZAR,FOLLOW_COMENZAR_in_tabla76); 
			 
			      salida.append("CREATE TABLE "+(ID3!=null?ID3.getText():null)+"\n" );       
			                    //código para generar SQL
			      salida.append(" ("+(ID3!=null?ID3.getText():null)+"_key INTEGER AUTOINCREMENT NOT NULL\n"); 
			                     //código para crear estructura de datos
			      
			                        Tabla t = new Tabla();
			                        t.nombre =(ID3!=null?ID3.getText():null);
			                        tablas.add(t);
			                        tablaActual = t;
			                     //
			                   
			// T.g:36:14: ( campo )+
			int cnt2=0;
			loop2:
			while (true) {
				int alt2=2;
				int LA2_0 = input.LA(1);
				if ( (LA2_0==ID) ) {
					alt2=1;
				}

				switch (alt2) {
				case 1 :
					// T.g:36:14: campo
					{
					pushFollow(FOLLOW_campo_in_tabla111);
					campo();
					state._fsp--;

					}
					break;

				default :
					if ( cnt2 >= 1 ) break loop2;
					EarlyExitException eee = new EarlyExitException(2, input);
					throw eee;
				}
				cnt2++;
			}

			match(input,FINALIZAR,FOLLOW_FINALIZAR_in_tabla128); 

			                     salida.append("   );   "); 
			                  
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "tabla"



	// $ANTLR start "campo"
	// T.g:41:1: campo : ID (t= NUMERICO |t= ALFABETICO |t= FECHA ) ;
	public final void campo() throws RecognitionException {
		Token t=null;
		Token ID4=null;

		try {
			// T.g:41:9: ( ID (t= NUMERICO |t= ALFABETICO |t= FECHA ) )
			// T.g:41:11: ID (t= NUMERICO |t= ALFABETICO |t= FECHA )
			{
			ID4=(Token)match(input,ID,FOLLOW_ID_in_campo141); 
			// T.g:41:15: (t= NUMERICO |t= ALFABETICO |t= FECHA )
			int alt3=3;
			switch ( input.LA(1) ) {
			case NUMERICO:
				{
				alt3=1;
				}
				break;
			case ALFABETICO:
				{
				alt3=2;
				}
				break;
			case FECHA:
				{
				alt3=3;
				}
				break;
			default:
				NoViableAltException nvae =
					new NoViableAltException("", 3, 0, input);
				throw nvae;
			}
			switch (alt3) {
				case 1 :
					// T.g:41:16: t= NUMERICO
					{
					t=(Token)match(input,NUMERICO,FOLLOW_NUMERICO_in_campo147); 
					}
					break;
				case 2 :
					// T.g:41:29: t= ALFABETICO
					{
					t=(Token)match(input,ALFABETICO,FOLLOW_ALFABETICO_in_campo153); 
					}
					break;
				case 3 :
					// T.g:41:44: t= FECHA
					{
					t=(Token)match(input,FECHA,FOLLOW_FECHA_in_campo159); 
					}
					break;

			}

			 //aquí hay que agregar código para generar SQL

			                  if((t!=null?t.getText():null).equals("letras")){
			                     salida.append(", "+(ID4!=null?ID4.getText():null) + " VARCHAR(300)\n" ); 
			                  }else if((t!=null?t.getText():null).equals("numeros")){
			                    salida.append(", "+(ID4!=null?ID4.getText():null) + " DOUBLE\n" ); 
			                  }else{    
			                    salida.append(", "+(ID4!=null?ID4.getText():null)+  " DATE\n" );                 
			                  }                     
			                    
			                 
			                 //el que sigue es código para crear estructura de datos
			                  Atributo a  = new Atributo();
			                      a.nombreAtributo = (ID4!=null?ID4.getText():null);
			                      a.tipoAtributo = (t!=null?t.getText():null);
			                  tablaActual.atributos.add(a);
			                
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "campo"



	// $ANTLR start "terminar"
	// T.g:61:1: terminar : TERMINAR ;
	public final void terminar() throws RecognitionException {
		try {
			// T.g:61:11: ( TERMINAR )
			// T.g:61:13: TERMINAR
			{
			match(input,TERMINAR,FOLLOW_TERMINAR_in_terminar189); 

			              for (int i=0; i<tablas.size(); i++)
			                   { 
			                     System.out.println("\nTabla: "+tablas.get(i).nombre);

			                     List <Atributo> atribs= tablas.get(i).atributos;

			                     for (int j=0; j<atribs.size(); j++)
			                          {  
			                    System.out.print("**Atributo:  "+atribs.get(j).nombreAtributo);
			                     System.out.println(" \t**TipoAtrib: "+atribs.get(j).tipoAtributo);
			                           }
			                    }

			                
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "terminar"

	// Delegated rules



	public static final BitSet FOLLOW_construir_in_inicio22 = new BitSet(new long[]{0x0000000000002000L});
	public static final BitSet FOLLOW_utilizar_in_inicio24 = new BitSet(new long[]{0x0000000000000800L});
	public static final BitSet FOLLOW_tabla_in_inicio26 = new BitSet(new long[]{0x0000000000001800L});
	public static final BitSet FOLLOW_terminar_in_inicio29 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_CONSTRUIR_in_construir37 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_construir39 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_UTILIZAR_in_utilizar53 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_utilizar56 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_TABLA_in_tabla72 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_tabla74 = new BitSet(new long[]{0x0000000000000020L});
	public static final BitSet FOLLOW_COMENZAR_in_tabla76 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_campo_in_tabla111 = new BitSet(new long[]{0x0000000000000300L});
	public static final BitSet FOLLOW_FINALIZAR_in_tabla128 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_ID_in_campo141 = new BitSet(new long[]{0x0000000000000490L});
	public static final BitSet FOLLOW_NUMERICO_in_campo147 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_ALFABETICO_in_campo153 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_FECHA_in_campo159 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_TERMINAR_in_terminar189 = new BitSet(new long[]{0x0000000000000002L});
}
