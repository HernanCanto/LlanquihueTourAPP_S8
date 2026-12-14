package app;

import ui.VentanaPrincipal;
import javax.swing.SwingUtilities;

/**
 * Clase principal que ejecuta la aplicación Llanquihue Tour (GUI).
 */
public class Main {
    public static void main(String[] args) {
        // Ejecución segura de la GUI en el hilo de Swing
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}
