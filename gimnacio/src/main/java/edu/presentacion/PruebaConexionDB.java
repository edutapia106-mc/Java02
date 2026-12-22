package edu.presentacion;

import edu.dominio.ValidacionException;
import edu.infraestructura.RegistroGimnasioRepositorioDB;
import java.sql.SQLException;
import java.util.List;

public class PruebaConexionDB {

    public static void main(String[] args) {
        RegistroGimnasioRepositorioDB repo = new RegistroGimnasioRepositorioDB();

        try {
            // Insertar un registro de prueba
            repo.guardar("S04", "Carlos Mendoza", "Ana Torres",
                    "Mensual VIP", 55.00, "Hipertrofia", "Pagado");
            System.out.println("Registro guardado con éxito en MySQL.");

            // Listar todos los registros
            List<String[]> lista = repo.listarTodos();
            for (String[] fila : lista) {
                System.out.println(String.join(" | ", fila));
            }

        } catch (ValidacionException e) {
            System.out.println("Error de validación: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error de base de datos: " + e.getMessage());
        }
    }
}