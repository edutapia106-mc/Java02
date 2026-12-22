package edu.dominio;

public class MembresiaVip extends MembresiaGimnasio {
    private final double recargoNutricion;

    public MembresiaVip(String idSocio, String nombreSocio, String entrenador,
                        double montoBase, String objetivo, String estadoPago,
                        double recargoNutricion) {
        super(idSocio, nombreSocio, entrenador, montoBase, objetivo, estadoPago);
        this.recargoNutricion = recargoNutricion;
    }

    @Override
    public String getTipoPlan() {
        return "Anual VIP";
    }

    @Override
    public double calcularMontoFinal() {
        return getMontoBase() + recargoNutricion;
    }

    @Override
    public String describirBeneficios() {
        return "Acceso 24/7 + plan nutricional + invitado mensual (recargo $" + recargoNutricion + ").";
    }
}