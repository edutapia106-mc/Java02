package edu;

import java.util.Locale;

public class ValidadorGimnasio {

    public RegistroGimnasio validarYConstruir(
            String idTexto,
            String cliente,
            String entrenador,
            String membresia,
            String precioTexto,
            String rutina,
            String estadoPago) throws DatoInvalidoException {

        int id;
        try {
            id = Integer.parseInt(idTexto.trim());
            if (id <= 0) {
                throw new DatoInvalidoException("El ID debe ser mayor que 0. Valor recibido: " + idTexto);
            }
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("El ID no es un numero entero valido: " + idTexto);
        }

        validarTextoObligatorio(cliente, "cliente");
        validarTextoObligatorio(entrenador, "entrenador");
        validarTextoObligatorio(membresia, "membresia");
        validarTextoObligatorio(rutina, "rutina");
        validarTextoObligatorio(estadoPago, "estadoPago");

        String estadoNormalizado = normalizarEstadoPago(estadoPago.trim());

        double precio;
        try {
            precio = Double.parseDouble(precioTexto.trim());
            if (precio <= 0) {
                throw new DatoInvalidoException("El precio debe ser mayor que 0 para el cliente " + cliente.trim());
            }
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("El precio no es un numero valido para el cliente " + cliente.trim() + ": " + precioTexto);
        }

        return new RegistroGimnasio(
                id,
                cliente.trim(),
                entrenador.trim(),
                membresia.trim(),
                precio,
                rutina.trim(),
                estadoNormalizado
        );
    }

    private void validarTextoObligatorio(String valor, String campo) throws DatoInvalidoException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DatoInvalidoException("El campo '" + campo + "' no puede estar vacio.");
        }
    }

    private String normalizarEstadoPago(String estado) throws DatoInvalidoException {
        String minuscula = estado.toLowerCase(Locale.ROOT);
        if ("pagado".equals(minuscula)) {
            return "Pagado";
        }
        if ("pendiente".equals(minuscula)) {
            return "Pendiente";
        }
        throw new DatoInvalidoException("Estado de pago invalido ('" + estado + "'). Solo se permite Pagado o Pendiente.");
    }
}