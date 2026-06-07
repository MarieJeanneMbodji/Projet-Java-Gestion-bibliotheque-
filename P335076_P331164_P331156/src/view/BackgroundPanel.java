package view;
import java.awt.*;
import javax.swing.*;

public class BackgroundPanel extends JPanel {

    private Image backgroundImage;

    public BackgroundPanel() {
       backgroundImage = new ImageIcon(
        getClass().getResource("/ressources/images/fond.jpeg")
        ).getImage();

        setLayout(new GridBagLayout());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        
    }
}
