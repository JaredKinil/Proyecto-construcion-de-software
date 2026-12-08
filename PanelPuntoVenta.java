import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Consumer;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Pestaña de punto de venta.
 * Permite consultar un libro por su ISBN, confirmar la venta y ver el historial de salidas.
 */
public class PanelPuntoVenta extends JPanel {

    // Gestor y acciones para avisar a la ventana principal
    private final Gestor gestor;
    private final Consumer<String> onEstadoCambiado;
    private final Runnable onInventarioActualizado;

    // Componentes de la pestaña
    private final JTextField txtIsbn = new JTextField();
    private final JLabel lblTitulo = new JLabel("Título: —");
    private final JLabel lblAutor = new JLabel("Autor: —");
    private final JLabel lblCopias = new JLabel("Copias disponibles: —");
    private final JTextArea txtHistorial = new JTextArea();

    /**
     * Crea la pestaña de venta.
     *
     * @param gestor gestor de libros
     * @param onEstadoCambiado acción para mostrar un mensaje en la barra de estado
     * @param onInventarioActualizado acción para refrescar la tabla de inventario
     */
    public PanelPuntoVenta(Gestor gestor, Consumer<String> onEstadoCambiado, Runnable onInventarioActualizado) {
        this.gestor = gestor;
        this.onEstadoCambiado = onEstadoCambiado;
        this.onInventarioActualizado = onInventarioActualizado;

        // Dos columnas: a la izquierda la venta y a la derecha el historial
        setLayout(new GridLayout(1, 2, 15, 0));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        add(crearPanelOperacion());
        add(crearPanelHistorial());
    }

    // Arma la parte izquierda: búsqueda por ISBN, datos del libro y botón de venta
    private JPanel crearPanelOperacion() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Despacho / Venta por ISBN"));

        // Campo para escribir el ISBN y botón Consultar
        JPanel filaIsbn = new JPanel(new BorderLayout(8, 8));
        filaIsbn.setBorder(new EmptyBorder(12, 12, 8, 12));
        filaIsbn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 68));

        JButton btnBuscar = new JButton("Consultar");
        btnBuscar.addActionListener(e -> consultarLibro());

        filaIsbn.add(new JLabel("Código ISBN:"), BorderLayout.NORTH);
        filaIsbn.add(txtIsbn, BorderLayout.CENTER);
        filaIsbn.add(btnBuscar, BorderLayout.EAST);

        // Datos del libro consultado
        JPanel panelDetalle = new JPanel(new GridLayout(3, 1, 5, 6));
        panelDetalle.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(8, 12, 8, 12),
                BorderFactory.createTitledBorder("Detalle del ejemplar")
        ));
        panelDetalle.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));
        lblCopias.setFont(new Font("SansSerif", Font.BOLD, 13));
        panelDetalle.add(lblTitulo);
        panelDetalle.add(lblAutor);
        panelDetalle.add(lblCopias);

        // Botón para confirmar la venta
        JButton btnVender = new JButton("Confirmar Venta / Descontar Copia");
        btnVender.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnVender.setBackground(new Color(39, 174, 96));
        btnVender.setForeground(Color.WHITE);
        btnVender.setFocusPainted(false);
        btnVender.addActionListener(e -> procesarVenta());

        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.add(btnVender);

        panel.add(filaIsbn);
        panel.add(panelDetalle);
        panel.add(panelBoton);
        return panel;
    }

    // Arma la parte derecha con el historial de salidas
    private JPanel crearPanelHistorial() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("Registro de Salidas / Ticket"));

        txtHistorial.setEditable(false);
        txtHistorial.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JButton btnLimpiar = new JButton("Limpiar historial");
        btnLimpiar.addActionListener(e -> txtHistorial.setText(""));

        panel.add(new JScrollPane(txtHistorial), BorderLayout.CENTER);
        panel.add(btnLimpiar, BorderLayout.SOUTH);
        return panel;
    }

    // Busca el libro con el ISBN escrito y muestra sus datos
    private void consultarLibro() {
        try {
            Libro libro = gestor.buscarPorIsbn(txtIsbn.getText().trim());
            mostrarDetalle(libro);
            onEstadoCambiado.accept("Libro localizado: " + libro.getTitulo());
        } catch (LibroNoEncontradoException ex) {
            limpiarDetalle();
            JOptionPane.showMessageDialog(this, ex.getMessage(), "No encontrado", JOptionPane.WARNING_MESSAGE);
            onEstadoCambiado.accept(ex.getMessage());
        }
    }

    // Registra la venta: descuenta una copia y la anota en el historial
    private void procesarVenta() {
        String isbn = txtIsbn.getText().trim();
        try {
            Libro libro = gestor.buscarPorIsbn(isbn);
            gestor.prestarLibro(isbn);
            mostrarDetalle(libro);

            // Se agrega la salida al historial con la hora
            String hora = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            txtHistorial.append(String.format("[%s] SALIDA -> %s | Restantes: %d%n",
                    hora, libro.getTitulo(), libro.getCopias()));

            // Se actualiza la tabla de inventario y la barra de estado
            onInventarioActualizado.run();
            onEstadoCambiado.accept("Salida registrada: " + libro.getTitulo());
        } catch (LibroNoEncontradoException ex) {
            // El ISBN no existe
            limpiarDetalle();
            JOptionPane.showMessageDialog(this, ex.getMessage(), "ISBN no encontrado", JOptionPane.ERROR_MESSAGE);
            onEstadoCambiado.accept(ex.getMessage());
        } catch (LibroNoDisponibleException ex) {
            // El libro ya no tiene copias
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin existencias", JOptionPane.WARNING_MESSAGE);
            onEstadoCambiado.accept(ex.getMessage());
        }
    }

    // Muestra los datos del libro en las etiquetas
    private void mostrarDetalle(Libro libro) {
        lblTitulo.setText("Título: " + libro.getTitulo());
        lblAutor.setText("Autor: " + libro.getAutor());
        lblCopias.setText("Copias disponibles: " + libro.getCopias());
    }

    // Regresa las etiquetas a su estado inicial
    private void limpiarDetalle() {
        lblTitulo.setText("Título: —");
        lblAutor.setText("Autor: —");
        lblCopias.setText("Copias disponibles: —");
    }
}