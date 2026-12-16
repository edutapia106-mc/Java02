package edu.dominio;

import edu.infraestructura.LectorJson;
import edu.infraestructura.LectorRegistros;
import edu.infraestructura.LectorTxt;
import edu.presentacion.SalidaGimnasio;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class Gimnasio {
    private final String nombre;
    private final ValidadorGimnasio validador;
    private SalidaGimnasio salida;
    private final List<RegistroGimnasio> registros;

    public Gimnasio(String nombre, ValidadorGimnasio validador, SalidaGimnasio salida) {
        this.nombre = nombre;
        this.validador = (validador != null) ? validador : new ValidadorGimnasio();
        this.salida = salida;
        this.registros = new ArrayList<>();
    }

    public void configurarSalida(SalidaGimnasio salida) {
        this.salida = salida;
    }

    public void cargarRegistros(String tipoArchivo, String rutaArchivo)
            throws IOException, DatoInvalidoException {
        if (tipoArchivo == null || tipoArchivo.trim().isEmpty()) {
            throw new DatoInvalidoException("Debe indicar el tipo de archivo (txt o json).");
        }
        LectorRegistros lector;
        String tipo = tipoArchivo.trim().toLowerCase(Locale.ROOT);
        if (tipo.equals("txt")) {
            lector = new LectorTxt(validador);
        } else if (tipo.equals("json")) {
            lector = new LectorJson(validador);
        } else {
            throw new DatoInvalidoException("Tipo de archivo no soportado: " + tipoArchivo + " (use txt o json).");
        }

        List<RegistroGimnasio> cargados = lector.leer(rutaArchivo);
        registros.clear();
        registros.addAll(cargados);
    }

    public List<RegistroGimnasio> obtenerRegistros() {
        return Collections.unmodifiableList(registros);
    }

    public double sumarPorEstadoPago(String estadoBuscado) throws DatoInvalidoException {
        String estadoValido = validador.validarEstadoPago(estadoBuscado);
        double total = 0.0;
        for (RegistroGimnasio r : registros) {
            if (r.getEstadoPago().equalsIgnoreCase(estadoValido)) {
                total += r.getMonto();
            }
        }
        return total;
    }

    public String construirReporte(double n1, double n2, int limiteTabla) throws DatoInvalidoException {
        double totalPagado = sumarPorEstadoPago("Pagado");
        double totalPendiente = sumarPorEstadoPago("Pendiente");

        StringBuilder sb = new StringBuilder();
        sb.append("==========================================================\n");
        sb.append("           REPORTE DEL SISTEMA - ").append(nombre.toUpperCase(Locale.ROOT)).append("\n");
        sb.append("==========================================================\n");
        for (RegistroGimnasio r : registros) {
            sb.append(r.formatearLinea()).append("\n");
        }
        sb.append("----------------------------------------------------------\n");
        sb.append(String.format(Locale.ROOT, "Total Pagado   : $%.2f%n", totalPagado));
        sb.append(String.format(Locale.ROOT, "Total Pendiente: $%.2f%n", totalPendiente));
        sb.append("----------------------------------------------------------\n");
        sb.append(String.format(Locale.ROOT, "Operaciones (%.2f y %.2f):%n", n1, n2));
        sb.append(String.format(Locale.ROOT, "  Suma: %.2f | Resta: %.2f | Multiplicacion: %.2f | ",
                (n1 + n2), (n1 - n2), (n1 * n2)));
        sb.append(n2 != 0 ? String.format(Locale.ROOT, "Division: %.2f%n", (n1 / n2)) : "Division: N/A (div por 0)\n");
        sb.append("Tabla de multiplicar del ").append((int) n1).append(":\n");
        for (int i = 1; i <= limiteTabla; i++) {
            sb.append(String.format(Locale.ROOT, "  %d x %d = %d%n", (int) n1, i, ((int) n1 * i)));
        }
        sb.append("==========================================================\n");
        return sb.toString();
    }

    public void emitirReporte(double n1, double n2, int limiteTabla)
            throws IOException, DatoInvalidoException {
        if (salida == null) {
            throw new DatoInvalidoException("No se ha configurado un canal de salida.");
        }
        String reporte = construirReporte(n1, n2, limiteTabla);
        salida.emitir(reporte);
    }
}