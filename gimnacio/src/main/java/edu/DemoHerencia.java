package edu;

import edu.dominio.MembresiaBasica;
import edu.dominio.MembresiaGimnasio;
import edu.dominio.MembresiaTrimestral;
import edu.dominio.MembresiaVip;

import java.util.List;

public class DemoHerencia {
    public static void main(String[] args) {
        List<MembresiaGimnasio> membresias = List.of(
                new MembresiaBasica("S01", "Andres Benitez", "Jorge Salazar", 35.00, "Cardio", "Pagado", 1),
                new MembresiaTrimestral("S02", "Maria Lopez", "Ana Torres", 90.00, "Tonificacion", "Pagado", 10.0),
                new MembresiaVip("S03", "Luis Vera", "Carlos Mendez", 240.00, "Fuerza", "Pendiente", 25.00)
        );

        for (MembresiaGimnasio m : membresias) {
            System.out.println(m.resumenHerencia());
        }
    }
}