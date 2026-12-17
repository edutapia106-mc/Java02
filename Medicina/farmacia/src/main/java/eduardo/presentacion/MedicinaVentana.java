package eduardo.presentacion;

import eduardo.dominio.Medicina;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class MedicinaVentana implements MedicinaSalida {
  // Atributos
  private String titulo;
  private int largo;
  private int alto;

  // Constructores
  public MedicinaVentana(String titulo, int largo, int alto) {
    this.titulo = titulo;
    this.largo = largo;
    this.alto = alto;
  }

  // Métodos
  @Override
  public void show(List<Medicina> lista) {
    SwingUtilities.invokeLater(() -> dibujar(lista));
  }

  private void dibujar(List<Medicina> lista) {
    JFrame ventana = new JFrame(titulo);
    ventana.setSize(largo, alto);
    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    ventana.setLocationRelativeTo(null);
    ventana.setLayout(new BorderLayout(10, 10));

    // Formulario a la izquierda
    MedicinaFormulario formulario = new MedicinaFormulario();
    ventana.add(formulario.getPanel(), BorderLayout.WEST);

    // Tabla a la derecha (ocupa el centro restante)
    MedicinaTabla tabla = new MedicinaTabla(lista);
    ventana.add(tabla.getPanel(), BorderLayout.CENTER);

    ventana.setVisible(true);
  }
}