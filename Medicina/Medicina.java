public class Medicina
{
  //Definición de atributos
  private String codigo;
  private String nombre;
  private String laboratorio;
  private String cantidad;
  private String precio;

  //Método constructor
  public Medicina (String codigo, String nombre, String laboratorio, String cantidad, String precio){
    this.codigo = codigo;
    this.nombre = nombre;
    this.laboratorio = laboratorio;
    this.cantidad = cantidad;
    this.precio = precio;
  }

  //Metodos para acceder a los atributos
  public String getCodigo(){
    return this.codigo;
  }
  
  public String getNombre(){
    return this.nombre;
  }

  public String getLaboratorio(){
    return this.laboratorio;
  }
  
  public String getCantidad(){
    return this.cantidad;
  }

  public String getPrecio(){
    return this.precio;
  }
}