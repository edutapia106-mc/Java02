package edu;

import javax.swing.SwingUtilities;

public class AppSwing {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaGimnasio ventana = new VentanaGimnasio();
            ventana.setVisible(true);
        });
    }
}