package eduardo;

import eduardo.aplicacion.MedicinaRepositorioFactory;
import eduardo.dominio.Medicina;
import eduardo.infraestructura.MedicinaRepositorio;
import eduardo.presentacion.MedicinaHTML;
import java.util.List;

public class App {
  public static void main(String[] args) {
    
    Configuracion config = Configuracion.get();

    MedicinaRepositorio repo = MedicinaRepositorioFactory.get(
				 config.getTipoArchivo(), 
				 config.getNombreArchivo()  );
    List<Medicina> lista = repo.getAll();

    MedicinaHTML html = new MedicinaHTML();
    html.show(lista);
  }
}