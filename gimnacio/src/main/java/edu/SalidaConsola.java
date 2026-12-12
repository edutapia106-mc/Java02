package edu;

public class SalidaConsola implements SalidaGimnasio {
    @Override
    public void emitir(String reporte) {
        System.out.print(reporte);
    }
}