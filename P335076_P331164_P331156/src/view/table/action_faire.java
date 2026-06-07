package view.table;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.TableCellRenderer;

public class action_faire extends JPanel implements TableCellRenderer {

    private JButton btnEdit;
    private JButton btnDelete;

    public action_faire() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
        setOpaque(false);

        // Bouton Modifier
        btnEdit = new JButton();
        btnEdit.setIcon(new ImageIcon(
            new ImageIcon(getClass().getResource("/ressources/icons/edit.png"))
                    .getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH)
        ));
        btnEdit.setFocusable(false);
        btnEdit.setBorderPainted(false);
        btnEdit.setContentAreaFilled(false);

        // Bouton Supprimer
        btnDelete = new JButton();
        btnDelete.setIcon(new ImageIcon(
            new ImageIcon(getClass().getResource("/ressources/icons/delete.png"))
                    .getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH)
        ));
        btnDelete.setFocusable(false);
        btnDelete.setBorderPainted(false);
        btnDelete.setContentAreaFilled(false);

        add(btnEdit);
        add(btnDelete);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        return this;
    }
}
