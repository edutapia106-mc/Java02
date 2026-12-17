package eduardo.aplicacion;

import eduardo.infraestructura.MedicinaRepositorioTXT;
import eduardo.infraestructura.MedicinaRepositorioJSON; 
import eduardo.infraestructura.MedicinaRepositorio;

public class MedicinaRepositorioFactory{
   public static MedicinaRepositorio get(String tipo, String nombreArchivo){
      switch(tipo){
         case "TXT" -> {return new MedicinaRepositorioTXT(nombreArchivo);} 
         case "JSON" -> {return new MedicinaRepositorioJSON(nombreArchivo);} 
         default -> {throw new RuntimeException("Error al crear el repositorio");}

      }
   }   
}