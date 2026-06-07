package view;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class RoundedTextField extends JPanel {

    private JTextField field;
    private String placeholder;

    public RoundedTextField(String placeholder, String iconPath) {
        this.placeholder = placeholder;

        setLayout(new BorderLayout(8, 0));
        setOpaque(false);
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JLabel icon = new JLabel(new ImageIcon(getClass().getResource(iconPath)));

        field = new JTextField();
        field.setBorder(null);
        field.setOpaque(false);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Placeholder initial
        field.setText(placeholder);
        field.setForeground(Color.GRAY);

        // Gestion focus (helper text)
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(Color.GRAY);
                }
            }
        });

        add(icon, BorderLayout.WEST);
        add(field, BorderLayout.CENTER);
    }

    public String getText() {
        if (field.getText().equals(placeholder)) {
            return "";
        }
        return field.getText();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
        super.paintComponent(g);
    }
}
