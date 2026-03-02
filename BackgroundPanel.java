import javax.swing.*;
import java.awt.*;

public class BackgroundPanel extends JPanel {
    Image bg = new ImageIcon("Background.jpg").getImage();

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
    }
}