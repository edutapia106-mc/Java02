public class Medicina {
  // Definición de atributos
  private String codigo;
  private String nombre;
  private String laboratorio;
  private int cantidad;
  private double precio;

  // Constructor de 3 campos (compatible con tu base actual)
  public Medicina(String codigo, String nombre, String laboratorio) {
    this.codigo = codigo;
    this.nombre = nombre;
    this.laboratorio = laboratorio;
    this.cantidad = 1;
    this.precio = 0.0;
  }

  // Constructor completo para Datos.txt (5 campos)
  public Medicina(String codigo, String nombre, String laboratorio, int cantidad, double precio) {
    this.codigo = codigo;
    this.nombre = nombre;
    this.laboratorio = laboratorio;
    this.cantidad = cantidad;
    this.precio = precio;
  }

  // Métodos para acceder a los atributos
  public String getCodigo() {
    return this.codigo;
  }

  public String getNombre() {
    return this.nombre;
  }

  public String getLaboratorio() {
    return this.laboratorio;
  }

  public int getCantidad() {
    return this.cantidad;
  }

  public double getPrecio() {
    return this.precio;
  }
}