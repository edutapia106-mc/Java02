package edu.infraestructura;

import edu.dominio.ValidacionException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RegistroGimnasioRepositorioDB {

    public void guardar(String idSocio, String nombreSocio, String entrenador,
                        String plan, double monto, String objetivo, String estadoPago)
            throws ValidacionException, SQLException {

        if (idSocio == null || idSocio.isBlank()) {
            throw new ValidacionException("El ID del socio es obligatorio.");
        }
        if (nombreSocio == null || nombreSocio.isBlank()) {
            throw new ValidacionException("El nombre del socio no puede estar vacío.");
        }
        if (monto <= 0) {
            throw new ValidacionException("El monto debe ser mayor a 0.");
        }
        if (estadoPago == null || (!estadoPago.equalsIgnoreCase("Pagado")
                && !estadoPago.equalsIgnoreCase("Pendiente"))) {
            throw new ValidacionException("El estado de pago debe ser 'Pagado' o 'Pendiente'.");
        }

        String sql = "INSERT INTO registros_gimnasio "
                   + "(id_socio, nombre_socio, entrenador, plan, monto, objetivo, estado_pago) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, idSocio.trim());
            ps.setString(2, nombreSocio.trim());
            ps.setString(3, entrenador.trim());
            ps.setString(4, plan.trim());
            ps.setDouble(5, monto);
            ps.setString(6, objetivo.trim());
            ps.setString(7, estadoPago.trim());
            ps.executeUpdate();
        }
    }

    public List<String[]> listarTodos() throws SQLException {
        List<String[]> registros = new ArrayList<>();
        String sql = "SELECT id, id_socio, nombre_socio, entrenador, plan, monto, objetivo, estado_pago "
                   + "FROM registros_gimnasio ORDER BY id ASC";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                registros.add(new String[]{
                    String.valueOf(rs.getInt("id")),
                    rs.getString("id_socio"),
                    rs.getString("nombre_socio"),
                    rs.getString("entrenador"),
                    rs.getString("plan"),
                    String.format("%.2f", rs.getDouble("monto")),
                    rs.getString("objetivo"),
                    rs.getString("estado_pago")
                });
            }
        }
        return registros;
    }
}