package eduardo.aplicacion;

import eduardo.dominio.Configuracion;
import eduardo.infraestructura.MedicinaRepositorio;
import eduardo.infraestructura.MedicinaRepositorioDB;
import eduardo.infraestructura.MedicinaRepositorioJSON;
import eduardo.infraestructura.MedicinaRepositorioTXT;

public class MedicinaRepositorioFactory {

    public static MedicinaRepositorio get(Configuracion config) {
        switch (config.getTipoEntrada()) {
            case "TXT" -> {
                return new MedicinaRepositorioTXT(config.getNombreArchivo());
            }
            case "JSON" -> {
                return new MedicinaRepositorioJSON(config.getNombreArchivo());
            }
            case "DB" -> {
                return new MedicinaRepositorioDB(
                        config.getDB_Database(),
                        config.getDB_User(),
                        config.getDB_Password()
                );
            }
            default -> throw new RuntimeException("Error al crear el repositorio");
        }
    }
}