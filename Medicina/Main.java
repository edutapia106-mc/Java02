import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main{
   public static void main (String[] args){
      try
      {
      String nombreArchivo = "datos.txt";

      List<String> Datos = Files.readAllLines(Path.of(nombreArchivo));
 
      int contador = 0;

        for(String linea : Datos){
           contador++;

	   String[] campos = linea.split(",");

	   String codigo = campos [0];
	   String nombre = campos [1];
	   String laboratorio = campos [2];
	   String cantidad = campos [3];
	   String precio = campos [4];

	   Medicina medicina = new Medicina(codigo, nombre, laboratorio, cantidad, precio);

           System.out.println(" "+contador+ " - "+ 
                                medicina.getCodigo() + ": "+
                                medicina.getNombre() + ": " +
                                medicina.getLaboratorio() ) ; 
				
        }

      }
      catch(Exception e){
          System.out.println("Error al leer los datos del archivo");
      }
   }
}