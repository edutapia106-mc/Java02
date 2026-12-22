package edu.dominio;

import java.util.Locale;

public class MembresiaGimnasio {
    private final String idSocio;
    private final String nombreSocio;
    private final String entrenador;
    private final double montoBase;
    private final String objetivo;
    private final String estadoPago;

    public MembresiaGimnasio(String idSocio, String nombreSocio, String entrenador,
                             double montoBase, String objetivo, String estadoPago) {
        this.idSocio = idSocio;
        this.nombreSocio = nombreSocio;
        this.entrenador = entrenador;
        this.montoBase = montoBase;
        this.objetivo = objetivo;
        this.estadoPago = estadoPago;
    }

    public String getIdSocio() { return idSocio; }
    public String getNombreSocio() { return nombreSocio; }
    public String getEntrenador() { return entrenador; }
    public double getMontoBase() { return montoBase; }
    public String getObjetivo() { return objetivo; }
    public String getEstadoPago() { return estadoPago; }

    public String getTipoPlan() {
        return "Membresia General";
    }

    public double calcularMontoFinal() {
        return montoBase;
    }

    public String describirBeneficios() {
        return "Acceso general a sala de pesas y cardio.";
    }

    public String resumenHerencia() {
        return String.format(Locale.ROOT,
                "[%s] Socio: %s (%s) | Entrenador: %s | Base: $%.2f | Final: $%.2f | %s",
                getTipoPlan(), nombreSocio, idSocio, entrenador,
                montoBase, calcularMontoFinal(), describirBeneficios());
    }
}