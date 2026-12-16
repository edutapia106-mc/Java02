package edu.presentacion;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class SalidaHtml implements SalidaGimnasio {
    private final String rutaArchivo;

    public SalidaHtml(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public void emitir(String reporte) throws IOException {
        String html = "<!DOCTYPE html>\n<html lang=\"es\">\n<head>\n<meta charset=\"UTF-8\">\n"
                + "<title>Reporte Gimnasio</title>\n"
                + "<style>body{font-family:'Segoe UI',Arial,sans-serif;background:#f1f5f9;margin:24px;}"
                + ".card{max-width:760px;margin:auto;background:#fff;padding:24px;border-radius:10px;box-shadow:0 4px 12px rgba(0,0,0,0.08);}"
                + "h1{color:#1e3a8a;margin-top:0;}pre{background:#f8fafc;padding:16px;border-left:4px solid #2563eb;border-radius:6px;}</style>\n"
                + "</head>\n<body>\n<div class=\"card\">\n<h1>Reporte del Sistema de Gimnasio</h1>\n<pre>"
                + reporte.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                + "</pre>\n</div>\n</body>\n</html>";
        Files.writeString(Paths.get(rutaArchivo), html, StandardCharsets.UTF_8);
        File archivo = new File(rutaArchivo);
        new ProcessBuilder("cmd", "/c", "start", "", archivo.getAbsolutePath()).start();
    }
}