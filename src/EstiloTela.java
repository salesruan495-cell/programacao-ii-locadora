import javax.swing.*;
import java.awt.*;

public class EstiloTela {
    public static final Color MARINHO = new Color(15, 37, 71);
    public static final Color VERDE = MARINHO; // mantido por compatibilidade
    public static final Color BEGE = new Color(214, 190, 150);
    public static final Color CREME = new Color(242, 236, 220);
    public static final Color PRETO = new Color(24, 24, 27);
    public static final Color PEROLA = new Color(245, 245, 240);

    public static JButton botao(String texto) {
        JButton b = new JButton(texto);
        b.setBackground(BEGE);
        b.setForeground(PRETO);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return b;
    }
}