import javax.swing.*;
import java.awt.*;

// Exercicio 1 - calculadora com radio button
public class Calculadora extends JFrame {

    private JTextField txtN1, txtN2, txtResultado;
    private JRadioButton rbSoma, rbSubtracao, rbMultiplicacao, rbDivisao, rbResto;

    public Calculadora() {
        // config da janela
        setTitle("Calculadora");
        setSize(330, 340);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblN1 = new JLabel("N1");
        lblN1.setBounds(10, 10, 30, 22);
        add(lblN1);
        txtN1 = new JTextField();
        txtN1.setBounds(35, 10, 270, 22);
        add(txtN1);

        JLabel lblN2 = new JLabel("N2");
        lblN2.setBounds(10, 45, 30, 22);
        add(lblN2);
        txtN2 = new JTextField();
        txtN2.setBounds(35, 45, 270, 22);
        add(txtN2);

        // radio buttons das operacoes
        rbSoma = new JRadioButton("Soma (+)");
        rbSoma.setBounds(10, 80, 170, 22);
        rbSoma.setSelected(true);
        add(rbSoma);

        rbSubtracao = new JRadioButton("Subtração (-)");
        rbSubtracao.setBounds(10, 110, 170, 22);
        add(rbSubtracao);

        rbMultiplicacao = new JRadioButton("Multiplicação (*)");
        rbMultiplicacao.setBounds(10, 140, 170, 22);
        add(rbMultiplicacao);

        rbDivisao = new JRadioButton("Divisão (/)");
        rbDivisao.setBounds(10, 170, 170, 22);
        add(rbDivisao);

        rbResto = new JRadioButton("Resto (%)");
        rbResto.setBounds(10, 200, 170, 22);
        add(rbResto);

        // o ButtonGroup deixa marcar so um por vez
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbSoma);
        grupo.add(rbSubtracao);
        grupo.add(rbMultiplicacao);
        grupo.add(rbDivisao);
        grupo.add(rbResto);

        JButton btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(200, 80, 100, 28);
        add(btnCalcular);

        JLabel lblResultado = new JLabel("Resultado");
        lblResultado.setBounds(10, 240, 70, 22);
        add(lblResultado);
        txtResultado = new JTextField();
        txtResultado.setBounds(80, 240, 225, 22);
        txtResultado.setEditable(false);
        add(txtResultado);

        btnCalcular.addActionListener(e -> calcular());
    }

    private void calcular() {
        try {
            double n1 = Double.parseDouble(txtN1.getText().replace(",", "."));
            double n2 = Double.parseDouble(txtN2.getText().replace(",", "."));
            double resultado = 0;

            // ve qual operacao ta marcada
            if (rbSoma.isSelected()) {
                resultado = n1 + n2;
            } else if (rbSubtracao.isSelected()) {
                resultado = n1 - n2;
            } else if (rbMultiplicacao.isSelected()) {
                resultado = n1 * n2;
            } else if (rbDivisao.isSelected()) {
                if (n2 == 0) {
                    JOptionPane.showMessageDialog(this, "Não dá pra dividir por zero!");
                    return;
                }
                resultado = n1 / n2;
            } else if (rbResto.isSelected()) {
                if (n2 == 0) {
                    JOptionPane.showMessageDialog(this, "Não dá pra dividir por zero!");
                    return;
                }
                resultado = n1 % n2;
            }

            // resultado no JTextField
            txtResultado.setText(String.valueOf(resultado));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite valores numéricos válidos!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculadora().setVisible(true));
    }
}
