import javax.swing.*;
import java.awt.*;

public class IconeCarro extends JPanel {

    public IconeCarro() {
        setPreferredSize(new Dimension(120, 60));
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(EstiloTela.BEGE);
        g2.fillRoundRect(10, 25, 100, 20, 10, 10);
        g2.fillRoundRect(30, 10, 55, 22, 12, 12);

        g2.setColor(EstiloTela.MARINHO);
        g2.fillRect(36, 14, 20, 14);
        g2.fillRect(60, 14, 20, 14);

        g2.setColor(EstiloTela.PRETO);
        g2.fillOval(22, 38, 20, 20);
        g2.fillOval(78, 38, 20, 20);
        g2.setColor(EstiloTela.CREME);
        g2.fillOval(28, 44, 8, 8);
        g2.fillOval(84, 44, 8, 8);
    }
}