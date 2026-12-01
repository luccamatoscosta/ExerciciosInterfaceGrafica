import javax.swing.*;
import java.awt.*;

// Exercicio 2 - formula de bhaskara
public class Exercicio2Bhaskara extends JFrame {

    private JTextField txtA, txtB, txtC, txtX1, txtX2;

    public Exercicio2Bhaskara() {
        // config da janela
        setTitle("Fórmula de Bhaskara");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Fórmula de Bhaskara");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setBounds(65, 10, 200, 22);
        add(lblTitulo);

        JLabel lblEquacao = new JLabel("ax² + bx + c = 0");
        lblEquacao.setBounds(95, 32, 150, 18);
        add(lblEquacao);

        // entradas
        add(criarLabel("Valor de a", 30, 60));
        txtA = criarCampo(130, 60, true);
        add(criarLabel("Valor de b", 30, 90));
        txtB = criarCampo(130, 90, true);
        add(criarLabel("Valor de c", 30, 120));
        txtC = criarCampo(130, 120, true);

        JButton btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(30, 155, 220, 25);
        add(btnCalcular);

        // resultados (nao da pra editar)
        add(criarLabel("x'", 110, 195));
        txtX1 = criarCampo(130, 195, false);
        add(criarLabel("x''", 110, 225));
        txtX2 = criarCampo(130, 225, false);

        btnCalcular.addActionListener(e -> calcular());
    }

    private JLabel criarLabel(String texto, int x, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setBounds(x, y, 90, 22);
        return lbl;
    }

    private JTextField criarCampo(int x, int y, boolean editavel) {
        JTextField txt = new JTextField();
        txt.setBounds(x, y, 120, 22);
        txt.setEditable(editavel);
        add(txt);
        return txt;
    }

    private void calcular() {
        try {
            double a = Double.parseDouble(txtA.getText().replace(",", "."));
            double b = Double.parseDouble(txtB.getText().replace(",", "."));
            double c = Double.parseDouble(txtC.getText().replace(",", "."));

            // se a for 0 nao é equação do 2 grau
            if (a == 0) {
                JOptionPane.showMessageDialog(this, "O valor de a não pode ser 0 (não é equação do 2º grau).");
                return;
            }

            // calcula o delta
            double delta = (b * b) - (4 * a * c);

            // delta negativo nao tem raiz real
            if (delta < 0) {
                txtX1.setText("");
                txtX2.setText("");
                JOptionPane.showMessageDialog(this, "Delta negativo (" + delta + "): não existem raízes reais.");
                return;
            }

            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);

            txtX1.setText(formatar(x1));
            txtX2.setText(formatar(x2));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite valores numéricos válidos!");
        }
    }

    // pra mostrar 15 em vez de 15.0
    private String formatar(double valor) {
        if (valor == Math.floor(valor)) {
            return String.valueOf((long) valor);
        }
        return String.format("%.2f", valor);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio2Bhaskara().setVisible(true));
    }
}
