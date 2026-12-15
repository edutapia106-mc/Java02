package eduardo.presentacion;

import eduardo.dominio.Medicina;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class MedicinaHTML implements MedicinaSalida {

  @Override
  public void show(List<Medicina> lista) {
    String tabla = "";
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
    try {
      String plantilla = Files.readString(Path.of("plantillaHTML.txt"), StandardCharsets.UTF_8);
      plantilla = plantilla.replace("</ListaMedicina>", tabla);
      Files.writeString(Path.of("salida.html"), plantilla, StandardCharsets.UTF_8);
    } catch (Exception e) {
      String mensaje = "Error al generar archivos de salida HTML";
      throw new RuntimeException(mensaje, e);
    }
  }
}