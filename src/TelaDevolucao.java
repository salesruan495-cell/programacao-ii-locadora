import javax.swing.*;
import java.awt.*;

public class TelaDevolucao extends JFrame {

    private SistemaLocacao sistema;
    private JComboBox<Locacao> comboLocacao = new JComboBox<>();

    public TelaDevolucao(SistemaLocacao sistema) {
        super("Devolução");
        this.sistema = sistema;

        JPanel painel = new JPanel(new GridLayout(0, 1, 10, 10));
        painel.setBackground(EstiloTela.MARINHO);
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel label = new JLabel("Locação ativa a devolver:");
        label.setForeground(EstiloTela.CREME);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        painel.add(label);
        painel.add(comboLocacao);

        JButton botao = EstiloTela.botao("Devolver veículo");
        botao.addActionListener(e -> devolver());
        painel.add(botao);

        JButton voltar = EstiloTela.botao("Voltar");
        voltar.addActionListener(e -> dispose());
        painel.add(voltar);

        add(painel);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        carregar();
        pack();
        setLocationRelativeTo(null);
    }

    private void carregar() {
        comboLocacao.removeAllItems();
        for (Locacao l : sistema.listarLocacoes()) {
            if (l.isAtiva()) {
                comboLocacao.addItem(l);
            }
        }
    }

    private void devolver() {
        try {
            Locacao escolhida = (Locacao) comboLocacao.getSelectedItem();
            if (escolhida == null) {
                throw new RegraNegocioException(
                    "Não há locação ativa para devolver.");
            }
            Locacao l = sistema.devolverVeiculo(escolhida.getId());
            JOptionPane.showMessageDialog(this, l.toString(),
                "Devolução registrada", JOptionPane.INFORMATION_MESSAGE);
            carregar();
        } catch (RegraNegocioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new TelaDevolucao(new SistemaLocacao()).setVisible(true));
    }
}