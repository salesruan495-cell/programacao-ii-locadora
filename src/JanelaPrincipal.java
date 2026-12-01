import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import java.awt.*;

public class JanelaPrincipal extends JFrame {

    private RepositorioClientes repoClientes = new RepositorioClientes();

    public JanelaPrincipal() {
        super("Sistema de Locação de Veículos");

        JPanel painel = new JPanel(new GridLayout(0, 1, 10, 10));
        painel.setBackground(EstiloTela.VERDE);
        painel.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));

        JLabel titulo = new JLabel("Locadora de Veículos", SwingConstants.CENTER);
        titulo.setForeground(EstiloTela.CREME);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        painel.add(titulo);

        JButton clientes = EstiloTela.botao("Clientes");
        clientes.addActionListener(e ->
            new TelaClientes(repoClientes).setVisible(true));
        painel.add(clientes);

        painel.add(botaoEmBreve("Veículos"));
        painel.add(botaoEmBreve("Locação"));
        painel.add(botaoEmBreve("Devolução"));

        add(painel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private JButton botaoEmBreve(String nome) {
        JButton b = EstiloTela.botao(nome);
        b.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "Tela de " + nome + " em desenvolvimento."));
        return b;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new JanelaPrincipal().setVisible(true));
    }
}