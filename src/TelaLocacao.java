import javax.swing.*;
import java.awt.*;

public class TelaLocacao extends JFrame {

    private SistemaLocacao sistema;
    private JComboBox<Cliente> comboCliente = new JComboBox<>();
    private JComboBox<Veiculo> comboVeiculo = new JComboBox<>();
    private JTextField campoDias = new JTextField(5);
    private JLabel labelValor = new JLabel("Valor: -");
    private JTextArea areaLista = new JTextArea(10, 55);

    public TelaLocacao(SistemaLocacao sistema) {
        super("Locação");
        this.sistema = sistema;

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBackground(EstiloTela.MARINHO);
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        adicionar(form, "Cliente:", comboCliente);
        adicionar(form, "Veículo disponível:", comboVeiculo);
        adicionar(form, "Dias:", campoDias);

        labelValor.setForeground(EstiloTela.CREME);
        labelValor.setFont(new Font("Segoe UI", Font.BOLD, 14));
        JButton botaoValor = EstiloTela.botao("Ver valor");
        botaoValor.addActionListener(e -> mostrarValor());
        form.add(labelValor);
        form.add(botaoValor);

        JButton botaoRegistrar = EstiloTela.botao("Registrar locação");
        botaoRegistrar.addActionListener(e -> registrar());
        form.add(new JLabel());
        form.add(botaoRegistrar);

        areaLista.setEditable(false);
        areaLista.setFont(new Font("Consolas", Font.PLAIN, 12));
        areaLista.setMargin(new Insets(12, 12, 12, 12));
        areaLista.setBackground(EstiloTela.PEROLA);
        areaLista.setForeground(EstiloTela.PRETO);

        setLayout(new BorderLayout());
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(areaLista), BorderLayout.CENTER);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        carregar();
        pack();
        setLocationRelativeTo(null);
    }

    private void adicionar(JPanel painel, String texto, JComponent campo) {
        JLabel label = new JLabel(texto);
        label.setForeground(EstiloTela.CREME);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        painel.add(label);
        painel.add(campo);
    }

    private void carregar() {
        comboCliente.removeAllItems();
        for (Cliente c : sistema.listarClientes()) {
            comboCliente.addItem(c);
        }
        comboVeiculo.removeAllItems();
        for (Veiculo v : sistema.listarVeiculos()) {
            if (v.isDisponivel()) {
                comboVeiculo.addItem(v);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Locacao l : sistema.listarLocacoes()) {
            sb.append(l).append("\n");
        }
        areaLista.setText(sb.toString());
    }

    private int lerDias() throws RegraNegocioException {
        try {
            return Integer.parseInt(campoDias.getText().trim());
        } catch (NumberFormatException e) {
            throw new RegraNegocioException(
                "A quantidade de dias deve ser um número inteiro.");
        }
    }

    private void mostrarValor() {
        try {
            Veiculo v = (Veiculo) comboVeiculo.getSelectedItem();
            if (v == null) {
                throw new RegraNegocioException(
                    "Nenhum veículo disponível para locar.");
            }
            double valor = v.calcularValorLocacao(lerDias());
            labelValor.setText(String.format("Valor: R$ %.2f", valor));
        } catch (RegraNegocioException ex) {
            erro(ex.getMessage());
        }
    }

    private void registrar() {
        try {
            Cliente c = (Cliente) comboCliente.getSelectedItem();
            Veiculo v = (Veiculo) comboVeiculo.getSelectedItem();
            if (c == null) {
                throw new RegraNegocioException(
                    "Cadastre um cliente antes de registrar a locação.");
            }
            if (v == null) {
                throw new RegraNegocioException(
                    "Nenhum veículo disponível para locar.");
            }
            Locacao l = sistema.registrarLocacao(c.getCpf(), v.getPlaca(), lerDias());
            JOptionPane.showMessageDialog(this, l.toString(),
                "Locação registrada", JOptionPane.INFORMATION_MESSAGE);
            campoDias.setText("");
            labelValor.setText("Valor: -");
            carregar();
        } catch (RegraNegocioException ex) {
            erro(ex.getMessage());
        }
    }

    private void erro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem,
            "Erro", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new TelaLocacao(new SistemaLocacao()).setVisible(true));
    }
}
