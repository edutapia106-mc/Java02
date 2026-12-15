package eduardo.aplicacion;

import eduardo.infraestructura.MedicinaRepositorio;
import eduardo.infraestructura.MedicinaRepositorioJSON;
import eduardo.infraestructura.MedicinaRepositorioTXT;

public class MedicinaRepositorioFactory {
  // Metodos
  public static MedicinaRepositorio get(String tipoArchivo, String nombreArchivo) {
    switch (tipoArchivo) {
      case "TXT" -> {
        return new MedicinaRepositorioTXT(nombreArchivo);
      }
      case "JSON" -> {
        return new MedicinaRepositorioJSON(nombreArchivo);
      }
      default -> {
        throw new RuntimeException("Error al crear el repositorio");
      }
    }
  }
}