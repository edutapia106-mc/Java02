package edu;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class Gimnasio {

    private final String nombre;
    private final ValidadorGimnasio validador;
    private final ServicioGimnasio servicio;
    private SalidaGimnasio salida;

    public Gimnasio(String nombre) {
        this(nombre, new ValidadorGimnasio(), new SalidaConsola());
    }

    public Gimnasio(String nombre, ValidadorGimnasio validador, SalidaGimnasio salida) {
        this.nombre = validarNombreGimnasio(nombre);
        this.validador = (validador != null) ? validador : new ValidadorGimnasio();
        this.servicio = new ServicioGimnasio(this.nombre);
        this.salida = (salida != null) ? salida : new SalidaConsola();
    }

    private String validarNombreGimnasio(String nombreGimnasio) {
        if (nombreGimnasio == null || nombreGimnasio.trim().isEmpty()) {
            return "Gimnasio Sin Nombre";
        }
        return nombreGimnasio.trim();
    }

    public void configurarSalida(SalidaGimnasio nuevaSalida) {
        if (nuevaSalida == null) {
            throw new IllegalArgumentException("El medio de salida no puede ser nulo.");
        }
        this.salida = nuevaSalida;
    }

    public LectorRegistros crearLector(String tipoArchivo) throws DatoInvalidoException {
        if (tipoArchivo == null) {
            throw new DatoInvalidoException("Debes indicar el tipo de archivo (txt o json).");
        }
        switch (tipoArchivo.trim().toLowerCase(Locale.ROOT)) {
            case "txt":
                return new LectorTxt(validador);
            case "json":
                return new LectorJson(validador);
            default:
                throw new DatoInvalidoException("Tipo de archivo no soportado: '" + tipoArchivo + "'. Usa txt o json.");
        }
    }

    // Lee cualquier archivo .txt o .json sin importar su nombre
    public void cargarRegistros(String tipoArchivo, String rutaArchivo) throws Exception {
        LectorRegistros lector = crearLector(tipoArchivo);
        servicio.cargarDesdeLector(lector, rutaArchivo);
    }

    public List<RegistroGimnasio> obtenerRegistros() {
        return servicio.getRegistros();
    }

    // Emite los registros validados por el canal elegido (consola, log o html)
    public void emitirRegistros() throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== REGISTROS DE ").append(nombre.toUpperCase(Locale.ROOT)).append(" ===\n");
        for (RegistroGimnasio registro : servicio.getRegistros()) {
            sb.append(registro.formatearLinea()).append("\n");
        }
        salida.emitir(sb.toString());
    }

    // Emite un reporte completo con totales y operaciones matematicas por el canal elegido
    public void emitirReporte(double numero, double base, double exponente) throws IOException, DatoInvalidoException {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== REGISTROS DE ").append(nombre.toUpperCase(Locale.ROOT)).append(" ===\n");
        for (RegistroGimnasio registro : servicio.getRegistros()) {
            sb.append(registro.formatearLinea()).append("\n");
        }

        double totalPagado = sumarPorEstadoPago("Pagado");
        double totalPendiente = sumarPorEstadoPago("Pendiente");
        sb.append(String.format(Locale.ROOT, "%nTotal Pagado: $%.2f | Total Pendiente: $%.2f%n", totalPagado, totalPendiente));

        sb.append("\n=== OPERACIONES MATEMATICAS ===\n");
        sb.append("Raiz cuadrada de ").append(numero).append(" = ").append(calcularRaizCuadrada(numero)).append("\n");
        sb.append("Raiz cubica de ").append(numero).append(" = ").append(calcularRaizCubica(numero)).append("\n");
        sb.append("Potencia (").append(base).append(" ^ ").append(exponente).append(") = ")
          .append(calcularPotencia(base, exponente)).append("\n");

        salida.emitir(sb.toString());
    }

    // Metodo con retorno y parametro: evita repetir codigo sumando cualquier estado
    public double sumarPorEstadoPago(String estadoBuscado) throws DatoInvalidoException {
        if (estadoBuscado == null || estadoBuscado.trim().isEmpty()) {
            throw new DatoInvalidoException("El estado de pago a consultar no puede estar vacio.");
        }
        return servicio.sumarPorEstado(estadoBuscado.trim());
    }

    // 1. Raiz cuadrada con validacion de numero no negativo
    public double calcularRaizCuadrada(double numero) throws DatoInvalidoException {
        if (numero < 0) {
            throw new DatoInvalidoException("No se puede calcular raiz cuadrada real de un numero negativo: " + numero);
        }
        return Math.sqrt(numero);
    }

    // 2. Raiz cubica
    public double calcularRaizCubica(double numero) {
        return Math.cbrt(numero);
    }

    // 3. Potencia
    public double calcularPotencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }
}