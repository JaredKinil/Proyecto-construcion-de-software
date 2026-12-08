import java.awt.*;
import java.util.function.Consumer;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

/**
 * Pestaña de registro e inventario.
 * Tiene el formulario para dar de alta libros y la tabla con el inventario actual.
 */
public class PanelRegistroInventario extends JPanel {

    // Gestor y acción para mostrar mensajes en la barra de estado
    private final Gestor gestor;
    private final Consumer<String> onEstadoCambiado;

    // Campos del formulario
    private final JTextField txtIsbn = new JTextField();
    private final JTextField txtTitulo = new JTextField();
    private final JTextField txtAutor = new JTextField();
    private final JSpinner spnCopias = new JSpinner(new SpinnerNumberModel(1, 0, 10000, 1));
    // Modelo de la tabla y etiqueta con el total de títulos
    private final DefaultTableModel modeloTabla;
    private final JLabel lblTotalTitulos = new JLabel("Total de títulos registrados: 0");

    /**
     * Crea la pestaña de registro e inventario.
     *
     * @param gestor gestor de libros
     * @param onEstadoCambiado acción para mostrar un mensaje en la barra de estado
     */
    public PanelRegistroInventario(Gestor gestor, Consumer<String> onEstadoCambiado) {
        this.gestor = gestor;
        this.onEstadoCambiado = onEstadoCambiado;

        setLayout(new BorderLayout(15, 0));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        // Columnas de la tabla. Las celdas no se pueden editar directamente
        modeloTabla = new DefaultTableModel(new String[]{"ISBN", "Título", "Autor", "Copias"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        add(crearPanelFormulario(), BorderLayout.WEST);
        add(crearPanelTabla(), BorderLayout.CENTER);
        // Se llena la tabla con los libros que ya existen
        actualizarTabla();
    }

    // Arma el formulario para registrar un libro nuevo
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setPreferredSize(new Dimension(300, 0));
        panel.setBorder(BorderFactory.createTitledBorder("Registrar Nuevo Libro"));

        // Configuración para acomodar los campos uno debajo del otro
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 4, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        gbc.gridy = 0; panel.add(new JLabel("ISBN:"), gbc);
        gbc.gridy = 1; panel.add(txtIsbn, gbc);
        gbc.gridy = 2; panel.add(new JLabel("Título:"), gbc);
        gbc.gridy = 3; panel.add(txtTitulo, gbc);
        gbc.gridy = 4; panel.add(new JLabel("Autor:"), gbc);
        gbc.gridy = 5; panel.add(txtAutor, gbc);
        gbc.gridy = 6; panel.add(new JLabel("Copias iniciales:"), gbc);
        gbc.gridy = 7; panel.add(spnCopias, gbc);

        // Botón para registrar el libro
        JButton btnRegistrar = new JButton("Registrar en Inventario");
        btnRegistrar.setBackground(new Color(41, 128, 185));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.addActionListener(e -> registrarLibro());

        gbc.gridy = 8;
        gbc.insets = new Insets(15, 10, 10, 10);
        panel.add(btnRegistrar, gbc);

        // Espacio vacío para que el formulario quede arriba
        gbc.gridy = 9;
        gbc.weighty = 1.0;
        panel.add(Box.createVerticalGlue(), gbc);

        return panel;
    }

    // Arma la tabla del inventario con el total de títulos y el botón Actualizar
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("Inventario Actual"));

        JTable tabla = new JTable(modeloTabla);
        tabla.setRowHeight(25);

        JButton btnRefrescar = new JButton("Actualizar");
        btnRefrescar.addActionListener(e -> actualizarTabla());

        JPanel pie = new JPanel(new BorderLayout());
        pie.add(lblTotalTitulos, BorderLayout.WEST);
        pie.add(btnRefrescar, BorderLayout.EAST);

        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        panel.add(pie, BorderLayout.SOUTH);
        return panel;
    }

    // Toma los datos del formulario y registra el libro
    private void registrarLibro() {
        try {
            // Libro revisa los datos al crearse; si algo está mal lanza IllegalArgumentException
            Libro libro = new Libro(
                    txtIsbn.getText().trim(),
                    txtTitulo.getText().trim(),
                    txtAutor.getText().trim(),
                    (Integer) spnCopias.getValue()
            );
            gestor.registrarLibro(libro);

            // Se limpia el formulario para el siguiente registro
            txtIsbn.setText("");
            txtTitulo.setText("");
            txtAutor.setText("");
            spnCopias.setValue(1);

            actualizarTabla();
            onEstadoCambiado.accept("Libro registrado: " + libro.getTitulo());
        } catch (IllegalArgumentException ex) {
            // Se avisa al usuario qué dato está mal
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Datos inválidos", JOptionPane.WARNING_MESSAGE);
            onEstadoCambiado.accept("Error: " + ex.getMessage());
        }
    }

    // Vuelve a cargar la tabla con los libros del gestor y actualiza el total
    public final void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Libro libro : gestor.obtenerLibros()) {
            modeloTabla.addRow(new Object[]{libro.getIsbn(), libro.getTitulo(), libro.getAutor(), libro.getCopias()});
        }
        lblTotalTitulos.setText("Total de títulos registrados: " + gestor.cantidadLibros());
    }
}