import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class VentanaEquipoMaraton extends JFrame {

    private JTextField txtNombreEquipo;
    private JTextField txtUniversidad;
    private JTextField txtLenguaje;
    private JTextField txtNombreProgramador;
    private JTextField txtApellidos;
    private JButton btnCrearEquipo;
    private JButton btnAgregar;
    private JLabel lblCantidad;
    private JTextArea areaResultado;

    private EquipoMaratonProgramacion equipo;

    public VentanaEquipoMaraton() {
        setTitle("Equipo para maraton de programacion");
        setSize(590, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JLabel titulo = new JLabel("MARATON DE PROGRAMACION", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 5, 10, 5));

        JPanel panelPrincipal = new JPanel(new GridLayout(2, 1, 10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
        panelPrincipal.add(crearPanelEquipo());
        panelPrincipal.add(crearPanelIntegrantes());

        JButton btnLimpiar = new JButton("Limpiar todo");
        btnLimpiar.addActionListener(e -> limpiarVentana());
        JPanel panelBotonFinal = new JPanel();
        panelBotonFinal.add(btnLimpiar);

        add(titulo, BorderLayout.NORTH);
        add(panelPrincipal, BorderLayout.CENTER);
        add(panelBotonFinal, BorderLayout.SOUTH);
    }

    private JPanel crearPanelEquipo() {
        JPanel panelEquipo = new JPanel(new GridLayout(4, 2, 8, 8));
        panelEquipo.setBorder(BorderFactory.createTitledBorder("Datos del equipo"));

        txtNombreEquipo = new JTextField();
        txtUniversidad = new JTextField();
        txtLenguaje = new JTextField();
        btnCrearEquipo = new JButton("Crear equipo");
        btnCrearEquipo.addActionListener(e -> crearEquipo());

        panelEquipo.add(new JLabel("Nombre del equipo:"));
        panelEquipo.add(txtNombreEquipo);
        panelEquipo.add(new JLabel("Universidad:"));
        panelEquipo.add(txtUniversidad);
        panelEquipo.add(new JLabel("Lenguaje de programacion:"));
        panelEquipo.add(txtLenguaje);
        panelEquipo.add(new JLabel(""));
        panelEquipo.add(btnCrearEquipo);

        return panelEquipo;
    }

    private JPanel crearPanelIntegrantes() {
        JPanel panelIntegrantes = new JPanel(new BorderLayout(8, 8));
        panelIntegrantes.setBorder(BorderFactory.createTitledBorder("Programadores"));

        JPanel panelDatos = new JPanel(new GridLayout(3, 2, 8, 8));
        txtNombreProgramador = new JTextField();
        txtApellidos = new JTextField();
        btnAgregar = new JButton("Agregar programador");
        btnAgregar.setEnabled(false);
        btnAgregar.addActionListener(e -> agregarProgramador());

        panelDatos.add(new JLabel("Nombre:"));
        panelDatos.add(txtNombreProgramador);
        panelDatos.add(new JLabel("Apellidos:"));
        panelDatos.add(txtApellidos);
        panelDatos.add(new JLabel(""));
        panelDatos.add(btnAgregar);

        lblCantidad = new JLabel("Primero cree el equipo");
        areaResultado = new JTextArea(5, 30);
        areaResultado.setEditable(false);

        panelIntegrantes.add(lblCantidad, BorderLayout.NORTH);
        panelIntegrantes.add(panelDatos, BorderLayout.CENTER);
        panelIntegrantes.add(new JScrollPane(areaResultado), BorderLayout.SOUTH);

        return panelIntegrantes;
    }

    private void crearEquipo() {
        String nombreEquipo = txtNombreEquipo.getText().trim();
        String universidad = txtUniversidad.getText().trim();
        String lenguaje = txtLenguaje.getText().trim();

        if (nombreEquipo.isEmpty() || universidad.isEmpty() || lenguaje.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe completar los datos del equipo.",
                    "Faltan datos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        equipo = new EquipoMaratonProgramacion(nombreEquipo, universidad, lenguaje);
        bloquearDatosEquipo(true);
        btnAgregar.setEnabled(true);
        lblCantidad.setText("Programadores registrados: 0 de 3");
        mostrarInformacionEquipo();
        txtNombreProgramador.requestFocus();
    }

    private void agregarProgramador() {
        try {
            String nombre = txtNombreProgramador.getText().trim();
            String apellidos = txtApellidos.getText().trim();

            EquipoMaratonProgramacion.validarCampo(nombre);
            EquipoMaratonProgramacion.validarCampo(apellidos);

            Programador programador = new Programador(nombre, apellidos);
            equipo.aniadir(programador);

            mostrarInformacionEquipo();
            lblCantidad.setText("Programadores registrados: "
                    + equipo.getTamanioEquipo() + " de 3");
            txtNombreProgramador.setText("");
            txtApellidos.setText("");

            if (equipo.estaLleno()) {
                btnAgregar.setEnabled(false);
                lblCantidad.setText("Equipo completo: 3 de 3");
                JOptionPane.showMessageDialog(this, "El equipo quedo completo.");
            } else {
                txtNombreProgramador.requestFocus();
            }
        } catch (Exception error) {
            JOptionPane.showMessageDialog(this, error.getMessage(),
                    "No se pudo agregar", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarInformacionEquipo() {
        String texto = "Equipo: " + equipo.getNombreEquipo() + "\n"
                + "Universidad: " + equipo.getUniversidad() + "\n"
                + "Lenguaje: " + equipo.getLenguajeProgramacion() + "\n\n"
                + "Integrantes:\n";

        for (int i = 0; i < equipo.getTamanioEquipo(); i++) {
            texto += (i + 1) + ". " + equipo.getProgramador(i) + "\n";
        }

        areaResultado.setText(texto);
    }

    private void bloquearDatosEquipo(boolean bloquear) {
        txtNombreEquipo.setEditable(!bloquear);
        txtUniversidad.setEditable(!bloquear);
        txtLenguaje.setEditable(!bloquear);
        btnCrearEquipo.setEnabled(!bloquear);
    }

    private void limpiarVentana() {
        equipo = null;
        txtNombreEquipo.setText("");
        txtUniversidad.setText("");
        txtLenguaje.setText("");
        txtNombreProgramador.setText("");
        txtApellidos.setText("");
        areaResultado.setText("");
        lblCantidad.setText("Primero cree el equipo");
        bloquearDatosEquipo(false);
        btnAgregar.setEnabled(false);
        txtNombreEquipo.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaEquipoMaraton ventana = new VentanaEquipoMaraton();
            ventana.setVisible(true);
        });
    }
}
