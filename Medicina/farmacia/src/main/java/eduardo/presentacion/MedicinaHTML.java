package eduardo.presentacion;

import eduardo.dominio.Medicina;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;

public class MedicinaHTML implements MedicinaSalida {

   @Override
   public void show(List<Medicina> lista) {

      try {
         String tabla = "<table>";

         for (Medicina medicina : lista) {
            String codigo = medicina.getCodigo();
            String nombre = medicina.getNombre();
            String laboratorio = medicina.getLaboratorio();

            String fila = "<tr>";
            fila += "<td>" + codigo + "</td>";
            fila += "<td>" + nombre + "</td>";
            fila += "<td>" + laboratorio + "</td>";
            fila += "</tr>";

            tabla += fila;
         }

         tabla += "</table>";

         String plantilla = Files.readString(
            Path.of("src/main/java/eduardo/presentacion/plantillaHTML.txt")
         );

         plantilla = plantilla.replace("</ListaMedicinas>", tabla);

         Files.writeString(Path.of("salida.html"), plantilla);

         System.out.println("Archivo HTML generado correctamente: salida.html");

      } catch(Exception e) {
         String mensaje = "Error al generar archivos de salida HTML";
         throw new RuntimeException(mensaje, e);
      }
   }
}
