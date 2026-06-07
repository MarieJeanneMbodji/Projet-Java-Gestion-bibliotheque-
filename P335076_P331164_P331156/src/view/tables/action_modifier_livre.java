

package view.tables;

import controler.LivreController;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;

public class action_modifier_livre extends AbstractCellEditor implements TableCellEditor {

    private JPanel panel;
    private JButton btnEdit;
    private JButton btnDelete;
    private JTable table;

    private LivreController controller;

    public action_modifier_livre(JTable table) {
        this.table = table;
        controller = new LivreController();

        panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        panel.setOpaque(false);

        // Bouton Modifier
        btnEdit = new JButton();
        btnEdit.setIcon(new ImageIcon(
            new ImageIcon(getClass().getResource("/ressources/icons/edit.png"))
                    .getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH)
        ));
        btnEdit.setFocusable(false);
        btnEdit.setBorderPainted(false);
        btnEdit.setContentAreaFilled(false);
        btnEdit.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnDelete = new JButton();
        btnDelete.setIcon(new ImageIcon(
            new ImageIcon(getClass().getResource("/ressources/icons/delete.png"))
                    .getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH)
        ));
        btnDelete.setFocusable(false);
        btnDelete.setBorderPainted(false);
        btnDelete.setContentAreaFilled(false);
        btnDelete.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panel.add(btnEdit);
        panel.add(btnDelete);

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            
            // Vérifier qu'une ligne est bien sélectionnée
            if (row == -1) {
                JOptionPane.showMessageDialog(
                    table,
                    "Veuillez sélectionner une ligne à supprimer.",
                    "Attention",
                    JOptionPane.WARNING_MESSAGE
                );
                fireEditingStopped();
                return;
            }
            
            int id = (int) table.getValueAt(row, 0);
            String titre = (String) table.getValueAt(row, 1);

            int confirm = JOptionPane.showConfirmDialog(
                    table,
                    "Voulez-vous vraiment supprimer le livre \"" + titre + "\" ?",
                    "Confirmation de suppression",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                if (controller.supprimerLivre(id)) {
                    ((DefaultTableModel) table.getModel()).removeRow(row);
                    JOptionPane.showMessageDialog(
                            table,
                            "Livre supprimé avec succès !",
                            "Succès",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    
                    rafraichirTableauDeBord();
                } else {
                    JOptionPane.showMessageDialog(
                            table,
                            "Erreur lors de la suppression du livre.",
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
            fireEditingStopped();
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            
            if (row == -1) {
                JOptionPane.showMessageDialog(
                    table,
                    "Veuillez sélectionner une ligne à modifier.",
                    "Attention",
                    JOptionPane.WARNING_MESSAGE
                );
                fireEditingStopped();
                return;
            }
            
            int id = (int) table.getValueAt(row, 0);
            String titre = (String) table.getValueAt(row, 1);
            int quantiteTotaleActuelle = (int) table.getValueAt(row, 4);
            int quantiteDispoActuelle = (int) table.getValueAt(row, 5);

            JPanel dialogPanel = new JPanel(new GridLayout(2, 2, 10, 10));
            dialogPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            JLabel lblQtTotal = new JLabel("Quantité totale :");
            JTextField txtQtTotal = new JTextField(String.valueOf(quantiteTotaleActuelle));

            JLabel lblQtDispo = new JLabel("Quantité disponible :");
            JTextField txtQtDispo = new JTextField(String.valueOf(quantiteDispoActuelle));

            dialogPanel.add(lblQtTotal);
            dialogPanel.add(txtQtTotal);
            dialogPanel.add(lblQtDispo);
            dialogPanel.add(txtQtDispo);

            int result = JOptionPane.showConfirmDialog(
                    table,
                    dialogPanel,
                    "Modifier les quantités - " + titre,
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (result == JOptionPane.OK_OPTION) {
                try {
                    int nouvelleQtTotal = Integer.parseInt(txtQtTotal.getText().trim());
                    int nouvelleQtDispo = Integer.parseInt(txtQtDispo.getText().trim());

                    if (controller.mettreAJourQuantites(id, nouvelleQtTotal, nouvelleQtDispo)) {
                        // Mettre à jour la table
                        table.setValueAt(nouvelleQtTotal, row, 4);
                        table.setValueAt(nouvelleQtDispo, row, 5);

                        JOptionPane.showMessageDialog(
                                table,
                                "Quantités mises à jour avec succès !",
                                "Succès",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                        
                        rafraichirTableauDeBord();
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            table,
                            "Veuillez entrer des nombres valides.",
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
            fireEditingStopped();
        });
    }
    
    private void rafraichirTableauDeBord() {
        // Parcourir toutes les fenêtres ouvertes
        for (Window window : Window.getWindows()) {
            if (window instanceof view.Tableau_de_bord && window.isVisible()) {
                window.dispose();
                SwingUtilities.invokeLater(() -> new view.Tableau_de_bord());
                break;
            }
        }
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table, Object value,
            boolean isSelected, int row, int column) {

        return panel;
    }

    @Override
    public Object getCellEditorValue() {
        return "";
    }
}