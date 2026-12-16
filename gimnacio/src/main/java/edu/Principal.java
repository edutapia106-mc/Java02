package edu;

import edu.aplicacion.SelectorSalida;
import edu.aplicacion.ServicioGimnasio;
import edu.dominio.DatoInvalidoException;
import edu.dominio.Gimnasio;
import edu.dominio.ValidadorGimnasio;
import edu.presentacion.SalidaConsola;
import edu.presentacion.SalidaGimnasio;

import java.io.IOException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ValidadorGimnasio validador = new ValidadorGimnasio();
            Gimnasio gimnasio = new Gimnasio("Gimnasio Central", validador, new SalidaConsola());
            ServicioGimnasio servicio = new ServicioGimnasio(gimnasio);
            SelectorSalida selector = new SelectorSalida();

            System.out.print("Tipo de archivo (txt / json): ");
            String tipo = scanner.nextLine().trim();

            System.out.print("Nombre o ruta del archivo: ");
            String ruta = scanner.nextLine().trim();

            System.out.print("Ingresa el primer numero: ");
            double n1 = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Ingresa el segundo numero: ");
            double n2 = Double.parseDouble(scanner.nextLine().trim());

            SalidaGimnasio salida = selector.seleccionar(scanner);
            servicio.ejecutarFlujo(tipo, ruta, n1, n2, 5, salida);

            System.out.println("Proceso completado correctamente.");
        } catch (NumberFormatException e) {
            System.err.println("Error de formato numerico: ingresa numeros validos.");
        } catch (DatoInvalidoException | IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}