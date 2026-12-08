import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Clase principal. Desde aquí se inicia el sistema.
 */
public class Main {
    public static void main(String[] args) {
        // La ventana se crea dentro de invokeLater, como se recomienda en Swing
        SwingUtilities.invokeLater(() -> {
            // Se usa la apariencia del sistema operativo
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Si no se puede, se queda la apariencia normal de Java
            }

            // Se crea el gestor y se cargan algunos libros de ejemplo
            Gestor gestor = new Gestor();
            cargarDatosIniciales(gestor);

            // Se abre la ventana principal
            PuntoVentaGUI ventana = new PuntoVentaGUI(gestor);
            ventana.setVisible(true);
        });
    }

    /**
     * Registra tres libros de ejemplo para que el sistema no empiece vacío.
     * El último se registra con 0 copias.
     *
     * @param gestor gestor donde se registran los libros
     */
    private static void cargarDatosIniciales(Gestor gestor) {
        gestor.registrarLibro(new Libro("978-0132350884", "Clean Code", "Robert C. Martin", 4));
        gestor.registrarLibro(new Libro("978-0201485677", "Refactoring", "Martin Fowler", 2));
        gestor.registrarLibro(new Libro("978-0134685991", "Effective Java", "Joshua Bloch", 0));
    }
}