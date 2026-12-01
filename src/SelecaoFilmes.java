import javax.swing.*;
import java.awt.*;

// Exercicio 3 - selecao de filmes com checkbox
// as imagens ficam na pasta "imagens" dentro do projeto
public class SelecaoFilmes extends JFrame {

    private JCheckBox[] caixas;

    // nomes dos generos e das imagens (na mesma ordem)
    private String[] generos = {"Ação", "Comédia", "Comédia Romântica", "Ficção",
            "Romance", "Suspense", "Terror"};
    private String[] imagens = {"acao.png", "comedia.png", "comedia_romantica.png", "ficcao.png",
            "romance.png", "suspense.png", "terror.png"};

    public SelecaoFilmes() {
        // config da janela
        setTitle("Filmes");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Seleção de Filmes");
        lblTitulo.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 26));
        lblTitulo.setBounds(80, 15, 280, 35);
        add(lblTitulo);

        // cria um checkbox pra cada genero
        caixas = new JCheckBox[generos.length];
        for (int i = 0; i < generos.length; i++) {
            caixas[i] = new JCheckBox(generos[i]);
            caixas[i].setBounds(30, 65 + (i * 30), 200, 25);
            add(caixas[i]);
        }

        JButton btnOk = new JButton("OK");
        btnOk.setBounds(100, 300, 80, 25);
        add(btnOk);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(200, 300, 100, 25);
        add(btnCancelar);

        btnOk.addActionListener(e -> mostrarFilmes());
        btnCancelar.addActionListener(e -> cancelar());
    }

    private void mostrarFilmes() {
        boolean marcouAlgum = false;

        for (int i = 0; i < caixas.length; i++) {
            if (caixas[i].isSelected()) {
                marcouAlgum = true;

                // carrega a imagem do filme
                ImageIcon imagem = new ImageIcon("imagens/" + imagens[i]);

                // mostra a imagem na janela de dialogo
                JOptionPane.showMessageDialog(this, "Filme de " + generos[i],
                        generos[i], JOptionPane.PLAIN_MESSAGE, imagem);
            }
        }

        if (!marcouAlgum) {
            JOptionPane.showMessageDialog(this, "Selecione pelo menos um tipo de filme!");
        }
    }

    // desmarca tudo
    private void cancelar() {
        for (JCheckBox caixa : caixas) {
            caixa.setSelected(false);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SelecaoFilmes().setVisible(true));
    }
}
