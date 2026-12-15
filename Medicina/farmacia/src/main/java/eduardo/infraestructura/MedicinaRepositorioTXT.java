package eduardo.infraestructura;

import eduardo.dominio.Medicina;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

import eduardo.infraestructura.MedicinaRepositorio;

public class MedicinaRepositorioTXT implements MedicinaRepositorio {
   // Atributos
   private String nombreArchivo;
   // Constructor
   public MedicinaRepositorioTXT(String nombreArchivo){
     this.nombreArchivo = nombreArchivo;
   }
   // Métodos
   @Override
   public List<Medicina> getAll(){
    try{
     List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
     List<Medicina> lista = new ArrayList<>();
     for(String fila : datos){
        String[] campos = fila.split(";");
        String codigo = campos[0];
        String nombre = campos[1];
        String laboratorio = campos[2];

  	Medicina medicina = new Medicina(codigo, nombre, laboratorio);  
	lista.add(medicina);
       }
     return lista;
   }
   catch(Exception e){
     throw new RuntimeException("Error lectura archivo TXT: ", e);  
   }
  }
}