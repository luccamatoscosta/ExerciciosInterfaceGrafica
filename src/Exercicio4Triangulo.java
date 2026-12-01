import javax.swing.*;
import java.awt.*;

// Exercicio 4 - verifica o tipo do triangulo
public class Exercicio4Triangulo extends JFrame {

    private JTextField txtLado1, txtLado2, txtLado3;
    private JLabel lblResultado;

    public Exercicio4Triangulo() {
        // config da janela
        setTitle("Tipo de Triângulo");
        setSize(420, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lbl1 = new JLabel("Lado 1:");
        lbl1.setBounds(30, 20, 60, 22);
        add(lbl1);
        txtLado1 = new JTextField();
        txtLado1.setBounds(80, 20, 100, 22);
        add(txtLado1);

        JLabel lbl2 = new JLabel("Lado 2:");
        lbl2.setBounds(30, 55, 60, 22);
        add(lbl2);
        txtLado2 = new JTextField();
        txtLado2.setBounds(80, 55, 100, 22);
        add(txtLado2);

        JLabel lbl3 = new JLabel("Lado 3:");
        lbl3.setBounds(30, 90, 60, 22);
        add(lbl3);
        txtLado3 = new JTextField();
        txtLado3.setBounds(80, 90, 100, 22);
        add(txtLado3);

        JButton btnVerificar = new JButton("Verificar Tipo");
        btnVerificar.setBounds(30, 130, 150, 25);
        add(btnVerificar);

        lblResultado = new JLabel("");
        lblResultado.setBounds(210, 55, 200, 22);
        add(lblResultado);

        btnVerificar.addActionListener(e -> verificar());
    }

    private void verificar() {
        try {
            double l1 = Double.parseDouble(txtLado1.getText().replace(",", "."));
            double l2 = Double.parseDouble(txtLado2.getText().replace(",", "."));
            double l3 = Double.parseDouble(txtLado3.getText().replace(",", "."));

            // ve se da pra formar um triangulo com esses lados
            if (l1 <= 0 || l2 <= 0 || l3 <= 0
                    || l1 >= l2 + l3 || l2 >= l1 + l3 || l3 >= l1 + l2) {
                lblResultado.setText("Não forma um triângulo");
                return;
            }

            if (l1 == l2 && l2 == l3) {
                // 3 lados iguais
                lblResultado.setText("Triângulo Equilátero");
            } else if (l1 == l2 || l1 == l3 || l2 == l3) {
                // 2 lados iguais
                lblResultado.setText("Triângulo Isósceles");
            } else {
                // todos diferentes
                lblResultado.setText("Triângulo Escaleno");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite valores numéricos válidos!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio4Triangulo().setVisible(true));
    }
}
