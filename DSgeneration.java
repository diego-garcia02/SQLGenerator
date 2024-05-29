/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sqlgenerator;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Gualo
 */
public class DSgeneration {
    
    List <Tabla> tablas;
    
    
    public List<Tabla> generarED(){
       
     /*Tabla t1 = new Tabla();
        t1.nombre="Pretendides";
        Atributo a1t1 = new Atributo();
                 a1t1.nombreAtributo = "NOMBRE";
                 a1t1.tipoAtributo   = "VARCHAR(40)";
        Atributo a2t1 = new Atributo();
                 a2t1.nombreAtributo = "EDAD ";
                 a2t1.tipoAtributo   = "INTEGER";
        Atributo a3t1 = new Atributo();
                 a3t1.nombreAtributo = "DOMICILIO";
                 a3t1.tipoAtributo   = "VARCHAR(30)";
          
         
                 
     t1.atributos.add(a1t1);
     t1.atributos.add(a2t1);
     t1.atributos.add(a3t1);
     
         
         
     tablas.add(t1);
         
         
      Tabla t2 = new Tabla();
                 t2.nombre="Proveedor";
        Atributo a1t2 = new Atributo();
                 a1t2.nombreAtributo = "NOMBRE";
                 a1t2.tipoAtributo   = "VARCHAR(40)";
        Atributo a2t2 = new Atributo();
                 a2t2.nombreAtributo = "DOMICILIO";
                 a2t2.tipoAtributo   = "VARCHAR(100)";
         t2.atributos.add(a1t2);
         t2.atributos.add(a2t2);
     
    tablas.add(t2);
      
      return tablas;  */
     return tablas;
    }

    public DSgeneration(List<Tabla> tablas) {
        this.tablas = tablas; 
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


