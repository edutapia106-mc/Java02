package edu.dominio;

public class MembresiaBasica extends MembresiaGimnasio {
    private final int mesesDuracion;

    public MembresiaBasica(String idSocio, String nombreSocio, String entrenador,
                           double montoBase, String objetivo, String estadoPago, int mesesDuracion) {
        super(idSocio, nombreSocio, entrenador, montoBase, objetivo, estadoPago);
        this.mesesDuracion = mesesDuracion;
    }

    public int getMesesDuracion() {
        return mesesDuracion;
    }

    @Override
    public String getTipoPlan() {
        return "Mensual Basica";
    }

    @Override
    public String describirBeneficios() {
        return super.describirBeneficios() + " Duracion: " + mesesDuracion + " mes(es).";
    }
}