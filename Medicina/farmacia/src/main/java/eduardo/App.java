package eduardo;

import eduardo.dominio.Medicina;
import eduardo.dominio.Configuracion;
import eduardo.infraestructura.MedicinaRepositorio;
import eduardo.presentacion.MedicinaSalida;
import eduardo.aplicacion.ConfiguracionFactory;
import eduardo.aplicacion.MedicinaRepositorioFactory;
import eduardo.aplicacion.MedicinaSalidaFactory;

import java.util.List;

public class App {

   public static void main(String[] args) {

      Configuracion config = ConfiguracionFactory.get();

      MedicinaRepositorio repo = MedicinaRepositorioFactory.get(
         config.getTipoArchivo(),
         config.getNombreArchivo()
      );

      List<Medicina> lista = repo.getAll();

      MedicinaSalidaFactory factory = new MedicinaSalidaFactory();
      MedicinaSalida salida = factory.get(config.getTipoSalida());
      salida.show(lista);
   }
}