import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Ventana principal del sistema.
 * Tiene un encabezado, dos pestañas (venta e inventario) y una barra de estado abajo.
 */
public class PuntoVentaGUI extends JFrame {

    // Etiqueta de la barra de estado donde se muestran los mensajes
    private final JLabel lblEstado;

    /**
     * Arma la ventana con sus paneles.
     *
     * @param gestor gestor de libros que usan las dos pestañas
     */
    public PuntoVentaGUI(Gestor gestor) {
        // Configuración básica de la ventana
        setTitle("Sistema Punto de Venta e Inventario - Librería");
        setSize(920, 580);
        setMinimumSize(new Dimension(820, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Encabezado con el título
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(new Color(33, 47, 61));
        panelHeader.setBorder(new EmptyBorder(12, 18, 12, 18));

        JLabel lblTitulo = new JLabel("Punto de Venta y Gestión de Inventario");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panelHeader.add(lblTitulo, BorderLayout.WEST);
        add(panelHeader, BorderLayout.NORTH);

        // Barra de estado en la parte de abajo
        lblEstado = new JLabel("Listo.");
        JPanel panelEstado = new JPanel(new BorderLayout());
        panelEstado.setBorder(new EmptyBorder(6, 15, 6, 15));
        panelEstado.setBackground(new Color(242, 244, 244));
        panelEstado.add(lblEstado, BorderLayout.WEST);
        add(panelEstado, BorderLayout.SOUTH);

        // Paneles de las pestañas
        PanelRegistroInventario panelInventario = new PanelRegistroInventario(gestor, this::actualizarEstado);
        // Al panel de venta se le pasa actualizarTabla para que el inventario se refresque después de cada venta
        PanelPuntoVenta panelVenta = new PanelPuntoVenta(gestor, this::actualizarEstado, panelInventario::actualizarTabla);

        // Pestañas
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("SansSerif", Font.BOLD, 13));
        tabbedPane.setBorder(new EmptyBorder(5, 12, 5, 12));
        tabbedPane.addTab("1. Punto de Venta (Salida)", panelVenta);
        tabbedPane.addTab("2. Registro e Inventario", panelInventario);

        add(tabbedPane, BorderLayout.CENTER);
    }

    // Cambia el mensaje de la barra de estado
    private void actualizarEstado(String mensaje) {
        lblEstado.setText(mensaje);
    }
}