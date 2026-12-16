package eduardo;

import eduardo.aplicacion.MedicinaRepositorioFactory;
import eduardo.aplicacion.MedicinaSalidaFactory;
import eduardo.dominio.Configuracion;
import eduardo.dominio.Medicina;
import eduardo.infraestructura.MedicinaRepositorio;
import eduardo.presentacion.MedicinaSalida;
import java.util.List;

public class App {
  public static void main(String[] args) {
    Configuracion config = new Configuracion(
        "TXT",
        "datos.txt",
        "HTML",
        "salida.html",
        "plantillaHTML.txt"
    );

    MedicinaRepositorio repo = MedicinaRepositorioFactory.get(
        config.getTipoArchivo(),
        config.getNombreArchivo()
    );
    List<Medicina> lista = repo.getAll();

    MedicinaSalida salida = MedicinaSalidaFactory.get(config.getTipoSalida());
    salida.show(lista);
  }
}