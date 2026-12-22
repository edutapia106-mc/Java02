package edu.presentacion;

import edu.dominio.ValidacionException;
import edu.infraestructura.RegistroGimnasioRepositorioDB;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class VentanaGimnasio extends JFrame {

    private final RegistroGimnasioRepositorioDB repositorio = new RegistroGimnasioRepositorioDB();

    private final JTextField txtIdSocio = new JTextField();
    private final JTextField txtNombreSocio = new JTextField();
    private final JTextField txtEntrenador = new JTextField();
    private final JComboBox<String> cbPlan = new JComboBox<>(new String[]{
        "Mensual Basica", "Trimestral Plus", "Semestral Pro", "Mensual VIP"
    });
    private final JTextField txtMonto = new JTextField();
    private final JTextField txtObjetivo = new JTextField();
    private final JComboBox<String> cbEstadoPago = new JComboBox<>(new String[]{
        "Pagado", "Pendiente"
    });

    private final DefaultTableModel modeloTabla = new DefaultTableModel(
        new String[]{
            "ID", "ID Socio", "Nombre Socio", "Entrenador",
            "Plan", "Monto", "Objetivo", "Estado Pago"
        }, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tablaRegistros = new JTable(modeloTabla);

    public VentanaGimnasio() {
        setTitle("Gestión Gimnasio - Persistencia MySQL (gimnaciobd)");
        setSize(980, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(crearPanelFormulario(), BorderLayout.NORTH);
        add(crearPanelTabla(), BorderLayout.CENTER);
        add(crearPanelBotones(), BorderLayout.SOUTH);

        cargarTabla();
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridLayout(4, 4, 8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("Datos del Registro"));

        panel.add(new JLabel("ID Socio:"));
        panel.add(txtIdSocio);
        panel.add(new JLabel("Nombre Socio:"));
        panel.add(txtNombreSocio);

        panel.add(new JLabel("Entrenador:"));
        panel.add(txtEntrenador);
        panel.add(new JLabel("Plan:"));
        panel.add(cbPlan);

        panel.add(new JLabel("Monto:"));
        panel.add(txtMonto);
        panel.add(new JLabel("Objetivo:"));
        panel.add(txtObjetivo);

        panel.add(new JLabel("Estado Pago:"));
        panel.add(cbEstadoPago);
        panel.add(new JLabel(""));
        panel.add(new JLabel(""));

        return panel;
    }

    private JScrollPane crearPanelTabla() {
        tablaRegistros.setFillsViewportHeight(true);
        JScrollPane scroll = new JScrollPane(tablaRegistros);
        scroll.setBorder(BorderFactory.createTitledBorder("Registros en MySQL (registros_gimnasio)"));
        return scroll;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));

        JButton btnGuardar = new JButton("Guardar");
        JButton btnActualizar = new JButton("Actualizar Tabla");
        JButton btnLimpiar = new JButton("Limpiar");

        btnGuardar.addActionListener(e -> guardarRegistro());
        btnActualizar.addActionListener(e -> cargarTabla());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        panel.add(btnLimpiar);
        panel.add(btnActualizar);
        panel.add(btnGuardar);

        return panel;
    }

    private void guardarRegistro() {
        try {
            String textoMonto = txtMonto.getText().trim().replace(",", ".");
            if (textoMonto.isEmpty()) {
                throw new ValidacionException("El monto es obligatorio.");
            }

            double monto;
            try {
                monto = Double.parseDouble(textoMonto);
            } catch (NumberFormatException ex) {
                throw new ValidacionException("El monto debe ser un número válido.");
            }

            repositorio.guardar(
                txtIdSocio.getText(),
                txtNombreSocio.getText(),
                txtEntrenador.getText(),
                cbPlan.getSelectedItem().toString(),
                monto,
                txtObjetivo.getText(),
                cbEstadoPago.getSelectedItem().toString()
            );

            JOptionPane.showMessageDialog(
                this,
                "Registro guardado correctamente en gimnaciobd.",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE
            );

            limpiarFormulario();
            cargarTabla();

        } catch (ValidacionException ex) {
            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Error de validación",
                JOptionPane.WARNING_MESSAGE
            );
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Error al guardar en MySQL: " + ex.getMessage(),
                "Error de base de datos",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void cargarTabla() {
        try {
            modeloTabla.setRowCount(0);
            List<String[]> registros = repositorio.listarTodos();
            for (String[] fila : registros) {
                modeloTabla.addRow(fila);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "No se pudieron cargar los registros: " + ex.getMessage(),
                "Error de conexión",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limpiarFormulario() {
        txtIdSocio.setText("");
        txtNombreSocio.setText("");
        txtEntrenador.setText("");
        txtMonto.setText("");
        txtObjetivo.setText("");
        cbPlan.setSelectedIndex(0);
        cbEstadoPago.setSelectedIndex(0);
        txtIdSocio.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaGimnasio().setVisible(true));
    }
}