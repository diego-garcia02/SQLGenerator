## Pasos a seguir despues de compilar la gramatica 

Al momento de haber compilado la gramatica debemos realizar una serie de pasos para que funcione como se espera.

Tenemos que observar toda la clase de TParser.java, y dirigirnos hacia TODAS las instancias en las que atrapamos una excepción de reconocimiento.

```
catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}catch(Exception e){
                    salidaErrores.append(e.getMessage()+"\n");
                }
```
    


Una vez ahi, escribimos que atrape una excepción de tipo generica y dentro de ella añadimos la linea "salidaErrores.append(e.getMessage()+"\n");" para detectar cada vez que se genere un excepción y añadirlo al area de texto de errores.
