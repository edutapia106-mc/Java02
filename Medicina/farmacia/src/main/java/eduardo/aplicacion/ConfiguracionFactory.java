package eduardo.aplicacion;

import eduardo.dominio.Configuracion;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;

public class ConfiguracionFactory {
   public static Configuracion get() {
      try {
         String contenido = Files.readString(Path.of("config.json"));
         JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

         for (JsonElement elemento : datos) {
            JsonObject campos = elemento.getAsJsonObject();

            return new Configuracion(
               campos.get("tipoArchivo").getAsString(),
               campos.get("nombreArchivo").getAsString(),
               campos.get("tipoSalida").getAsString(),
               campos.get("nombreArchivoHTML").getAsString(),
               campos.get("nombrePlantillaHTML").getAsString()
            );
         }

         throw new RuntimeException("config.json esta vacio.");

      } catch (Exception e) {
         String mensaje = "Error al leer el archivo de configuracion.";
         throw new RuntimeException(mensaje, e);
      }
   }
}