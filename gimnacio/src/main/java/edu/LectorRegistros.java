package edu;

import java.io.IOException;
import java.util.List;

public interface LectorRegistros {
    List<RegistroGimnasio> leer(String rutaArchivo) throws IOException, DatoInvalidoException;
}