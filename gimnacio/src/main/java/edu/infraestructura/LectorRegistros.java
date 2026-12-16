package edu.infraestructura;

import edu.dominio.DatoInvalidoException;
import edu.dominio.RegistroGimnasio;

import java.io.IOException;
import java.util.List;

public interface LectorRegistros {
    List<RegistroGimnasio> leer(String rutaArchivo) throws IOException, DatoInvalidoException;
}