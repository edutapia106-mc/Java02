package edu.dominio;

public class MembresiaTrimestral extends MembresiaGimnasio {
    private final double porcentajeDescuento;

    public MembresiaTrimestral(String idSocio, String nombreSocio, String entrenador,
                               double montoBase, String objetivo, String estadoPago,
                               double porcentajeDescuento) {
        super(idSocio, nombreSocio, entrenador, montoBase, objetivo, estadoPago);
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public String getTipoPlan() {
        return "Trimestral Plus";
    }

    @Override
    public double calcularMontoFinal() {
        double descuento = getMontoBase() * (porcentajeDescuento / 100.0);
        return Math.max(0.0, getMontoBase() - descuento);
    }

    @Override
    public String describirBeneficios() {
        return "Acceso completo + evaluacion fisica. Descuento aplicado: " + porcentajeDescuento + "%.";
    }
}