import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ArregloUnidimensional extends JFrame {
    private int[] arreglo = new int[10];
    private JTextField txtNumero, txtPosicion;
    private JTextArea txtResultado;

    public ArregloUnidimensional() {
        setTitle("Arreglo Unidimensional");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Número:"));
        txtNumero = new JTextField(10);
        add(txtNumero);

        add(new JLabel("Posición (0-9):"));
        txtPosicion = new JTextField(10);
        add(txtPosicion);

        JButton btnAgregar = new JButton("Agregar Dato");
        JButton btnBorrar = new JButton("Borrar Dato");
        JButton btnLimpiar = new JButton("Limpiar Arreglo");
        JButton btnConsultar = new JButton("Consultar Arreglo");
        JButton btnPromedio = new JButton("Calcular Promedio");

        add(btnAgregar);
        add(btnBorrar);
        add(btnLimpiar);
        add(btnConsultar);
        add(btnPromedio);

        txtResultado = new JTextArea(10, 30);
        add(new JScrollPane(txtResultado));

        // Eventos
        btnAgregar.addActionListener(e -> agregarDato());
        btnBorrar.addActionListener(e -> borrarDato());
        btnLimpiar.addActionListener(e -> limpiarArreglo());
        btnConsultar.addActionListener(e -> consultarArreglo());
        btnPromedio.addActionListener(e -> calcularPromedio());
    }

    private void agregarDato() {
        try {
            int numero = Integer.parseInt(txtNumero.getText());
            int pos = Integer.parseInt(txtPosicion.getText());
            arreglo[pos] = numero;
            txtResultado.setText("Dato agregado correctamente.");
        } catch (Exception e) {
            txtResultado.setText("Error al agregar dato.");
        }
    }

    private void borrarDato() {
        try {
            int pos = Integer.parseInt(txtPosicion.getText());
            arreglo[pos] = 0;
            txtResultado.setText("Dato borrado.");
        } catch (Exception e) {
            txtResultado.setText("Error al borrar dato.");
        }
    }

    private void limpiarArreglo() {
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = 0;
        }
        txtResultado.setText("Arreglo limpiado.");
    }

    private void consultarArreglo() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arreglo.length; i++) {
            sb.append("Posición ").append(i).append(": ").append(arreglo[i]).append("\n");
        }
        txtResultado.setText(sb.toString());
    }

    private void calcularPromedio() {
        int suma = 0;
        int contador = 0;

        for (int num : arreglo) {
            if (num != 0) {
                suma += num;
                contador++;
            }
        }

        if (contador == 0) {
            txtResultado.setText("No hay datos para calcular promedio.");
        } else {
            double promedio = (double) suma / contador;
            txtResultado.setText("Promedio: " + promedio);
        }
    }

    public static void main(String[] args) {
    System.setProperty("sun.java2d.opengl", "false");
    System.setProperty("sun.java2d.d3d", "false");

    SwingUtilities.invokeLater(() -> new ArregloUnidimensional().setVisible(true));
}
}
