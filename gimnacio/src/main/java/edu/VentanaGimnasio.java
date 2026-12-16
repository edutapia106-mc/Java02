package edu;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Locale;

public class VentanaGimnasio extends JFrame {

    private final Gimnasio gimnasio;
    private final ValidadorGimnasio validador;

    private JTextField txtIdSocio;
    private JTextField txtNombreSocio;
    private JTextField txtEntrenador;
    private JComboBox<String> cmbPlan;
    private JTextField txtMonto;
    private JComboBox<String> cmbObjetivo;
    private JComboBox<String> cmbEstadoPago;
    private JComboBox<String> cmbCanalSalida;
    private JTextField txtArchivoDatos;
    private JTextArea txtAreaReporte;
    private JLabel lblTotales;

    public VentanaGimnasio() {
        this.validador = new ValidadorGimnasio();
        this.gimnasio = new Gimnasio("Gimnasio Central", validador, new SalidaConsola());
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("Sistema de Escritorio - Gimnasio Central (Taller I)");
        setSize(760, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel lblTitulo = new JLabel("GESTION Y COMPRA DE MEMBRESIAS - GIMNASIO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lblTitulo.setForeground(new Color(25, 65, 135));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // Panel de formulario
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Registro de Socio / Membresia"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fila 0: ID y Nombre
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        panelForm.add(new JLabel("ID Socio:"), gbc);
        txtIdSocio = new JTextField();
        gbc.gridx = 1; gbc.weightx = 0.3;
        panelForm.add(txtIdSocio, gbc);

        gbc.gridx = 2; gbc.weightx = 0.2;
        panelForm.add(new JLabel("Nombre Socio:"), gbc);
        txtNombreSocio = new JTextField();
        gbc.gridx = 3; gbc.weightx = 0.3;
        panelForm.add(txtNombreSocio, gbc);

        // Fila 1: Entrenador y Plan
        gbc.gridx = 0; gbc.gridy = 1;
        panelForm.add(new JLabel("Entrenador:"), gbc);
        txtEntrenador = new JTextField();
        gbc.gridx = 1;
        panelForm.add(txtEntrenador, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel("Plan / Paquete:"), gbc);
        cmbPlan = new JComboBox<>(new String[]{
            "Mensual Basica", "Trimestral Plus", "Semestral Pro", "Anual VIP"
        });
        gbc.gridx = 3;
        panelForm.add(cmbPlan, gbc);

        // Fila 2: Monto y Objetivo
        gbc.gridx = 0; gbc.gridy = 2;
        panelForm.add(new JLabel("Monto ($):"), gbc);
        txtMonto = new JTextField("35.00");
        gbc.gridx = 1;
        panelForm.add(txtMonto, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel("Objetivo:"), gbc);
        cmbObjetivo = new JComboBox<>(new String[]{
            "Cardio y Resistencia", "Fuerza y Potencia", "Perdida de Peso", "Tonificacion"
        });
        gbc.gridx = 3;
        panelForm.add(cmbObjetivo, gbc);

        // Fila 3: Estado de pago y Archivo TXT
        gbc.gridx = 0; gbc.gridy = 3;
        panelForm.add(new JLabel("Estado de Pago:"), gbc);
        cmbEstadoPago = new JComboBox<>(new String[]{"Pagado", "Pendiente"});
        gbc.gridx = 1;
        panelForm.add(cmbEstadoPago, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel("Archivo TXT:"), gbc);
        txtArchivoDatos = new JTextField("registros_swing.txt");
        gbc.gridx = 3;
        panelForm.add(txtArchivoDatos, gbc);

        // Fila 4: Canal de salida para reporte
        gbc.gridx = 0; gbc.gridy = 4;
        panelForm.add(new JLabel("Exportar Reporte:"), gbc);
        cmbCanalSalida = new JComboBox<>(new String[]{
            "Pantalla", "Archivo HTML (Abrir Navegador)", "Archivo LOG"
        });
        gbc.gridx = 1; gbc.gridwidth = 3;
        panelForm.add(cmbCanalSalida, gbc);
        gbc.gridwidth = 1;

        // Fila 5: Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        JButton btnRegistrar = new JButton("Registrar Compra");
        btnRegistrar.setBackground(new Color(30, 100, 210));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 12));

        JButton btnCargarArchivo = new JButton("Cargar TXT Existente");
        JButton btnGenerarReporte = new JButton("Generar Reporte");
        JButton btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnCargarArchivo);
        panelBotones.add(btnGenerarReporte);
        panelBotones.add(btnLimpiar);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 4;
        panelForm.add(panelBotones, gbc);

        // Area de salida
        txtAreaReporte = new JTextArea(14, 60);
        txtAreaReporte.setEditable(false);
        txtAreaReporte.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(txtAreaReporte);
        scroll.setBorder(BorderFactory.createTitledBorder("Registros y Reporte del Gimnasio"));

        JPanel panelCentro = new JPanel(new BorderLayout(8, 8));
        panelCentro.add(panelForm, BorderLayout.NORTH);
        panelCentro.add(scroll, BorderLayout.CENTER);
        panelPrincipal.add(panelCentro, BorderLayout.CENTER);

