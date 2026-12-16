package eduardo.aplicacion;

import eduardo.presentacion.MedicinaConsola;
import eduardo.presentacion.MedicinaHTML;
import eduardo.presentacion.MedicinaSalida;
import eduardo.presentacion.MedicinaVentana;

public class MedicinaSalidaFactory {
  // Métodos
  public static MedicinaSalida get(String tipo) {
    return switch (tipo) {
      case "Consola" -> new MedicinaConsola();
      case "HTML" -> new MedicinaHTML();
      case "Ventana" -> new MedicinaVentana("Lista de Medicinas", 800, 600);
      default -> throw new RuntimeException("El tipo de salida no esta disponible");
    };
  }
}