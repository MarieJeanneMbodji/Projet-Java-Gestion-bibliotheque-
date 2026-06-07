package view.table;

import controler.UtilisateurController;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import model.Utilisateur;

public class action_modifier extends AbstractCellEditor implements TableCellEditor {

    private JPanel panel;
    private JButton btnEdit;
    private JButton btnDelete;
    private JTable table;

    private UtilisateurController controller;

    public action_modifier(JTable table) {
        this.table = table;
        controller = new UtilisateurController();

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

        // Bouton Supprimer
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

        // ACTION SUPPRIMER
        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            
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
            String nom = (String) table.getValueAt(row, 1);
            String prenom = (String) table.getValueAt(row, 2);

            int confirm = JOptionPane.showConfirmDialog(
                    table,
                    "Voulez-vous vraiment supprimer l'utilisateur \"" + nom + " " + prenom + "\" ?",
                    "Confirmation de suppression",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                if (controller.supprimerUtilisateur(id)) {
                    ((DefaultTableModel) table.getModel()).removeRow(row);
                    JOptionPane.showMessageDialog(
                            table,
                            "Utilisateur supprimé avec succès !",
                            "Succès",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    
                    rafraichirTableauDeBord();
                } else {
                    JOptionPane.showMessageDialog(
                            table,
                            "Erreur lors de la suppression de l'utilisateur.",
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
            String nomActuel = (String) table.getValueAt(row, 1);
            String prenomActuel = (String) table.getValueAt(row, 2);
            String matriculeActuel = (String) table.getValueAt(row, 3);
            String typeActuel = (String) table.getValueAt(row, 4);

            JPanel dialogPanel = new JPanel(new GridBagLayout());
            dialogPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.insets = new Insets(5, 5, 5, 5);

            // Nom
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.weightx = 0.3;
            JLabel lblNom = new JLabel("Nom :");
            dialogPanel.add(lblNom, gbc);
            
            gbc.gridx = 1;
            gbc.weightx = 0.7;
            JTextField txtNom = new JTextField(nomActuel, 20);
            dialogPanel.add(txtNom, gbc);

            // Prénom
            gbc.gridx = 0;
            gbc.gridy = 1;
            gbc.weightx = 0.3;
            JLabel lblPrenom = new JLabel("Prénom :");
            dialogPanel.add(lblPrenom, gbc);
            
            gbc.gridx = 1;
            gbc.weightx = 0.7;
            JTextField txtPrenom = new JTextField(prenomActuel, 20);
            dialogPanel.add(txtPrenom, gbc);

            gbc.gridx = 0;
            gbc.gridy = 2;
            gbc.weightx = 0.3;
            JLabel lblMatricule = new JLabel("Matricule :");
            dialogPanel.add(lblMatricule, gbc);
            
            gbc.gridx = 1;
            gbc.weightx = 0.7;
            JTextField txtMatricule = new JTextField(matriculeActuel, 20);
            dialogPanel.add(txtMatricule, gbc);

            gbc.gridx = 0;
            gbc.gridy = 3;
            gbc.weightx = 0.3;
            JLabel lblType = new JLabel("Type :");
            dialogPanel.add(lblType, gbc);
            
            gbc.gridx = 1;
            gbc.weightx = 0.7;
            String[] types = {"Étudiant", "Enseignant"};
            JComboBox<String> comboType = new JComboBox<>(types);
            comboType.setSelectedItem(typeActuel);
            dialogPanel.add(comboType, gbc);

            int result = JOptionPane.showConfirmDialog(
                    table,
                    dialogPanel,
                    "Modifier l'utilisateur - " + nomActuel + " " + prenomActuel,
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (result == JOptionPane.OK_OPTION) {
                String nouveauNom = txtNom.getText().trim();
                String nouveauPrenom = txtPrenom.getText().trim();
                String nouveauMatricule = txtMatricule.getText().trim();
                String nouveauType = (String) comboType.getSelectedItem();

                // Validation
                if (nouveauNom.isEmpty() || nouveauPrenom.isEmpty() || nouveauMatricule.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            table,
                            "Tous les champs sont obligatoires !",
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE
                    );
                    fireEditingStopped();
                    return;
                }

                Utilisateur utilisateur = new Utilisateur(
                    id,
                    nouveauNom,
                    nouveauPrenom,
                    nouveauMatricule,
                    nouveauType
                );

                // Appel au contrôleur pour modifier
                if (controller.modifierUtilisateur(utilisateur)) {
                    // Mettre à jour la table
                    table.setValueAt(nouveauNom, row, 1);
                    table.setValueAt(nouveauPrenom, row, 2);
                    table.setValueAt(nouveauMatricule, row, 3);
                    table.setValueAt(nouveauType, row, 4);

                    JOptionPane.showMessageDialog(
                            table,
                            "Utilisateur modifié avec succès !",
                            "Succès",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    
                    rafraichirTableauDeBord();
                } else {
                    JOptionPane.showMessageDialog(
                            table,
                            "Erreur lors de la modification de l'utilisateur.",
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
                // Fermer l'ancien tableau de bord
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