package edu;

public class RegistroGimnasio {
    private final int id;
    private final String cliente;
    private final String entrenador;
    private final String membresia;
    private final double precio;
    private final String rutina;
    private final String estadoPago;

    public RegistroGimnasio(
            int id,
            String cliente,
            String entrenador,
            String membresia,
            double precio,
            String rutina,
            String estadoPago) {
        this.id = id;
        this.cliente = cliente;
        this.entrenador = entrenador;
        this.membresia = membresia;
        this.precio = precio;
        this.rutina = rutina;
        this.estadoPago = estadoPago;
    }

    public int getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public String getEntrenador() {
        return entrenador;
    }

    public String getMembresia() {
        return membresia;
    }

    public double getPrecio() {
        return precio;
    }

    public String getRutina() {
        return rutina;
    }

    public String getEstadoPago() {
        return estadoPago;
    }

    public String formatearLinea() {
        return String.format(
                "ID: %d | Cliente: %s | Entrenador: %s | Membresia: %s | Precio: $%.2f | Rutina: %s | Pago: %s",
                id, cliente, entrenador, membresia, precio, rutina, estadoPago
        );
    }
}