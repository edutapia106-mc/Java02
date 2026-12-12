package edu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ServicioGimnasio {

    private final String nombreGimnasio;
    private final List<RegistroGimnasio> registros = new ArrayList<>();

    public ServicioGimnasio(String nombreGimnasio) {
        this.nombreGimnasio = nombreGimnasio;
    }

    public void cargarDesdeLector(LectorRegistros lector, String rutaArchivo) throws Exception {
        List<RegistroGimnasio> cargados = lector.leer(rutaArchivo);
        registros.clear();
        registros.addAll(cargados);
    }

    public String getNombreGimnasio() {
        return nombreGimnasio;
    }

    public List<RegistroGimnasio> getRegistros() {
        return Collections.unmodifiableList(registros);
    }

    public double sumarPorEstado(String estadoBuscado) {
        double total = 0.0;
        for (RegistroGimnasio r : registros) {
            if (r.getEstadoPago().equalsIgnoreCase(estadoBuscado)) {
                total += r.getPrecio();
            }
        }
        return total;
    }

    public double calcularRaizCuadrada(double numero) throws DatoInvalidoException {
        if (numero < 0) {
            throw new DatoInvalidoException("No se puede calcular raiz cuadrada real de un numero negativo: " + numero);
        }
        return Math.sqrt(numero);
    }

    public double calcularRaizCubica(double numero) {
        return Math.cbrt(numero);
    }

    public double calcularPotencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }
}