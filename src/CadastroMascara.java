import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.text.ParseException;

// Exercicio 2 - campos com mascara (CEP, telefone, CPF e data)
public class CadastroMascara extends JFrame {

    private JFormattedTextField txtCep, txtTelefone, txtCpf, txtData;

    public CadastroMascara() {
        // config da janela
        setTitle("Cadastro");
        setSize(380, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // cria os campos com as mascaras
        txtCep = criarCampo("#####-###");
        txtTelefone = criarCampo("(##)####-####");
        txtCpf = criarCampo("#########-##");
        txtData = criarCampo("##/##/####");

        JLabel lblCep = new JLabel("CEP:");
        lblCep.setBounds(50, 30, 100, 22);
        add(lblCep);
        txtCep.setBounds(170, 30, 120, 22);
        add(txtCep);

        JLabel lblTelefone = new JLabel("Telefone:");
        lblTelefone.setBounds(50, 70, 100, 22);
        add(lblTelefone);
        txtTelefone.setBounds(170, 70, 120, 22);
        add(txtTelefone);

        JLabel lblCpf = new JLabel("CPF:");
        lblCpf.setBounds(50, 110, 100, 22);
        add(lblCpf);
        txtCpf.setBounds(170, 110, 120, 22);
        add(txtCpf);

        JLabel lblData = new JLabel("Data:");
        lblData.setBounds(50, 150, 100, 22);
        add(lblData);
        txtData.setBounds(170, 150, 120, 22);
        add(txtData);

        // botao pra mostrar os dados na janela de dialogo
        JButton btnExibir = new JButton("Exibir");
        btnExibir.setBounds(130, 200, 100, 25);
        add(btnExibir);

        btnExibir.addActionListener(e -> exibir());
    }

    // cria um JFormattedTextField com a mascara passada
    // # = so aceita numero, e o _ aparece nos espacos vazios
    private JFormattedTextField criarCampo(String mascara) {
        try {
            MaskFormatter formato = new MaskFormatter(mascara);
            formato.setPlaceholderCharacter('_');
            return new JFormattedTextField(formato);
        } catch (ParseException ex) {
            return new JFormattedTextField();
        }
    }

    private void exibir() {
        // mostra tudo que foi digitado
        JOptionPane.showMessageDialog(this,
                "CEP: " + txtCep.getText()
                + "\nTelefone: " + txtTelefone.getText()
                + "\nCPF: " + txtCpf.getText()
                + "\nData: " + txtData.getText(),
                "Dados digitados", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CadastroMascara().setVisible(true));
    }
}
