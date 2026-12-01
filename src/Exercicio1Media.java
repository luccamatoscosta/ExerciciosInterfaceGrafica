import javax.swing.*;
import java.awt.*;

// Exercicio 1 - media de 4 notas
public class Exercicio1Media extends JFrame {

    private JTextField txtNota1, txtNota2, txtNota3, txtNota4;
    private JLabel lblResultado;

    public Exercicio1Media() {
        // config da janela
        setTitle("Média de Notas");
        setSize(320, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Cálculo da Média");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setBounds(90, 10, 200, 25);
        add(lblTitulo);

        // campos das notas
        add(criarLabel("Nota 1:", 40, 50));
        txtNota1 = criarCampo(120, 50);
        add(criarLabel("Nota 2:", 40, 80));
        txtNota2 = criarCampo(120, 80);
        add(criarLabel("Nota 3:", 40, 110));
        txtNota3 = criarCampo(120, 110);
        add(criarLabel("Nota 4:", 40, 140));
        txtNota4 = criarCampo(120, 140);

        JButton btnCalcular = new JButton("Calcular Média");
        btnCalcular.setBounds(80, 175, 150, 25);
        add(btnCalcular);

        lblResultado = new JLabel("Média: ");
        lblResultado.setFont(new Font("Arial", Font.BOLD, 14));
        lblResultado.setBounds(40, 210, 260, 25);
        add(lblResultado);

        // evento do botao
        btnCalcular.addActionListener(e -> calcular());
    }

    private JLabel criarLabel(String texto, int x, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setBounds(x, y, 70, 22);
        return lbl;
    }

    private JTextField criarCampo(int x, int y) {
        JTextField txt = new JTextField();
        txt.setBounds(x, y, 120, 22);
        add(txt);
        return txt;
    }

    private void calcular() {
        try {
            // pega as notas (o replace é para aceitar virgula)
            double n1 = Double.parseDouble(txtNota1.getText().replace(",", "."));
            double n2 = Double.parseDouble(txtNota2.getText().replace(",", "."));
            double n3 = Double.parseDouble(txtNota3.getText().replace(",", "."));
            double n4 = Double.parseDouble(txtNota4.getText().replace(",", "."));

            double media = (n1 + n2 + n3 + n4) / 4;

            lblResultado.setText(String.format("Média: %.2f", media));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite valores numéricos válidos!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio1Media().setVisible(true));
    }
}
