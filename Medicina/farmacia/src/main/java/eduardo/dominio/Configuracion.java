package eduardo.dominio;

public class Configuracion {

   private String tipoEntrada;
   private String tipoSalida;
   private String nombreArchivo;
   private String nombreArchivoHTML;
   private String nombrePlantillaHTML;
   private String DB_Database;
   private String DB_User;
   private String DB_Password;

   public Configuracion(
      String tipoEntrada,
      String nombreArchivo,
      String tipoSalida,
      String nombreArchivoHTML,
      String nombrePlantillaHTML
   ) {
      this(
         tipoEntrada,
         nombreArchivo,
         tipoSalida,
         nombreArchivoHTML,
         nombrePlantillaHTML,
         "",
         "",
         ""
      );
   }

   public Configuracion(
      String tipoEntrada,
      String nombreArchivo,
      String tipoSalida,
      String nombreArchivoHTML,
      String nombrePlantillaHTML,
      String DB_Database,
      String DB_User,
      String DB_Password
   ) {
      this.tipoEntrada = tipoEntrada;
      this.nombreArchivo = nombreArchivo;
      this.tipoSalida = tipoSalida;
      this.nombreArchivoHTML = nombreArchivoHTML;
      this.nombrePlantillaHTML = nombrePlantillaHTML;
      this.DB_Database = DB_Database;
      this.DB_User = DB_User;
      this.DB_Password = DB_Password;
   }

   public String getTipoEntrada() { return tipoEntrada; }
   public String getTipoArchivo() { return tipoEntrada; }
   public String getNombreArchivo() { return nombreArchivo; }
   public String getTipoSalida() { return tipoSalida; }
   public String getNombreArchivoHTML() { return nombreArchivoHTML; }
   public String getNombrePlantillaHTML() { return nombrePlantillaHTML; }
   public String getDB_Database() { return DB_Database; }
   public String getDB_User() { return DB_User; }
   public String getDB_Password() { return DB_Password; }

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