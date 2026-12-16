package edu.dominio;

import java.util.Locale;

public class RegistroGimnasio {
    private final String idSocio;
    private final String nombreSocio;
    private final String entrenador;
    private final String plan;
    private final double monto;
    private final String objetivo;
    private final String estadoPago;

    public RegistroGimnasio(String idSocio, String nombreSocio, String entrenador,
                            String plan, double monto, String objetivo, String estadoPago) {
        this.idSocio = idSocio;
        this.nombreSocio = nombreSocio;
        this.entrenador = entrenador;
        this.plan = plan;
        this.monto = monto;
        this.objetivo = objetivo;
        this.estadoPago = estadoPago;
    }

    public String getIdSocio() { return idSocio; }
    public String getNombreSocio() { return nombreSocio; }
    public String getEntrenador() { return entrenador; }
    public String getPlan() { return plan; }
    public double getMonto() { return monto; }
    public String getObjetivo() { return objetivo; }
    public String getEstadoPago() { return estadoPago; }

    public String formatearLinea() {
        return String.format(Locale.ROOT,
                "ID: %s | Socio: %s | Entrenador: %s | Plan: %s | Monto: $%.2f | Objetivo: %s | Estado: %s",
                idSocio, nombreSocio, entrenador, plan, monto, objetivo, estadoPago);
    }
}