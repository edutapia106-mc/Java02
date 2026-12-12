package edu;

import java.io.IOException;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        SalidaGimnasio consola = new SalidaConsola();
        ValidadorGimnasio validador = new ValidadorGimnasio();
        SelectorSalida selectorSalida = new SelectorSalida();

        try (Scanner scanner = new Scanner(System.in)) {
            Gimnasio gimnasio = new Gimnasio("Gimnasio Central", validador, consola);

            consola.emitir("Tipo de archivo a leer (txt / json): ");
            String tipoArchivo = scanner.nextLine();

            consola.emitir("Nombre o ruta del archivo: ");
            String rutaArchivo = scanner.nextLine();

            gimnasio.cargarRegistros(tipoArchivo, rutaArchivo);

            consola.emitir("Ingresa un numero para raiz cuadrada y cubica: ");
            double numero = Double.parseDouble(scanner.nextLine().trim());

            consola.emitir("Ingresa la base para la potencia: ");
            double base = Double.parseDouble(scanner.nextLine().trim());

            consola.emitir("Ingresa el exponente para la potencia: ");
            double exponente = Double.parseDouble(scanner.nextLine().trim());

            SalidaGimnasio destino = selectorSalida.elegirSalida(scanner);
            gimnasio.configurarSalida(destino);
            gimnasio.emitirReporte(numero, base, exponente);

            if (!(destino instanceof SalidaConsola)) {
                consola.emitir("Reporte enviado correctamente al canal seleccionado.\n");
            }

        } catch (DatoInvalidoException e) {
            try {
                consola.emitir("Error de validacion de datos: " + e.getMessage() + "\n");
            } catch (IOException ignored) {
            }
        } catch (NumberFormatException e) {
            try {
                consola.emitir("Error de entrada numerica: ingresa valores numericos validos.\n");
            } catch (IOException ignored) {
            }
        } catch (IOException e) {
            try {
                consola.emitir("Error de entrada/salida: " + e.getMessage() + "\n");
            } catch (IOException ignored) {
            }
        } catch (Exception e) {
            try {
                consola.emitir("Error del sistema: " + e.getMessage() + "\n");
            } catch (IOException ignored) {
            }
        }
    }
}