## Pasos a seguir despues de compilar la gramatica 

Al momento de haber compilado la gramatica debemos realizar una serie de pasos para que funcione como se espera.

Debemos incluir los siguientes componentes y metodos en la clase **TParser.java**

    private javax.swing.JTextArea salida;
    private javax.swing.JTextArea salidaErrores;
            
            
            public void setSalida(javax.swing.JTextArea _salida){
                salida = _salida;
            }
            public void setSalidaErrores(javax.swing.JTextArea _salidaErrores){
                salidaErrores = _salidaErrores;
            }
    	// 

El componente salida esta ligado con el area de texto que muestra el codigo SQL generado, mientras que el componente salidaErrores muestra los errores que surjan al momento de realizar la compilación.

Una vez hayamos agregado eso, lo siguiente que debemos hacer es observar toda la clase de TParser.java, y dirigirnos hacia TODAS las instancias en las que atrapamos una excepción de reconocimiento.

    catch (RecognitionException re) {
    			reportError(re);
    			recover(input,re);
               salidaErrores.append("Error: "+re);
    		}
    

Una vez ahi, añadimos la linea "salidaErrores.append("Error "+ re);" para detectar cada vez que se genere un error y añadirlo al area de texto de errores.

