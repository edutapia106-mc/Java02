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
            throw new IOException("No se encontro el archivo JSON: " + rutaArchivo);
        }

        String contenido = Files.readString(path, StandardCharsets.UTF_8);
        List<RegistroGimnasio> lista = new ArrayList<>();

        Matcher objMatcher = Pattern.compile("\\{([^}]*)\\}").matcher(contenido);
        int indice = 0;
        while (objMatcher.find()) {
            indice++;
            String bloque = objMatcher.group(1);
            String id = extraerCampo(bloque, "idSocio", indice);
            String socio = extraerCampo(bloque, "nombreSocio", indice);
            String entrenador = extraerCampo(bloque, "entrenador", indice);
            String plan = extraerCampo(bloque, "plan", indice);
            String monto = extraerCampo(bloque, "monto", indice);
            String objetivo = extraerCampo(bloque, "objetivo", indice);
            String estado = extraerCampo(bloque, "estadoPago", indice);

            lista.add(validador.validarRegistro(id, socio, entrenador, plan, monto, objetivo, estado));
        }

        if (lista.isEmpty()) {
            throw new DatoInvalidoException("El archivo JSON no contiene registros validos.");
        }
        return lista;
    }

    private String extraerCampo(String bloque, String clave, int indice) throws DatoInvalidoException {
        Pattern p = Pattern.compile("\"" + clave + "\"\\s*:\\s*\"?([^\",}\\r\\n]+)\"?");
        Matcher m = p.matcher(bloque);
        if (!m.find()) {
            throw new DatoInvalidoException("Falta el campo '" + clave + "' en el objeto JSON #" + indice);
        }
        return m.group(1).trim();
    }
}