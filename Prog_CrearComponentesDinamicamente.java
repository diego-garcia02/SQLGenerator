/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sqlgenerator;

import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.GridLayout;
import java.awt.TextField;
import javax.swing.JOptionPane;


/**
 *
 * @author Gualo
 */
public class Prog_CrearComponentesDinamicamente {
     
      static List<Tabla> tablas;
    static String prog;
    
    public Prog_CrearComponentesDinamicamente(DSgeneration ds){
        tablas = ds.generarED();
    }
    /**
     * @param args the command line arguments
     */
   
    
    
    public String getFrameStructure(){
        String line = "\n";
        
       String paquete = "package sqlgenerator;"+line; 
        
        //////////////////////// GENERAR ARCHIVOS DE CODIGO
           
String imports=paquete+"import java.awt.GridLayout;\n" +
               "import javax.swing.JTextField;\n" +
               "import javax.swing.JFrame;\n" +
               "import javax.swing.JLabel;\n" +
               "import javax.swing.JButton;\n" +
               "import javax.swing.JOptionPane;\n" +
               "import java.awt.event.ActionEvent;\n" +
               "import java.awt.event.ActionListener;\n" +
               "\n" + 
        "import java.sql.Connection;\n" +
        "import java.sql.DriverManager;\n" +
        "import java.sql.PreparedStatement;\n"+
        "import java.sql.ResultSet;\n"+
        "import java.sql.SQLException;\n"+
            "import java.util.logging.Level; \n" +
            "import java.util.logging.Logger; \n "+
           "import java.sql.Statement; \n"+
              "\n" ;

       prog = imports+"public class EstructuraFrame{ " +line;
       prog+= "   public static void main(String args[] ) {"+"\n" ;
     //  prog+= "      List <MyVector> lv = new ArrayList<MyVector>();     "+"\n";
     
       for (int ii=0;ii <tablas.size(); ii++) {        
        Tabla t = tablas.get(ii);
        int noAtributos = t.atributos.size();
        String sentenciaInsert = "\"INSERT INTO `"+t.nombre+"` (";
        prog+= "      JFrame v"+ii+" = new JFrame(\"Altas para la tabla...";
        prog+= ""+  t.nombre+" \");  "+"\n";
        prog+="      v"+ii+".setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);"+"\n";
        prog+="      v"+ii+".setSize(600,400);"+"\n";
        prog+="      GridLayout lay"+ii+" = new GridLayout("+ (noAtributos+1) + ",2);"+"\n";
        prog+= "     v"+ii+".setLayout(lay"+ii+");"+"\n";     
        
        for(int i=0; i<t.atributos.size(); i++){
          String name = t.atributos.get(i).nombreAtributo;
          prog+= "     JLabel lb"+ii+""+i+" = new JLabel(\"Digita "+name+" \"); "+"\n";
          prog+= "     v"+ii+".add(lb"+ii+""+i+"); "+line;
          prog+= "     JTextField tf"+ii+""+i+"= new JTextField();"+line;      
          prog+= "     v"+ii+".add(tf"+ii+""+i+"); "+line;
          sentenciaInsert+= "`"+name+"`, ";
        }
        
        sentenciaInsert = sentenciaInsert.substring(0, sentenciaInsert.length()-2);
        sentenciaInsert += ") VALUES ( '\"";
        prog+= " JLabel lb"+ii+" = new JLabel(\"Clik para proceder...\"); "
                + " v"+ii+".add(lb"+ii+");\n" +
             "        JButton btn"+ii+" = new JButton(\"Agregar\");   "
                + " v"+ii+".add(btn"+ii+");\n"  ;   
 
        prog+="       btn"+ii+".addActionListener(new ActionListener()\n" +
"        {\n" +
"               @Override\n" +
"                 public void actionPerformed(ActionEvent ae) {\n" +
"                      String mensaje=\"\"; \n" ;
        
          
         String mensajes ="mensaje";
         for(int i=0; i<t.atributos.size(); i++){
             mensajes+= "+tf"+ii+""+i+".getText()" + " +\"  \\n  \"  " ;
             sentenciaInsert+= "+tf"+ii+""+i+".getText()" + " +\"' , ' \"  ";
         }
         
         sentenciaInsert= sentenciaInsert.substring(0, sentenciaInsert.length()- 8);
         sentenciaInsert+=");\"";
        
prog+="Connection connection=null;\n" +
      "		try {\n" +
      line +
      "  try { \n"+
      "		Class.forName(\"com.mysql.cj.jdbc.Driver\").newInstance();\n" +
      "  } catch (ClassNotFoundException ex) {\n" +
      "Logger.getLogger(EstructuraFrame.class.getName()).log(Level.SEVERE, null, ex);\n" +
      "}\n" +
      " catch (InstantiationException ex) { \n"+
               " Logger.getLogger(EstructuraFrame.class.getName()).log(Level.SEVERE, null, ex);\n"+
                          "} catch (IllegalAccessException ex) {\n"+
                           "   Logger.getLogger(EstructuraFrame.class.getName()).log(Level.SEVERE, null, ex);\n"+
                          "}\n"+
"		String url = \"jdbc:mysql://localhost:3306/fruteria\";			\n" +
"		connection = DriverManager.getConnection(url, \"root\", null);\n" +
"\n" + 
       "String sentenciaInsert ="+sentenciaInsert+";\n"+
       "Statement smnt = connection.createStatement();\n"+
        "System.out.println(sentenciaInsert);"+
        "smnt.execute(sentenciaInsert);\n"+
        "connection.close();"+
"		} catch (SQLException e) {\n" +
"			// TODO Auto-generated catch block\n" +
"			e.printStackTrace();\n" +
"		}";         
 


prog+="                      JOptionPane.showMessageDialog(null,"+mensajes+");\n" +
"                 }\n" +
"             });\n" +
" ";
        
        prog+=" v"+ii+".pack(); "+line;
        prog+= "v"+ii+".setLocationRelativeTo(null);" +line;
        prog+= "v"+ii+".setVisible(true); "+line;
        prog+="  "+line;
        
        String sentenciaDelete = "\"DELETE FROM `"+t.nombre+"` WHERE `"+t.atributos.get(0).nombreAtributo+"` = '\"";
        prog+= "      JFrame d"+ii+" = new JFrame(\"Bajas para la tabla...";
        prog+= ""+  t.nombre+" \");  "+"\n";
        prog+="      d"+ii+".setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);"+"\n";
        prog+="      d"+ii+".setSize(600,400);"+"\n";
        prog+="      GridLayout layd"+ii+" = new GridLayout(2,2);"+"\n";
        prog+= "     d"+ii+".setLayout(layd"+ii+");"+"\n";
        
        prog+= " JLabel lbd0"+ii+""+" = new JLabel(\"Nombre del elemento \"); "+"\n";
        prog+= "  d"+ii+".add(lbd0"+ii+"); "+line;
        prog+= "     JTextField tfd"+ii+"= new JTextField();"+line;      
        prog+= "     d"+ii+".add(tfd"+ii+"); "+line;
        
           prog+= " JLabel lbd"+ii+" = new JLabel(\"Clik para proceder...\"); "
                + " d"+ii+".add(lbd"+ii+");\n" +
             "        JButton btnd"+ii+" = new JButton(\"Eliminar\");   "
                + " d"+ii+".add(btnd"+ii+");\n"  ;   
 
        prog+="       btnd"+ii+".addActionListener(new ActionListener()\n" +
"        {\n" +
"               @Override\n" +
"                 public void actionPerformed(ActionEvent ae) {\n" +
"                      String mensajeDelete=\"\"; \n" ;
        
        String mensajeDelete = "\"mensajeDelete";
        mensajeDelete += " Se elimino el registro con nombre: \"";
        sentenciaDelete += "+tfd"+ii+".getText()"+ "+\"'\"";
        
        mensajeDelete +=  "+tfd"+ii+".getText()+\"\"";
        
     prog+="Connection connection=null;\n" +
      "		try {\n" +
      line +
      "  try { \n"+
      "		Class.forName(\"com.mysql.cj.jdbc.Driver\").newInstance();\n" +
      "  } catch (ClassNotFoundException ex) {\n" +
      "Logger.getLogger(EstructuraFrame.class.getName()).log(Level.SEVERE, null, ex);\n" +
      "}\n" +
      " catch (InstantiationException ex) { \n"+
               " Logger.getLogger(EstructuraFrame.class.getName()).log(Level.SEVERE, null, ex);\n"+
                          "} catch (IllegalAccessException ex) {\n"+
                           "   Logger.getLogger(EstructuraFrame.class.getName()).log(Level.SEVERE, null, ex);\n"+
                          "}\n"+
"		String url = \"jdbc:mysql://localhost:3306/fruteria\";			\n" +
"		connection = DriverManager.getConnection(url, \"root\", null);\n" +
"\n" + 
       "String sentenciaDelete ="+sentenciaDelete+";\n"+
       "Statement smnt = connection.createStatement();\n"+
        "System.out.println(sentenciaDelete);"+
        "smnt.execute(sentenciaDelete);\n"+
        "connection.close();"+
"		} catch (SQLException e) {\n" +
"			// TODO Auto-generated catch block\n" +
"			e.printStackTrace();\n" +
"		}";         
 


prog+="                      JOptionPane.showMessageDialog(null,"+mensajeDelete+");\n" +
"                 }\n" +
"             });\n" +
" ";
        
        prog+=" d"+ii+".pack(); "+line;
        prog+= "d"+ii+".setLocationRelativeTo(null);" +line;
        prog+= "d"+ii+".setVisible(true); "+line;
        prog+="  "+line;
        
    }
       prog+="}"+line;
       prog+="}"+line;
        return prog;
}
}

