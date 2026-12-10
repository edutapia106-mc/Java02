package edu;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Gimnasio gimnasio = new Gimnasio("Gimnasio Central");
        gimnasio.cargarJsonDesdeRecurso("/gimnasio.json");
        gimnasio.mostrarRegistros();

        double totalPagado = gimnasio.sumarPorEstadoPago("Pagado");
        double totalPendiente = gimnasio.sumarPorEstadoPago("Pendiente");
        System.out.printf("%nTotal Pagado: $%.2f | Total Pendiente: $%.2f%n", totalPagado, totalPendiente);

        System.out.print("\nIngresa un numero para calcular raiz cuadrada y cubica: ");
        double numero = scanner.nextDouble();

        System.out.print("Ingresa la base para la potencia: ");
        double base = scanner.nextDouble();

        System.out.print("Ingresa el exponente para la potencia: ");
        double exponente = scanner.nextDouble();

        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Raiz cuadrada de " + numero + " = " + gimnasio.calcularRaizCuadrada(numero));
        System.out.println("Raiz cubica de " + numero + " = " + gimnasio.calcularRaizCubica(numero));
        System.out.println("Potencia (" + base + " ^ " + exponente + ") = " + gimnasio.calcularPotencia(base, exponente));

        scanner.close();
    }
}