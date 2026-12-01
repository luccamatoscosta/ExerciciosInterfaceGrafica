import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

// Exercicio 6 - conversor de temperatura
public class Exercicio6Temperatura extends JFrame {

    private JTextField txtCelsius, txtFahrenheit, txtKelvin;

    // formata com virgula (298,15)
    private final DecimalFormat formato =
            new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.forLanguageTag("pt-BR")));

    public Exercicio6Temperatura() {
        // config da janela
        setTitle("Conversor de Temperatura");
        setSize(360, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Conversor de Temperatura");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitulo.setForeground(new Color(30, 30, 160));
        lblTitulo.setBounds(85, 20, 220, 22);
        add(lblTitulo);

        add(criarLabel("Graus Celsius", 35, 75));
        txtCelsius = criarCampo(180, 75, true);

        add(criarLabel("Graus Fahrenheit", 35, 110));
        txtFahrenheit = criarCampo(180, 110, false);

        add(criarLabel("Graus Kelvin", 35, 145));
        txtKelvin = criarCampo(180, 145, false);

        JButton btnConverte = new JButton("Converte");
        btnConverte.setBounds(180, 200, 100, 25);
        add(btnConverte);

        btnConverte.addActionListener(e -> converter());
    }

    private JLabel criarLabel(String texto, int x, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Arial", Font.BOLD, 12));
        lbl.setBounds(x, y, 130, 22);
        return lbl;
    }

    private JTextField criarCampo(int x, int y, boolean editavel) {
        JTextField txt = new JTextField();
        txt.setBounds(x, y, 120, 22);
        txt.setEditable(editavel);
        add(txt);
        return txt;
    }

    private void converter() {
        try {
            double celsius = Double.parseDouble(txtCelsius.getText().replace(",", "."));

            // formulas
            double kelvin = celsius + 273.15;
            double fahrenheit = (celsius * 9 / 5) + 32;

            txtFahrenheit.setText(formato.format(fahrenheit));
            txtKelvin.setText(formato.format(kelvin));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite uma temperatura válida!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercicio6Temperatura().setVisible(true));
    }
}
