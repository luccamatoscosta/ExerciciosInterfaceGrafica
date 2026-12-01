import javax.swing.*;
import java.awt.*;

// Exercicio 3 - teorema de pitagoras (c² = a² + b²)
public class Exercicio3Pitagoras extends JFrame {

    private JTextField txtCatetoA, txtCatetoB;
    private JLabel lblResultado;

    public Exercicio3Pitagoras() {
        // config da janela
        setTitle("Teorema de Pitágoras");
        setSize(330, 240);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Teorema de Pitágoras  (c² = a² + b²)");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 13));
        lblTitulo.setBounds(30, 10, 280, 22);
        add(lblTitulo);

        JLabel lblA = new JLabel("Cateto a:");
        lblA.setBounds(40, 50, 80, 22);
        add(lblA);
        txtCatetoA = new JTextField();
        txtCatetoA.setBounds(130, 50, 120, 22);
        add(txtCatetoA);

        JLabel lblB = new JLabel("Cateto b:");
        lblB.setBounds(40, 85, 80, 22);
        add(lblB);
        txtCatetoB = new JTextField();
        txtCatetoB.setBounds(130, 85, 120, 22);
        add(txtCatetoB);

        JButton btnCalcular = new JButton("Calcular Hipotenusa");
        btnCalcular.setBounds(70, 120, 180, 25);
        add(btnCalcular);

        lblResultado = new JLabel("Hipotenusa (c): ");
        lblResultado.setFont(new Font("Arial", Font.BOLD, 14));
        lblResultado.setBounds(40, 160, 260, 25);
        add(lblResultado);

        btnCalcular.addActionListener(e -> calcular());
    }

    private void calcular() {
        try {
            double a = Double.parseDouble(txtCatetoA.getText().replace(",", "."));
            double b = Double.parseDouble(txtCatetoB.getText().replace(",", "."));

            if (a <= 0 || b <= 0) {
                JOptionPane.showMessageDialog(this, "Os catetos devem ser maiores que zero.");
                return;
            }

            // hipotenusa = raiz de a² + b²
            double c = Math.sqrt((a * a) + (b * b));

            lblResultado.setText(String.format("Hipotenusa (c): %.2f", c));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite valores numéricos válidos!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio3Pitagoras().setVisible(true));
    }
}
