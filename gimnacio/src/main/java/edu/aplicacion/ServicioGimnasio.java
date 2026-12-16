package edu.aplicacion;

import edu.dominio.DatoInvalidoException;
import edu.dominio.Gimnasio;
import edu.presentacion.SalidaGimnasio;

import java.io.IOException;

public class ServicioGimnasio {
    private final Gimnasio gimnasio;

    public ServicioGimnasio(Gimnasio gimnasio) {
        this.gimnasio = gimnasio;
    }

    public void ejecutarFlujo(String tipoArchivo, String rutaArchivo,
                              double n1, double n2, int limiteTabla,
                              SalidaGimnasio salida)
            throws IOException, DatoInvalidoException {
        gimnasio.configurarSalida(salida);
        gimnasio.cargarRegistros(tipoArchivo, rutaArchivo);
        gimnasio.emitirReporte(n1, n2, limiteTabla);
    }
}