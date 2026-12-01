import javax.swing.*;
import java.awt.*;

// Exercicio 5 - calculo do IMC
public class Exercicio5IMC extends JFrame {

    private JTextField txtPeso, txtAltura;
    private JLabel lblImc, lblSituacao;

    public Exercicio5IMC() {
        // config da janela
        setTitle("Cálculo do IMC");
        setSize(340, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Calculadora de IMC");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setBounds(90, 10, 200, 22);
        add(lblTitulo);

        JLabel lblPeso = new JLabel("Peso (kg):");
        lblPeso.setBounds(40, 50, 90, 22);
        add(lblPeso);
        txtPeso = new JTextField();
        txtPeso.setBounds(140, 50, 120, 22);
        add(txtPeso);

        JLabel lblAltura = new JLabel("Altura (m):");
        lblAltura.setBounds(40, 85, 90, 22);
        add(lblAltura);
        txtAltura = new JTextField();
        txtAltura.setBounds(140, 85, 120, 22);
        add(txtAltura);

        JButton btnCalcular = new JButton("Calcular IMC");
        btnCalcular.setBounds(90, 120, 150, 25);
        add(btnCalcular);

        lblImc = new JLabel("IMC: ");
        lblImc.setFont(new Font("Arial", Font.BOLD, 14));
        lblImc.setBounds(40, 160, 260, 22);
        add(lblImc);

        lblSituacao = new JLabel("");
        lblSituacao.setFont(new Font("Arial", Font.BOLD, 14));
        lblSituacao.setBounds(40, 185, 280, 22);
        add(lblSituacao);

        btnCalcular.addActionListener(e -> calcular());
    }

    private void calcular() {
        try {
            double peso = Double.parseDouble(txtPeso.getText().replace(",", "."));
            double altura = Double.parseDouble(txtAltura.getText().replace(",", "."));

            if (peso <= 0 || altura <= 0) {
                JOptionPane.showMessageDialog(this, "Peso e altura devem ser maiores que zero.");
                return;
            }

            // imc = peso / altura²
            double imc = peso / (altura * altura);
            lblImc.setText(String.format("IMC: %.2f", imc));

            // classificacao
            if (imc < 18.5) {
                lblSituacao.setText("Abaixo do peso");
            } else if (imc < 25) {
                lblSituacao.setText("Peso ideal");
            } else {
                lblSituacao.setText("Acima do peso ideal");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite valores numéricos válidos! (ex.: altura 1,75)");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio5IMC().setVisible(true));
    }
}
