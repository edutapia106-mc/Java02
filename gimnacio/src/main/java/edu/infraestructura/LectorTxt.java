package edu.infraestructura;

import edu.dominio.DatoInvalidoException;
import edu.dominio.RegistroGimnasio;
import edu.dominio.ValidadorGimnasio;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class LectorTxt implements LectorRegistros {
    private final ValidadorGimnasio validador;

    public LectorTxt(ValidadorGimnasio validador) {
        this.validador = validador;
    }

    @Override
    public List<RegistroGimnasio> leer(String rutaArchivo) throws IOException, DatoInvalidoException {
        Path path = Paths.get(rutaArchivo);
        if (!Files.exists(path)) {
            throw new IOException("No se encontro el archivo TXT: " + rutaArchivo);
        }

        List<String> lineas = Files.readAllLines(path, StandardCharsets.UTF_8);
        List<RegistroGimnasio> lista = new ArrayList<>();
        int numLinea = 0;

        for (String linea : lineas) {
            numLinea++;
            if (linea.trim().isEmpty()) {
                continue;
            }
            String[] partes = linea.split("\\|");
            if (partes.length != 7) {
                throw new DatoInvalidoException("Formato invalido en linea " + numLinea + " (se esperaban 7 campos separados por '|').");
            }
            lista.add(validador.validarRegistro(
                    partes[0], partes[1], partes[2], partes[3], partes[4], partes[5], partes[6]
            ));
        }
        return lista;
    }
}