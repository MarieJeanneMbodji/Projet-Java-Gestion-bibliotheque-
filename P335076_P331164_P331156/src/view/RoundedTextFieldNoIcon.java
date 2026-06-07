package view;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class RoundedTextFieldNoIcon extends JPanel {

    private JTextField field;
    private String placeholder;

    public RoundedTextFieldNoIcon(String placeholder) {
        this.placeholder = placeholder;
        setLayout(new BorderLayout(10, 0));
        setBackground(Color.WHITE);
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        field = new JTextField();
        field.setBorder(null);
        field.setOpaque(false);
        field.setFont(new Font("Segeo print", Font.PLAIN, 14));
        field.setForeground(Color.GRAY);
        field.setText(placeholder);

        // add(field, BorderLayout.CENTER);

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

        add(field, BorderLayout.CENTER);

    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

        super.paintComponent(g);
    }

    
    public String getText() {
        if (field.getText().equals(placeholder)) {
            return ""; // Return empty if the placeholder is still there
        }
        return field.getText();
    }

    public void setText(String text) {
        field.setText(text);
    }
    
}
