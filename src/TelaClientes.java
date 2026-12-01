import javax.swing.*;
import java.awt.*;

public class TelaClientes extends JFrame {

    private RepositorioClientes repo;
    private JTextField campoNome = new JTextField(15);
    private JTextField campoCpf = new JTextField(11);
    private JTextArea areaLista = new JTextArea(10, 30);

    public TelaClientes(RepositorioClientes repo) {
        super("Clientes");
        this.repo = repo;

     
        Color fundoVerdeMilitar = new Color(75, 83, 56);
        Color botaoBegeAreia    = new Color(210, 190, 155);
        Color textoBrancoCreme  = new Color(242, 236, 220);
        Color textoPretoPiano   = new Color(24, 24, 27);
        Color fundoListaPerola  = new Color(245, 245, 240);

        Font fonteLabel = new Font("Segoe UI", Font.BOLD, 14);
        Font fonteCampo = new Font("Segoe UI", Font.PLAIN, 14);
        Font fonteBotao = new Font("Segoe UI", Font.BOLD, 14);
        Font fonteLista = new Font("Consolas", Font.PLAIN, 14);

        // Não permite editar a lista de clientes.
        areaLista.setEditable(false);

        // Painel onde ficam os campos de cadastro.
        JPanel form = new JPanel();
        form.setBackground(fundoVerdeMilitar);
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

       
        JLabel labelNome = new JLabel("Nome:");
        labelNome.setForeground(textoBrancoCreme);
        labelNome.setFont(fonteLabel);

        JLabel labelCpf = new JLabel("CPF:");
        labelCpf.setForeground(textoBrancoCreme);
        labelCpf.setFont(fonteLabel);

       
        campoNome.setFont(fonteCampo);
        campoNome.setBackground(fundoListaPerola);
        campoNome.setForeground(textoPretoPiano);

        campoCpf.setFont(fonteCampo);
        campoCpf.setBackground(fundoListaPerola);
        campoCpf.setForeground(textoPretoPiano);

        // Botão de cadastro.
        JButton botao = new JButton("Cadastrar");
        botao.setBackground(botaoBegeAreia);
        botao.setForeground(textoPretoPiano);
        botao.setFont(fonteBotao);
        botao.setFocusPainted(false);
        botao.setOpaque(true);
        botao.setBorderPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

        // Adiciona os campos e o botão ao painel.
        form.add(labelNome);
        form.add(campoNome);
        form.add(labelCpf);
        form.add(campoCpf);
        form.add(botao);

        // Ao clicar no botão, chama o método de cadastro.
        botao.addActionListener(e -> cadastrar());

        // Aparência da lista de clientes.
        areaLista.setFont(fonteLista);
        areaLista.setMargin(new Insets(12, 12, 12, 12));
        areaLista.setBackground(fundoListaPerola);
        areaLista.setForeground(textoPretoPiano);

        // Organiza os elementos na tela.
        setLayout(new BorderLayout());
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(areaLista), BorderLayout.CENTER);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);

        atualizarLista();
    }

   
    private void cadastrar() {
        try {
            repo.cadastrar(campoNome.getText(), campoCpf.getText());

            // Limpa os campos depois do cadastro.
            campoNome.setText("");
            campoCpf.setText("");

            // Atualiza a lista para mostrar o novo cliente.
            atualizarLista();

        } catch (RegraNegocioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

   
    private void atualizarLista() {
        StringBuilder sb = new StringBuilder();

        for (Cliente c : repo.listar()) {
            sb.append(c).append("\n");
        }

        areaLista.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new TelaClientes(new RepositorioClientes()).setVisible(true));
    }
}