package edu.presentacion;

public class SalidaConsola implements SalidaGimnasio {
    @Override
    public void emitir(String reporte) {
        System.out.println(reporte);
    }
}