package edu;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class SalidaLog implements SalidaGimnasio {
    private final String archivoLog;

    public SalidaLog(String archivoLog) {
        this.archivoLog = archivoLog;
    }

    @Override
    public void emitir(String reporte) throws IOException {
        Files.writeString(Paths.get(archivoLog), reporte, StandardCharsets.UTF_8);
    }
}