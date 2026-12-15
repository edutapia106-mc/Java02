package eduardo.dominio;

public class Medicina
{
   // Definición de atributos
   private String codigo ;
   private String nombre;
   private String laboratorio;

   // Método constructor
   public Medicina (String codigo, String nombre, String laboratorio){
      this.codigo = codigo;
      this.nombre = nombre;
      this.laboratorio = laboratorio;
   }

   // Métodos para acceder a los atributos
   public String getCodigo(){
      return this.codigo;
   }

   public String getNombre(){
      return this.nombre;
   }

   public String getLaboratorio(){
      return this.laboratorio;
   }
   

}