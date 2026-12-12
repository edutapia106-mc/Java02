package edu;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class SalidaHtml implements SalidaGimnasio {
    private final String archivoHtml;

    public SalidaHtml(String archivoHtml) {
        this.archivoHtml = archivoHtml;
    }

    @Override
    public void emitir(String reporte) throws IOException {
        String html = "<!DOCTYPE html>\n<html lang=\"es\">\n<head>\n<meta charset=\"UTF-8\">\n"
                + "<title>Reporte Gimnasio</title>\n"
                + "<style>body{font-family:Arial,sans-serif;margin:24px;}pre{background:#f4f4f4;padding:16px;border-radius:8px;}</style>\n"
                + "</head>\n<body>\n<h1>Reporte del Sistema de Gimnasio</h1>\n<pre>"
                + escaparHtml(reporte)
                + "</pre>\n</body>\n</html>";
        Files.writeString(Paths.get(archivoHtml), html, StandardCharsets.UTF_8);
    }

    private String escaparHtml(String texto) {
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}