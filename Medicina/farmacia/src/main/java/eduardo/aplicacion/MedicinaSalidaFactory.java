package eduardo.aplicacion;

import eduardo.presentacion.MedicinaSalida;
import eduardo.presentacion.MedicinaConsola;
import eduardo.presentacion.MedicinaHTML;
import eduardo.presentacion.MedicinaVentana;

public class MedicinaSalidaFactory {

   // Métodos
   public MedicinaSalida get(String tipo) {

      switch(tipo) {
         case "Consola" -> {return new MedicinaConsola();}
         case "HTML"    -> {return new MedicinaHTML();}
         case "Ventana" -> {return new MedicinaVentana("Lista de Medicinas", 800, 600);}
         default        -> {throw new RuntimeException("Error al crear la salida");}
      }
   }
}
