package edu.presentacion;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

public class SalidaLog implements SalidaGimnasio {
    private final String rutaArchivo;

    public SalidaLog(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public void emitir(String reporte) throws IOException {
        String entrada = "[" + LocalDateTime.now() + "]\n" + reporte + "\n";
        Files.writeString(Paths.get(rutaArchivo), entrada,
                StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }
}