        lblTotales = new JLabel("Total Pagado: $0.00 | Total Pendiente: $0.00");
        lblTotales.setFont(new Font("Segoe UI", Font.BOLD, 13));
        panelPrincipal.add(lblTotales, BorderLayout.SOUTH);

        add(panelPrincipal);

        // Eventos
        btnRegistrar.addActionListener(e -> registrarNuevoSocio());
        btnCargarArchivo.addActionListener(e -> cargarDesdeArchivo());
        btnGenerarReporte.addActionListener(e -> emitirReporteSeleccionado());
        btnLimpiar.addActionListener(e -> limpiarCampos());
    }

    private void registrarNuevoSocio() {
        try {
            String id = validarNoVacio(txtIdSocio.getText(), "ID Socio");
            String nombre = validarNoVacio(txtNombreSocio.getText(), "Nombre Socio");
            String entrenador = validarNoVacio(txtEntrenador.getText(), "Entrenador");
            String plan = (String) cmbPlan.getSelectedItem();
            double monto = Double.parseDouble(txtMonto.getText().trim());
            if (monto <= 0) {
                throw new DatoInvalidoException("El monto debe ser mayor a 0.");
            }
            String objetivo = (String) cmbObjetivo.getSelectedItem();
            String estado = (String) cmbEstadoPago.getSelectedItem();
            String archivo = validarNoVacio(txtArchivoDatos.getText(), "Archivo TXT");

            String linea = String.format(Locale.ROOT, "%s|%s|%s|%s|%.2f|%s|%s%n",
                    id, nombre, entrenador, plan, monto, objetivo, estado);

            Files.writeString(Paths.get(archivo), linea, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);

            gimnasio.cargarRegistros("txt", archivo);
            actualizarVistaRegistros();

            JOptionPane.showMessageDialog(this,
                    "Membresia registrada y validada correctamente.",
                    "Registro Exitoso",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Ingresa un monto numerico valido (ejemplo: 35.00).",
                    "Error de Formato",
                    JOptionPane.WARNING_MESSAGE);
        } catch (DatoInvalidoException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error de Validacion",
                    JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al procesar el registro: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarDesdeArchivo() {
        try {
            String archivo = validarNoVacio(txtArchivoDatos.getText(), "Archivo TXT");
            gimnasio.cargarRegistros("txt", archivo);
            actualizarVistaRegistros();
            JOptionPane.showMessageDialog(this,
                    "Archivo cargado correctamente.",
                    "Carga Completa",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo cargar el archivo: " + ex.getMessage(),
                    "Error al Cargar",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void emitirReporteSeleccionado() {
        try {
            if (gimnasio.obtenerRegistros().isEmpty()) {
                throw new DatoInvalidoException("No hay registros cargados para generar el reporte.");
            }

            int opcion = cmbCanalSalida.getSelectedIndex();
            if (opcion == 1) {
                gimnasio.configurarSalida(new SalidaHtml("reporte_gimnasio_swing.html"));
            } else if (opcion == 2) {
                gimnasio.configurarSalida(new SalidaLog("reporte_gimnasio_swing.log"));
            } else {
                gimnasio.configurarSalida(new SalidaConsola());
            }

            gimnasio.emitirReporte(64, 2, 5);
            actualizarVistaRegistros();

            if (opcion == 1) {
                JOptionPane.showMessageDialog(this,
                        "Reporte HTML generado y abierto en el navegador.",
                        "Reporte HTML",
                        JOptionPane.INFORMATION_MESSAGE);
            } else if (opcion == 2) {
                JOptionPane.showMessageDialog(this,
                        "Reporte guardado en reporte_gimnasio_swing.log.",
                        "Reporte LOG",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void actualizarVistaRegistros() throws DatoInvalidoException {
        StringBuilder sb = new StringBuilder();
        sb.append("=== REGISTROS ACTUALES DEL GIMNASIO ===\n");
        for (RegistroGimnasio reg : gimnasio.obtenerRegistros()) {
            sb.append(reg.formatearLinea()).append("\n");
        }
        txtAreaReporte.setText(sb.toString());

        double pagado = gimnasio.sumarPorEstadoPago("Pagado");
        double pendiente = gimnasio.sumarPorEstadoPago("Pendiente");
        lblTotales.setText(String.format(Locale.ROOT,
                "Total Pagado: $%.2f | Total Pendiente: $%.2f", pagado, pendiente));
    }

    private String validarNoVacio(String valor, String campo) throws DatoInvalidoException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DatoInvalidoException("El campo '" + campo + "' es obligatorio.");
        }
        return valor.trim();
    }

    private void limpiarCampos() {
        txtIdSocio.setText("");
        txtNombreSocio.setText("");
        txtEntrenador.setText("");
        txtMonto.setText("35.00");
        cmbPlan.setSelectedIndex(0);
        cmbObjetivo.setSelectedIndex(0);
        cmbEstadoPago.setSelectedIndex(0);
        txtIdSocio.requestFocus();
    }
}