package edu;

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class SelectorSalida {
    private final SalidaGimnasio salidaMensajes = new SalidaConsola();

    public SalidaGimnasio elegirSalida(Scanner scanner) throws IOException {
        salidaMensajes.emitir("\nElige el medio de salida (consola / log / html): ");
        String opcion = scanner.nextLine().trim().toLowerCase(Locale.ROOT);

        switch (opcion) {
            case "consola":
                return new SalidaConsola();
            case "log":
                salidaMensajes.emitir("Ruta/nombre del archivo log (ej. salida_gimnasio.log): ");
                String rutaLog = scanner.nextLine().trim();
                return new SalidaLog(rutaLog.isEmpty() ? "salida_gimnasio.log" : rutaLog);
            case "html":
                salidaMensajes.emitir("Ruta/nombre del archivo html (ej. salida_gimnasio.html): ");
                String rutaHtml = scanner.nextLine().trim();
                return new SalidaHtml(rutaHtml.isEmpty() ? "salida_gimnasio.html" : rutaHtml);
            default:
                throw new IOException("Medio de salida no soportado: " + opcion);
        }
    }
}