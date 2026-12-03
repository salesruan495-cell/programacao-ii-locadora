import javax.swing.*;
import java.awt.*;

public class TelaVeiculos extends JFrame {

    private SistemaLocacao sistema;

    private JComboBox<String> comboTipo =
        new JComboBox<>(new String[]{"Carro", "Moto"});
    private JLabel labelExtra = new JLabel("Portas:");

    private JTextField campoPlaca = new JTextField(10);
    private JTextField campoMarca = new JTextField(10);
    private JTextField campoModelo = new JTextField(10);
    private JTextField campoDiaria = new JTextField(10);
    private JTextField campoExtra = new JTextField(10);
    private JTextField campoBusca = new JTextField(10);
    private JTextArea areaLista = new JTextArea(10, 55);

    public TelaVeiculos(SistemaLocacao sistema) {
        super("Veículos");
        this.sistema = sistema;

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBackground(EstiloTela.MARINHO);
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel labelTipo = new JLabel("Tipo:");
        labelTipo.setForeground(EstiloTela.CREME);
        labelTipo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        form.add(labelTipo);
        form.add(comboTipo);
        comboTipo.addActionListener(e -> labelExtra.setText(
            comboTipo.getSelectedIndex() == 0 ? "Portas:" : "Cilindradas:"));

        adicionar(form, "Placa:", campoPlaca);
        adicionar(form, "Marca:", campoMarca);
        adicionar(form, "Modelo:", campoModelo);
        adicionar(form, "Diária (R$):", campoDiaria);

        labelExtra.setForeground(EstiloTela.CREME);
        labelExtra.setFont(new Font("Segoe UI", Font.BOLD, 14));
        form.add(labelExtra);
        form.add(campoExtra);

        JButton botaoCadastrar = EstiloTela.botao("Cadastrar veículo");
        botaoCadastrar.addActionListener(e -> cadastrar());
        form.add(new JLabel());
        form.add(botaoCadastrar);

        areaLista.setEditable(false);
        areaLista.setFont(new Font("Consolas", Font.PLAIN, 12));
        areaLista.setMargin(new Insets(12, 12, 12, 12));
        areaLista.setBackground(EstiloTela.PEROLA);
        areaLista.setForeground(EstiloTela.PRETO);

        JPanel busca = new JPanel();
        busca.setBackground(EstiloTela.MARINHO);
        JLabel labelBusca = new JLabel("Consultar por placa:");
        labelBusca.setForeground(EstiloTela.CREME);
        labelBusca.setFont(new Font("Segoe UI", Font.BOLD, 14));
        JButton botaoBuscar = EstiloTela.botao("Consultar");
        botaoBuscar.addActionListener(e -> consultar());
        busca.add(labelBusca);
        busca.add(campoBusca);
        busca.add(botaoBuscar);

        JButton voltar = EstiloTela.botao("Voltar");
        voltar.addActionListener(e -> dispose());
        busca.add(voltar);

        setLayout(new BorderLayout());
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(areaLista), BorderLayout.CENTER);
        add(busca, BorderLayout.SOUTH);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        atualizarLista();
    }

    private void adicionar(JPanel painel, String texto, JTextField campo) {
        JLabel label = new JLabel(texto);
        label.setForeground(EstiloTela.CREME);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        painel.add(label);
        painel.add(campo);
    }

    private void cadastrar() {
        try {
            boolean ehCarro = comboTipo.getSelectedIndex() == 0;
            double diaria = lerDouble(campoDiaria.getText(), "diária");
            int extra = lerInt(campoExtra.getText(),
                    ehCarro ? "número de portas" : "cilindradas");

            if (ehCarro) {
                sistema.cadastrarCarro(campoPlaca.getText(), campoMarca.getText(),
                        campoModelo.getText(), diaria, extra);
            } else {
                sistema.cadastrarMoto(campoPlaca.getText(), campoMarca.getText(),
                        campoModelo.getText(), diaria, extra);
            }
            limparCampos();
            atualizarLista();
        } catch (RegraNegocioException ex) {
            erro(ex.getMessage());
        }
    }

    private void consultar() {
        try {
            Veiculo v = sistema.buscarVeiculoPorPlaca(campoBusca.getText());
            JOptionPane.showMessageDialog(this, v.toString(),
                "Veículo", JOptionPane.INFORMATION_MESSAGE);
        } catch (RegraNegocioException ex) {
            erro(ex.getMessage());
        }
    }

    private void atualizarLista() {
        StringBuilder sb = new StringBuilder();
        for (Veiculo v : sistema.listarVeiculos()) {
            sb.append(v).append("\n");
        }
        areaLista.setText(sb.toString());
    }

    private void limparCampos() {
        campoPlaca.setText("");
        campoMarca.setText("");
        campoModelo.setText("");
        campoDiaria.setText("");
        campoExtra.setText("");
    }

    private void erro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem,
            "Erro", JOptionPane.ERROR_MESSAGE);
    }

    private static int lerInt(String texto, String campo)
            throws RegraNegocioException {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new RegraNegocioException(
                "O campo " + campo + " deve ser um número inteiro.");
        }
    }

    private static double lerDouble(String texto, String campo)
            throws RegraNegocioException {
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new RegraNegocioException(
                "O campo " + campo + " deve ser um número (ex.: 120.50).");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new TelaVeiculos(new SistemaLocacao()).setVisible(true));
    }
}