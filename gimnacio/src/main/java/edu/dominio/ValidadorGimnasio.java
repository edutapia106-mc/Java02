package edu.dominio;

public class ValidadorGimnasio {

    public String validarTexto(String valor, String campo) throws DatoInvalidoException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DatoInvalidoException("El campo '" + campo + "' es obligatorio.");
        }
        return valor.trim();
    }

    public double validarMonto(String textoMonto) throws DatoInvalidoException {
        String limpio = validarTexto(textoMonto, "Monto");
        try {
            double monto = Double.parseDouble(limpio);
            if (monto <= 0) {
                throw new DatoInvalidoException("El monto debe ser mayor a 0.");
            }
            return monto;
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("El monto '" + textoMonto + "' no es un numero valido.");
        }
    }

    public String validarEstadoPago(String estado) throws DatoInvalidoException {
        String limpio = validarTexto(estado, "Estado de Pago");
        if (!limpio.equalsIgnoreCase("Pagado") && !limpio.equalsIgnoreCase("Pendiente")) {
            throw new DatoInvalidoException("Estado de pago invalido (use 'Pagado' o 'Pendiente'): " + limpio);
        }
        return limpio.substring(0, 1).toUpperCase() + limpio.substring(1).toLowerCase();
    }

    public RegistroGimnasio validarRegistro(String id, String socio, String entrenador,
                                            String plan, String montoTexto, String objetivo, String estado)
            throws DatoInvalidoException {
        return new RegistroGimnasio(
                validarTexto(id, "ID Socio"),
                validarTexto(socio, "Nombre Socio"),
                validarTexto(entrenador, "Entrenador"),
                validarTexto(plan, "Plan"),
                validarMonto(montoTexto),
                validarTexto(objetivo, "Objetivo"),
                validarEstadoPago(estado)
        );
    }
}