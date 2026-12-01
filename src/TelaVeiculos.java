import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class TelaVeiculos extends JFrame {
HEAD773c109 (feat(interface): criação janela principal, estilo e tela de veículos)

    // PROVISÓRIO: lista local até o SistemaLocacao estar disponível.
    private List<Veiculo> veiculos;

    private JTextField campoPlaca = new JTextField(10);
    private JTextField campoMarca = new JTextField(10);
    private JTextField campoModelo = new JTextField(10);
    private JTextField campoDiaria = new JTextField(10);
    private JTextField campoPortas = new JTextField(10);
    private JTextField campoBusca = new JTextField(10);
    private JTextArea areaLista = new JTextArea(10, 40);

    public TelaVeiculos(List<Veiculo> veiculos) {
        super("Veículos");
        this.veiculos = veiculos;

        // Formulário de cadastro (carro)
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBackground(EstiloTela.VERDE);
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        adicionar(form, "Placa:", campoPlaca);
        adicionar(form, "Marca:", campoMarca);
        adicionar(form, "Modelo:", campoModelo);
        adicionar(form, "Diária (R$):", campoDiaria);
        adicionar(form, "Portas:", campoPortas);

        JButton botaoCadastrar = EstiloTela.botao("Cadastrar carro");
        botaoCadastrar.addActionListener(e -> cadastrar());
        form.add(new JLabel());
        form.add(botaoCadastrar);

        // Lista de veículos
        areaLista.setEditable(false);
        areaLista.setFont(new Font("Consolas", Font.PLAIN, 13));
        areaLista.setMargin(new Insets(12, 12, 12, 12));
        areaLista.setBackground(EstiloTela.PEROLA);
        areaLista.setForeground(EstiloTela.PRETO);

        // Consulta por placa
        JPanel busca = new JPanel();
        busca.setBackground(EstiloTela.VERDE);
        JLabel labelBusca = new JLabel("Consultar por placa:");
        labelBusca.setForeground(EstiloTela.CREME);
        labelBusca.setFont(new Font("Segoe UI", Font.BOLD, 14));
        JButton botaoBuscar = EstiloTela.botao("Consultar");
        botaoBuscar.addActionListener(e -> consultar());
        busca.add(labelBusca);
        busca.add(campoBusca);
        busca.add(botaoBuscar);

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
            double diaria = lerDouble(campoDiaria.getText(), "diária");
            int portas = lerInt(campoPortas.getText(), "número de portas");
            Carro carro = new Carro(campoPlaca.getText(), campoMarca.getText(),
                    campoModelo.getText(), diaria, portas);

            if (buscar(carro.getPlaca()) != null) {
                throw new RegraNegocioException(
                    "Já existe um veículo com a placa " + carro.getPlaca() + ".");
            }
            veiculos.add(carro);
            limparCampos();
            atualizarLista();
        } catch (RegraNegocioException ex) {
            erro(ex.getMessage());
        }
    }

    private void consultar() {
        Veiculo v = buscar(campoBusca.getText().trim().toUpperCase());
        if (v == null) {
            erro("Veículo não encontrado.");
        } else {
            JOptionPane.showMessageDialog(this, v.toString(),
                "Veículo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private Veiculo buscar(String placa) {
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equals(placa)) return v;
        }
        return null;
    }

    private void atualizarLista() {
        StringBuilder sb = new StringBuilder();
        for (Veiculo v : veiculos) {
            sb.append(v).append("\n");
        }
        areaLista.setText(sb.toString());
    }

    private void limparCampos() {
        campoPlaca.setText("");
        campoMarca.setText("");
        campoModelo.setText("");
        campoDiaria.setText("");
        campoPortas.setText("");
    }

    private void erro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem,
            "Erro", JOptionPane.ERROR_MESSAGE);
    }

    // Converte o texto digitado em número, com mensagem clara se for inválido.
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
            new TelaVeiculos(new ArrayList<>()).setVisible(true));
    }
}