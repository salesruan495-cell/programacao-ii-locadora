import javax.swing.*;
import java.awt.*;

public class TelaClientes extends JFrame {

    private SistemaLocacao sistema;
    private JTextField campoNome = new JTextField(15);
    private JTextField campoCpf = new JTextField(11);
    private JTextArea areaLista = new JTextArea(10, 30);

    public TelaClientes(SistemaLocacao sistema) {
        super("Clientes");
        this.sistema = sistema;

        Font fonteLabel = new Font("Segoe UI", Font.BOLD, 14);
        Font fonteCampo = new Font("Segoe UI", Font.PLAIN, 14);

        areaLista.setEditable(false);

        JPanel form = new JPanel();
        form.setBackground(EstiloTela.MARINHO);
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel labelNome = new JLabel("Nome:");
        labelNome.setForeground(EstiloTela.CREME);
        labelNome.setFont(fonteLabel);

        JLabel labelCpf = new JLabel("CPF:");
        labelCpf.setForeground(EstiloTela.CREME);
        labelCpf.setFont(fonteLabel);

        campoNome.setFont(fonteCampo);
        campoNome.setBackground(EstiloTela.PEROLA);
        campoNome.setForeground(EstiloTela.PRETO);

        campoCpf.setFont(fonteCampo);
        campoCpf.setBackground(EstiloTela.PEROLA);
        campoCpf.setForeground(EstiloTela.PRETO);

        JButton botao = EstiloTela.botao("Cadastrar");
        botao.addActionListener(e -> cadastrar());

        form.add(labelNome);
        form.add(campoNome);
        form.add(labelCpf);
        form.add(campoCpf);
        form.add(botao);

        areaLista.setFont(new Font("Consolas", Font.PLAIN, 14));
        areaLista.setMargin(new Insets(12, 12, 12, 12));
        areaLista.setBackground(EstiloTela.PEROLA);
        areaLista.setForeground(EstiloTela.PRETO);

        setLayout(new BorderLayout());
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(areaLista), BorderLayout.CENTER);
        
        JButton voltar = EstiloTela.botao("Voltar");
        voltar.addActionListener(e -> dispose());
        add(voltar, BorderLayout.SOUTH);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        atualizarLista();
    }

    private void cadastrar() {
        try {
            sistema.cadastrarCliente(campoCpf.getText(), campoNome.getText());
            campoNome.setText("");
            campoCpf.setText("");
            atualizarLista();
        } catch (RegraNegocioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void atualizarLista() {
        StringBuilder sb = new StringBuilder();
        for (Cliente c : sistema.listarClientes()) {
            sb.append(c).append("\n");
        }
        areaLista.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new TelaClientes(new SistemaLocacao()).setVisible(true));
    }
}