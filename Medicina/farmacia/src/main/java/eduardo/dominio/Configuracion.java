package eduardo.dominio;

public class Configuracion {

   private String tipoArchivo;
   private String nombreArchivo;
   private String tipoSalida;
   private String nombreArchivoHTML;
   private String nombrePlantillaHTML;

   public Configuracion(
      String tipoArchivo,
      String nombreArchivo,
      String tipoSalida,
      String nombreArchivoHTML,
      String nombrePlantillaHTML
   ) {
      this.tipoArchivo = tipoArchivo;
      this.nombreArchivo = nombreArchivo;
      this.tipoSalida = tipoSalida;
      this.nombreArchivoHTML = nombreArchivoHTML;
      this.nombrePlantillaHTML = nombrePlantillaHTML;
   }

   public String getTipoArchivo() { return tipoArchivo; }
   public String getNombreArchivo() { return nombreArchivo; }
   public String getTipoSalida() { return tipoSalida; }
   public String getNombreArchivoHTML() { return nombreArchivoHTML; }
   public String getNombrePlantillaHTML() { return nombrePlantillaHTML; }

   public static Configuracion get() {
     return new Configuracion(
        "TXT",
        "datos.txt",
        "Ventana",
        "medicinas.html",
        "plantillaHTML.txt"
      );

   }
}
