package eduardo.infraestructura;

import eduardo.dominio.Medicina;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

import com.google.gson.*;

import eduardo.infraestructura.MedicinaRepositorio;

public class MedicinaRepositorioJSON implements MedicinaRepositorio {
  // Atributos
  private String nombreArchivo;
  // Constructor
  public MedicinaRepositorioJSON(String nombreArchivo){
    this.nombreArchivo = nombreArchivo;
   }
  // Métodos
  @Override 
  public List<Medicina> getAll(){
   try{
    String contenido = Files.readString(Path.of(nombreArchivo));
    JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
    List<Medicina> lista = new ArrayList<>();

    for(JsonElement fila : datos){
      JsonObject campos = fila.getAsJsonObject();
	       
      String codigo = campos.get("codigo").getAsString();
      String nombre = campos.get("nombre").getAsString();
      String laboratorio = campos.get("laboratorio").getAsString();

      Medicina medicina = new Medicina(codigo, nombre, laboratorio);  
      lista.add(medicina);              
    }
    return lista;
   }
   catch (Exception e){
     throw new RuntimeException("Error lectura archivo JSON: ",e);
   }
 }
}