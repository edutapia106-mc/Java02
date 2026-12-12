package edu;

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
            throw new IOException("No existe el archivo TXT: " + rutaArchivo);
        }

        List<String> lineas = Files.readAllLines(path, StandardCharsets.UTF_8);
        List<RegistroGimnasio> registros = new ArrayList<>();

        for (int i = 0; i < lineas.size(); i++) {
            String linea = lineas.get(i).trim();
            if (linea.isEmpty() || linea.startsWith("#")) {
                continue;
            }
            // Formato esperado por linea: id|cliente|entrenador|membresia|precio|rutina|estadoPago
            String[] partes = linea.split("\\|");
            if (partes.length != 7) {
                throw new DatoInvalidoException(
                        "Error en linea " + (i + 1) + " del TXT: se esperan 7 campos separados por '|'."
                );
            }
            registros.add(validador.validarYConstruir(
                    partes[0], partes[1], partes[2], partes[3], partes[4], partes[5], partes[6]
            ));
        }

        if (registros.isEmpty()) {
            throw new DatoInvalidoException("El archivo TXT no contiene registros validos: " + rutaArchivo);
        }
        return registros;
    }
}