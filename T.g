grammar T;

@header {

import java.util.ArrayList;
import java.util.List;
import javax.swing.JTextArea;
}

@members{   List <Tabla> tablas = new ArrayList<Tabla>();  
             Tabla tablaActual = null;
        private javax.swing.JTextArea salida = new JTextArea();
        private javax.swing.JTextArea salidaErrores;
        
        
        public void setSalida(javax.swing.JTextArea _salida){
            salida = _salida;
        }
        public void setSalidaErrores(javax.swing.JTextArea _salidaErrores){
            salidaErrores = _salidaErrores;
        }
       
        public void displayRecognitionError(String[] tokenNames, RecognitionException e){
            String hdr = getErrorHeader(e);
            String msg = getErrorMessage(e,tokenNames);
            salidaErrores.append("Fijate!!! "+hdr+" "+msg);
        }
       
        

      
}

inicio :  construir manejar tabla+ terminar;

construir : CONSTRUIR ID {salida.append("CREATE DATABASE "+$ID.text+";\n");}; 

manejar    : MANEJAR  ID {salida.append("USE "+$ID.text+";\n"); };

// tabla : TABLA ID COMENZAR {} campo+ FINALIZAR {};


tabla    : TABLA ID COMENZAR
                  { 
      salida.append("CREATE TABLE "+$ID.text+"\n" );       
                    //código para generar SQL
      salida.append(" ("+$ID.text+"_key INTEGER AUTO_INCREMENT PRIMARY KEY\n"); 
                     //código para crear estructura de datos
      
                        Tabla t = new Tabla();
                        t.nombre =$ID.text;
                        tablas.add(t);
                        tablaActual = t;
                     //
                   }
             campo+ 
             FINALIZAR  {
                     salida.append("   );   "); 
                  };

campo   : ID  (t=NUMERICO | t=ALFABETICO | t=FECHA| t=FKEY)  
                { //aquí hay que agregar código para generar SQL

                  if($t.text.equals("alfabetico")){
                    salida.append(", "+$ID.text + " VARCHAR(300)\n" ); 
                  }else if($t.text.equals("numerico")){
                    salida.append(", "+$ID.text + " DOUBLE\n" );
                  }else if($t.text.equals("fecha")){
                    salida.append(", "+$ID.text + " DATE\n" );
                  }else{
                    String[] parts = $t.text.split(" ");
                    if (parts.length != 3) {
                        throw new RuntimeException("Declaración de llave foránea inválida: " + $t.text);
                    }
                    String referencedTableName = parts[2];
                      boolean existingTable = false;
		      for(Tabla element:tablas){
	              if(element.nombre.equals(referencedTableName)){
			     existingTable = true;                                                    
                             break;
	                 }
	              }

		     if(existingTable){
                      salida.append(", "+(ID4!=null?ID4.getText():null) + " INT\n" );
                      salida.append(", FOREIGN KEY (" + (ID4!=null?ID4.getText():null) + ") REFERENCES " + referencedTableName + "(" + referencedTableName + "_key)\n");  
                      }else{
                        salidaErrores.append("La tabla "+referencedTableName+" no existe. Favor de crearla para generar correctamente el SQL\n");
                       }
			                   
                   
                  }                    
                  
                 
                 //el que sigue es código para crear estructura de datos
                  Atributo a  = new Atributo();
                      a.nombreAtributo = $ID.text;
                      a.tipoAtributo = $t.text;
                  tablaActual.atributos.add(a);
                };


terminar  : TERMINAR {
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

                };

TERMINAR  : 'terminar';
NUMERICO  : 'numerico';
ALFABETICO: 'alfabetico';
FECHA     : 'fecha'  ;
TABLA : 'tabla'  ;
COMENZAR: 'comenzar' ;
FINALIZAR : 'finalizar'    ;
MANEJAR  : 'manejar'   ;
CONSTRUIR : 'construir'  ;
FKEY : ('heredada de ') ('a'..'z'|'A'..'Z'|'_')*;
ID    : ('a'..'z'|'A'..'Z'|'_') ('a'..'z'|'A'..'Z'|'0'..'9'|'_')* ;  
WS   :(' ' | '\n' | '\t' | '\r')+   {$channel=HIDDEN; } ;  

