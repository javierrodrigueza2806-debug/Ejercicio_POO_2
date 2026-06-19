package Excepciones;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class VentanaCalculos extends JFrame {

    private JTextField campoNumero;
    private JLabel respuestaLogaritmo;
    private JLabel respuestaRaiz;

    public VentanaCalculos() {
        setTitle("Calculos numericos");
        setSize(450, 270);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JLabel titulo = new JLabel("LOGARITMO Y RAIZ CUADRADA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 5, 10, 5));

        JPanel parteCentral = new JPanel(new GridLayout(3, 2, 8, 12));
        parteCentral.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));

        campoNumero = new JTextField();
        respuestaLogaritmo = new JLabel("-");
        respuestaRaiz = new JLabel("-");

        parteCentral.add(new JLabel("Ingrese un numero:"));
        parteCentral.add(campoNumero);
        parteCentral.add(new JLabel("Logaritmo neperiano:"));
        parteCentral.add(respuestaLogaritmo);
        parteCentral.add(new JLabel("Raiz cuadrada:"));
        parteCentral.add(respuestaRaiz);

        JButton botonCalcular = new JButton("Calcular");
        JButton botonLimpiar = new JButton("Limpiar");
        JPanel parteBotones = new JPanel();
        parteBotones.add(botonCalcular);
        parteBotones.add(botonLimpiar);

        botonCalcular.addActionListener(e -> mostrarCalculos());
        campoNumero.addActionListener(e -> mostrarCalculos());
        botonLimpiar.addActionListener(e -> limpiar());

        add(titulo, BorderLayout.NORTH);
        add(parteCentral, BorderLayout.CENTER);
        add(parteBotones, BorderLayout.SOUTH);
    }

    private void mostrarCalculos() {
        try {
            String texto = campoNumero.getText().trim().replace(',', '.');
            double valor = Double.parseDouble(texto);

            double logaritmo = CalculosNumericos.calcularLogaritmoNeperiano(valor);
            double raiz = CalculosNumericos.calcularRaizCuadrada(valor);

            respuestaLogaritmo.setText(String.valueOf(logaritmo));
            respuestaRaiz.setText(String.valueOf(raiz));
        } catch (NumberFormatException errorEntrada) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese un numero valido.", "Error de entrada",
                    JOptionPane.ERROR_MESSAGE);
        } catch (ArithmeticException errorCalculo) {
            JOptionPane.showMessageDialog(this,
                    errorCalculo.getMessage(), "Error matematico",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            campoNumero.requestFocus();
        }
    }

    private void limpiar() {
        campoNumero.setText("");
        respuestaLogaritmo.setText("-");
        respuestaRaiz.setText("-");
        campoNumero.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaCalculos ventana = new VentanaCalculos();
            ventana.setVisible(true);
        });
    }
}
