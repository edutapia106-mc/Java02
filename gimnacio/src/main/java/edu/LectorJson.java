package edu;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LectorJson implements LectorRegistros {

    private final ValidadorGimnasio validador;

    public LectorJson(ValidadorGimnasio validador) {
        this.validador = validador;
    }

    @Override
    public List<RegistroGimnasio> leer(String rutaArchivo) throws IOException, DatoInvalidoException {
        Path path = Paths.get(rutaArchivo);
        if (!Files.exists(path)) {
            throw new IOException("No existe el archivo JSON: " + rutaArchivo);
        }

        String contenido = Files.readString(path, StandardCharsets.UTF_8);
        Matcher bloqueMatcher = Pattern.compile("\\{([^}]*)\\}").matcher(contenido);
        List<RegistroGimnasio> registros = new ArrayList<>();

        int indice = 0;
        while (bloqueMatcher.find()) {
            indice++;
            String bloque = bloqueMatcher.group(1);
            registros.add(validador.validarYConstruir(
                    extraerCampo(bloque, "id", indice),
                    extraerCampo(bloque, "cliente", indice),
                    extraerCampo(bloque, "entrenador", indice),
                    extraerCampo(bloque, "membresia", indice),
                    extraerCampo(bloque, "precio", indice),
                    extraerCampo(bloque, "rutina", indice),
                    extraerCampo(bloque, "estadoPago", indice)
            ));
        }

        if (registros.isEmpty()) {
            throw new DatoInvalidoException("No se encontraron objetos JSON validos en: " + rutaArchivo);
        }
        return registros;
    }

    private String extraerCampo(String bloque, String campo, int indice) throws DatoInvalidoException {
        Matcher matcher = Pattern.compile("\"" + campo + "\"\\s*:\\s*\"?([^\",\\r\\n}]+)\"?").matcher(bloque);
        if (!matcher.find()) {
            throw new DatoInvalidoException("Falta el campo '" + campo + "' en el registro #" + indice);
        }
        return matcher.group(1).trim();
    }
}