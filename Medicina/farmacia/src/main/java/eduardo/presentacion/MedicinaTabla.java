package eduardo.presentacion;

import eduardo.dominio.Medicina;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class MedicinaTabla {

    // Atributos
    private JScrollPane panel;

    // Constructor
    public MedicinaTabla(List<Medicina> lista) {

        String[] columnas = {"Codigo", "Medicina", "Laboratorio"};

        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        if (lista != null) {
            for (Medicina medicina : lista) {

                Object[] fila = {
                    medicina.getCodigo(),
                    medicina.getNombre(),
                    medicina.getLaboratorio()
                };

                modelo.addRow(fila);
            }
        }

        // Construir la tabla
        JTable tabla = new JTable(modelo);
        this.panel = new JScrollPane(tabla);
    }

    // Métodos
    public JScrollPane getPanel() {
        return panel;
    }
}
