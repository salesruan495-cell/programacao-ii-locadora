import javax.swing.*;
import java.awt.*;

public class JanelaPrincipal extends JFrame {

    private SistemaLocacao sistema = new SistemaLocacao();

    public JanelaPrincipal() {
        super("Sistema de Locação de Veículos");

        JPanel painel = new JPanel(new GridLayout(0, 1, 10, 10));
        painel.setBackground(EstiloTela.MARINHO);
        painel.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));

        painel.add(new IconeCarro());

        JLabel titulo = new JLabel("Locadora de Veículos", SwingConstants.CENTER);
        titulo.setForeground(EstiloTela.CREME);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        painel.add(titulo);

        JButton clientes = EstiloTela.botao("Clientes");
        clientes.addActionListener(e ->
            new TelaClientes(sistema).setVisible(true));
        painel.add(clientes);

        JButton veiculos = EstiloTela.botao("Veículos");
        veiculos.addActionListener(e ->
            new TelaVeiculos(sistema).setVisible(true));
        painel.add(veiculos);

        JButton locacao = EstiloTela.botao("Locação");
        locacao.addActionListener(e ->
            new TelaLocacao(sistema).setVisible(true));
        painel.add(locacao);

        JButton devolucao = EstiloTela.botao("Devolução");
        devolucao.addActionListener(e ->
            new TelaDevolucao(sistema).setVisible(true));
        painel.add(devolucao);

        add(painel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new JanelaPrincipal().setVisible(true));
    }
}