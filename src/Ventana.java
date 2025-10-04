import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel principal;
    private JTextField txtNumero;
    private JButton btnPush;
    private JButton btnPop;
    private JButton btnPeek;
    private JLabel lblResultado;
    private JLabel lblContador;

    private Pila pila = new Pila();

    public Ventana() {
        // Botón Insertar
        btnPush.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int numero = Integer.parseInt(txtNumero.getText());
                    pila.push(numero);
                    lblResultado.setText("Se insertó: " + numero);
                    lblContador.setText("Cantidad: " + pila.size());
                    txtNumero.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(principal,
                            "Por favor ingrese solo números enteros",
                            "Error de Validación",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Botón Ver cima
        btnPeek.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int cima = pila.peek();
                    lblResultado.setText("Elemento en la cima: " + cima);
                } catch (Exception ex) {
                    lblResultado.setText(ex.getMessage());
                }
            }
        });

        // Botón Eliminar cima
        btnPop.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int eliminado = pila.pop();
                    lblResultado.setText("Se eliminó: " + eliminado);
                    lblContador.setText("Cantidad: " + pila.size());
                } catch (Exception ex) {
                    lblResultado.setText(ex.getMessage());
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Pila");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
