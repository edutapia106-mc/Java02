package edu;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Gimnasio {

    private String nombre;
    private List<String> registros;

    public Gimnasio(String nombre) {
        this.nombre = nombre;
        this.registros = new ArrayList<>();
    }

    // Lee el archivo JSON desde la ruta indicada
    public void cargarJsonDesdeRecurso(String rutaArchivo) {
        try {
            byte[] bytes = Files.readAllBytes(Paths.get(rutaArchivo));
            String contenido = new String(bytes, StandardCharsets.UTF_8);
            Matcher matcher = Pattern.compile("\\{([^}]+)\\}").matcher(contenido);
            registros.clear();
            while (matcher.find()) {
                registros.add(matcher.group(1));
            }
            System.out.println("Registros cargados: " + registros.size());
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo JSON (" + rutaArchivo + "): " + e.getMessage());
        }
    }

    private String obtenerValor(String bloque, String campo) {
        Matcher matcher = Pattern.compile("\"" + campo + "\"\\s*:\\s*\"?([^\",\\n]+)\"?").matcher(bloque);
        return matcher.find() ? matcher.group(1).trim() : "";
    }

    // Metodo void: muestra los registros
    public void mostrarRegistros() {
        System.out.println("\n=== REGISTROS DE " + nombre.toUpperCase() + " ===");
        for (String bloque : registros) {
            System.out.printf(
                "ID: %s | Cliente: %s | Entrenador: %s | Membresia: %s | Precio: $%s | Rutina: %s | Pago: %s%n",
                obtenerValor(bloque, "id"),
                obtenerValor(bloque, "cliente"),
                obtenerValor(bloque, "entrenador"),
                obtenerValor(bloque, "membresia"),
                obtenerValor(bloque, "precio"),
                obtenerValor(bloque, "rutina"),
                obtenerValor(bloque, "estadoPago")
            );
        }
    }

    // Metodo return con parametro: suma montos segun estado
    public double sumarPorEstadoPago(String estadoBuscado) {
        double suma = 0.0;
        for (String bloque : registros) {
            if (obtenerValor(bloque, "estadoPago").equalsIgnoreCase(estadoBuscado)) {
                suma += Double.parseDouble(obtenerValor(bloque, "precio"));
            }
        }
        return suma;
    }

    // 1. Raiz cuadrada
    public double calcularRaizCuadrada(double numero) {
        return Math.sqrt(numero);
    }

    // 2. Raiz cubica
    public double calcularRaizCubica(double numero) {
        return Math.cbrt(numero);
    }

    // 3. Potencia
    public double calcularPotencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }
}