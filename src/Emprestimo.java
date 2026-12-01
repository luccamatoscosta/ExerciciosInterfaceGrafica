import javax.swing.*;
import java.awt.*;

// Exercicio 4 - emprestimo de livro
public class Emprestimo extends JFrame {

    private JComboBox<String> cbLivros;
    private JTextField txtNome, txtRm, txtClasse;

    public Emprestimo() {
        // config da janela
        setTitle("Empréstimo");
        setSize(420, 330);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Empréstimo");
        lblTitulo.setFont(new Font("Arial", Font.PLAIN, 18));
        lblTitulo.setForeground(Color.RED);
        lblTitulo.setBounds(155, 15, 150, 25);
        add(lblTitulo);

        JLabel lblLivro = new JLabel("Livro:");
        lblLivro.setFont(new Font("Arial", Font.BOLD, 16));
        lblLivro.setBounds(30, 60, 80, 25);
        add(lblLivro);

        // lista de livros
        String[] livros = {"Dom Casmurro", "O Cortiço", "Memórias Póstumas de Brás Cubas",
                "Iracema", "Senhora", "O Alienista"};
        cbLivros = new JComboBox<>(livros);
        cbLivros.setBounds(110, 60, 260, 25);
        add(cbLivros);

        JLabel lblNome = new JLabel("Nome");
        lblNome.setFont(new Font("Arial", Font.BOLD, 14));
        lblNome.setBounds(30, 105, 70, 22);
        add(lblNome);
        txtNome = new JTextField();
        txtNome.setBounds(110, 105, 260, 22);
        add(txtNome);

        JLabel lblRm = new JLabel("RM");
        lblRm.setFont(new Font("Arial", Font.BOLD, 14));
        lblRm.setBounds(30, 140, 70, 22);
        add(lblRm);
        txtRm = new JTextField();
        txtRm.setBounds(110, 140, 120, 22);
        add(txtRm);

        JLabel lblClasse = new JLabel("Classe");
        lblClasse.setFont(new Font("Arial", Font.BOLD, 14));
        lblClasse.setBounds(30, 175, 70, 22);
        add(lblClasse);
        txtClasse = new JTextField();
        txtClasse.setBounds(110, 175, 260, 22);
        add(txtClasse);

        JButton btnEmprestar = new JButton("Emprestar");
        btnEmprestar.setBounds(150, 230, 110, 28);
        add(btnEmprestar);

        btnEmprestar.addActionListener(e -> emprestar());
    }

    private void emprestar() {
        String livro = (String) cbLivros.getSelectedItem();
        String nome = txtNome.getText();
        String rm = txtRm.getText();
        String classe = txtClasse.getText();

        // nao deixa campo vazio
        if (nome.isEmpty() || rm.isEmpty() || classe.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return;
        }

        // RM tem que ser numero
        try {
            Integer.parseInt(rm);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "O RM tem que ser um número!");
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Livro: " + livro
                + "\nAluno: " + nome
                + "\nRM: " + rm
                + "\nClasse: " + classe,
                "Empréstimo realizado", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Emprestimo().setVisible(true));
    }
}
