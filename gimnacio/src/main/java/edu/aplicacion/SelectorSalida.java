package edu.aplicacion;

import edu.dominio.DatoInvalidoException;
import edu.presentacion.SalidaConsola;
import edu.presentacion.SalidaGimnasio;
import edu.presentacion.SalidaHtml;
import edu.presentacion.SalidaLog;

import java.util.Locale;
import java.util.Scanner;

public class SelectorSalida {

    public SalidaGimnasio seleccionar(Scanner scanner) throws DatoInvalidoException {
        System.out.print("Elige medio de salida (consola / log / html): ");
        String opcion = scanner.nextLine().trim().toLowerCase(Locale.ROOT);

        switch (opcion) {
            case "consola":
                return new SalidaConsola();
            case "log":
                System.out.print("Nombre o ruta del archivo LOG (ej. gimnasio.log): ");
                String archivoLog = scanner.nextLine().trim();
                if (archivoLog.isEmpty()) {
                    throw new DatoInvalidoException("El nombre del archivo LOG no puede estar vacio.");
                }
                return new SalidaLog(archivoLog);
            case "html":
                System.out.print("Nombre o ruta del archivo HTML (ej. reporte_gimnasio.html): ");
                String archivoHtml = scanner.nextLine().trim();
                if (archivoHtml.isEmpty()) {
                    throw new DatoInvalidoException("El nombre del archivo HTML no puede estar vacio.");
                }
                return new SalidaHtml(archivoHtml);
            default:
                throw new DatoInvalidoException("Opcion de salida invalida: " + opcion + " (use consola, log o html).");
        }
    }
}