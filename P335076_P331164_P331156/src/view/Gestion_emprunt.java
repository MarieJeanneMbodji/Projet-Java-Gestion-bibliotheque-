package view;
import dao.EmpruntDAO;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import model.Emprunt;

public class Gestion_emprunt extends JFrame{

     public Gestion_emprunt() {
            Inspecter();
    }

    public void Inspecter() {

    BackgroundPanel panel = new BackgroundPanel();
    panel.setLayout(new BorderLayout());


    JPanel containergauche = new RoundedPanel(20);
    containergauche.setBackground(new Color(0, 0, 0, 170));
    containergauche.setLayout(new BoxLayout(containergauche, BoxLayout.Y_AXIS));
    containergauche.setBorder(
        BorderFactory.createEmptyBorder(20, 15, 30, 15)
    );

    JPanel leftWrapper = new JPanel(new GridBagLayout());
    leftWrapper.setOpaque(false);

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.anchor = GridBagConstraints.NORTH; 
    gbc.insets = new Insets(20, 20, 20, 0); // marge gauche
    gbc.fill = GridBagConstraints.NONE;
    gbc.weighty = 1.0; 

    leftWrapper.add(containergauche, gbc);
    


    panel.add(leftWrapper, BorderLayout.WEST);


    containergauche.add(
         menuTitle( "/ressources/icons/book.png", "<html>Bibliothèque<br>universitaire</html>", 40 )
     );
    containergauche.add(Box.createVerticalStrut(25));

    JSeparator separator = new JSeparator();
    separator.setForeground(Color.WHITE);
    separator.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));

    containergauche.add(separator);
    containergauche.add(Box.createVerticalStrut(10));

    containergauche.add(
    menuItemHover(
        null,
        "Tableau de bord",
        0,
        () -> {
            new Tableau_de_bord();
            dispose();
        }
    )
);

    containergauche.add(Box.createVerticalStrut(10));

    containergauche.add(
    menuItemHover(
        "/ressources/icons/user.png",
        "Utilisateurs",
        18,
        () -> {
            new Gestion_utilisateur();
            dispose();
        }
    )
);

    containergauche.add(Box.createVerticalStrut(10));

    containergauche.add(
    menuItemHover(
        "/ressources/icons/livre.png",
        "livre",
        18,
        () -> {
            new Gestion_livre();
            dispose();
        }
    )
);

    containergauche.add(Box.createVerticalStrut(10));

    containergauche.add(
    menuItemHover(
        "/ressources/icons/emprunt.png",
        "Emprunts",
        18,
        () -> {
            new Gestion_emprunt();
            dispose();
        }
    )
);

        containergauche.add(Box.createVerticalStrut(10));

        containergauche.add(
        menuItemHover(
            "/ressources/icons/stats.png",
            "Statistiques",
            18,
            () -> {
                new Page_Statistique();
                dispose();
            }
        )
    );

    containergauche.add(Box.createVerticalStrut(10));

    containergauche.add(Box.createVerticalGlue());
    containergauche.add(
    menuItemHover(
        "/ressources/icons/logout.png",
        "Déconnexion",
        18,
        () -> {
            new Page_Acceuil();
            dispose();
        }
    )
);



    JPanel containerDroit = new RoundedPanel(20); 
    containerDroit.setOpaque(false);
    containerDroit.setBackground(new Color(0, 0, 0, 170)); 
    containerDroit.setLayout(new BorderLayout(50, 50));
    containerDroit.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

    JPanel rightWrapper = new JPanel(new GridBagLayout());
    rightWrapper.setOpaque(false);

    GridBagConstraints gbcRight = new GridBagConstraints();
    gbcRight.gridx = 0;
    gbcRight.gridy = 0;
    gbcRight.anchor = GridBagConstraints.NORTHWEST;
    gbcRight.insets = new Insets(20, 20, 50, 20); 
    gbcRight.weightx = 1.0;
    gbcRight.weighty = 1.0;
    gbcRight.fill = GridBagConstraints.BOTH;

    rightWrapper.add(containerDroit, gbcRight);


    panel.add(rightWrapper, BorderLayout.CENTER);


    JPanel header = new JPanel(new BorderLayout());
    header.setOpaque(false);

    JLabel titre = new JLabel("Gestion des emprunts");
    titre.setFont(new Font("Segoe UI", Font.BOLD, 22));
    titre.setForeground(Color.WHITE);

    header.add(titre, BorderLayout.WEST);

    ImageIcon userIcon = new ImageIcon(
    new ImageIcon(getClass().getResource("/ressources/icons/person.png"))
        .getImage()
        .getScaledInstance(12, 12, Image.SCALE_SMOOTH)
    );

    JLabel userLabel = new JLabel(userIcon);
    userLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

    header.add(userLabel, BorderLayout.EAST);

    containerDroit.add(header, BorderLayout.NORTH);


    String[] colonnes = {"Id Emprunt", "Id Utilisateur", "Id Livre", "Date emprunt", "Date de retour Prévue", "Date de retour Effective", "Pénalité", "Statut", "Actions"};
     DefaultTableModel modelTable = new DefaultTableModel(colonnes, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; 
        }
    };

    JTable table = new JTable(modelTable);
    table.setRowHeight(40);  
    table.setFillsViewportHeight(true);
    table.setShowGrid(false);
    table.setIntercellSpacing(new Dimension(0, 0));
    table.setBackground(new Color(0, 0, 0, 0));
    table.setOpaque(false);
    table.setShowHorizontalLines(false);
    table.setShowVerticalLines(false);

    table.getColumnModel().getColumn(0).setPreferredWidth(40);  // Id Emprunt
    table.getColumnModel().getColumn(1).setPreferredWidth(80);  // Id Utilisateur
    table.getColumnModel().getColumn(2).setPreferredWidth(60);  // Id Livre
    table.getColumnModel().getColumn(3).setPreferredWidth(100); // Date emprunt
    table.getColumnModel().getColumn(4).setPreferredWidth(100); // Date retour prévue
    table.getColumnModel().getColumn(5).setPreferredWidth(100); // Date retour effective
    table.getColumnModel().getColumn(6).setPreferredWidth(80);  // Pénalité
    table.getColumnModel().getColumn(7).setPreferredWidth(90);  // Statut
    table.getColumnModel().getColumn(8).setPreferredWidth(150); // Actions

    table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        if (column == 8) {
            JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 2));
            panel.setOpaque(true);
            
            String statut = (String) table.getValueAt(row, 7);
            
            JButton btnAction = new JButton("+ Enregistrer un retour");
            btnAction.setFont(new Font("Segoe UI", Font.BOLD, 11));
            btnAction.setForeground(Color.WHITE);
            btnAction.setFocusPainted(false);
            btnAction.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
            btnAction.setOpaque(true);
            
            if (statut.equals("Terminé")) {
                btnAction.setEnabled(false);
                btnAction.setBackground(new Color(100, 100, 100)); // Gris
                btnAction.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            } else {
                btnAction.setEnabled(true);
                btnAction.setBackground(new Color(10, 30, 80)); // Bleu
                btnAction.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            
            if (row % 2 == 0) {
                panel.setBackground(new Color(158, 158, 158, 102));
            } else {
                panel.setBackground(new Color(0, 0, 0, 80));
            }
            
            panel.add(btnAction);
            return panel;
        }

        JLabel cell = (JLabel) super.getTableCellRendererComponent(
                table, value, false, false, row, column);

        cell.setForeground(Color.WHITE);
        cell.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cell.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        cell.setOpaque(true);

        if (row % 2 == 0) {
            cell.setBackground(new Color(158, 158, 158, 102)); // 0.4
        } else {
            cell.setBackground(new Color(0, 0, 0, 80));
        }

        return cell;
    }
});
    TableRowSorter<DefaultTableModel> sorter =
        new TableRowSorter<>(modelTable);
    table.setRowSorter(sorter);

    table.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {
            int row = table.rowAtPoint(e.getPoint());
            int col = table.columnAtPoint(e.getPoint());
            
            if (col == 8 && row >= 0) {
                // Récupérer les données de la ligne cliquée
                int idEmprunt = (int) table.getValueAt(row, 0);
                String statut = (String) table.getValueAt(row, 7);
                java.util.Date dateRetourPrevue = (java.util.Date) table.getValueAt(row, 4);
                
                if (statut.equals("Terminé")) {
                    JOptionPane.showMessageDialog(
                        null, 
                        "Cet emprunt est déjà terminé.", 
                        "Information", 
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    return;
                }
                
                int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Voulez-vous enregistrer le retour de cet emprunt ?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION
                );
                
                if (confirm == JOptionPane.YES_OPTION) {
                    java.util.Date dateRetourEffective = new java.util.Date();
                    
                    float penalite = 0;
                    if (dateRetourEffective.after(dateRetourPrevue)) {
                        // Calcul du nombre de jours de retard
                        long diff = dateRetourEffective.getTime() - dateRetourPrevue.getTime();
                        long joursRetard = diff / (24 * 60 * 60 * 1000);
                        penalite = joursRetard * 100; // 100 FCFA par jour de retard
                    }
                    
                    EmpruntDAO dao = new EmpruntDAO();
                    boolean success = dao.enregistrerRetour(idEmprunt, dateRetourEffective, penalite);
                    
                    if (success) {
                        String message = "Retour enregistré avec succès !";
                        if (penalite > 0) {
                            message += "\nPénalité de retard : " + penalite + " FCFA";
                        }
                        
                        JOptionPane.showMessageDialog(
                            null,
                            message,
                            "Succès",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                        
                        new Gestion_emprunt();
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(
                            null,
                            "Erreur lors de l'enregistrement du retour",
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
            }
        }
    });

    JPanel topActionsBar = new JPanel();
    topActionsBar.setLayout(new BorderLayout());
    topActionsBar.setOpaque(false);

    topActionsBar.add(searchBar(sorter), BorderLayout.WEST);

    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
    buttonsPanel.setOpaque(false);

    buttonsPanel.add(addEmpruntButton());

    topActionsBar.add(buttonsPanel, BorderLayout.EAST);

    JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
    filterPanel.setOpaque(false);
    filterPanel.add(filterButton("Tous", true, modelTable));
    filterPanel.add(filterButton("En cours", false, modelTable));
    filterPanel.add(filterButton("Terminés", false, modelTable));
    filterPanel.add(filterButton("Retards", false, modelTable));

    JPanel barre_rech = new JPanel();
    barre_rech.setLayout(new BoxLayout(barre_rech, BoxLayout.Y_AXIS));
    barre_rech.setOpaque(false);

    barre_rech.add(header);
    barre_rech.add(Box.createVerticalStrut(15));
    barre_rech.add(topActionsBar);
    barre_rech.add(Box.createVerticalStrut(15));
    barre_rech.add(filterPanel);

    containerDroit.add(barre_rech, BorderLayout.NORTH);


    JTableHeader headerTable = table.getTableHeader();
    headerTable.setBackground(new Color(165, 11, 11, 255));
    headerTable.setForeground(Color.WHITE);
    headerTable.setFont(new Font("Segoe UI", Font.BOLD, 14));
    headerTable.setReorderingAllowed(false);
    headerTable.setOpaque(false);
    headerTable.setBorder(BorderFactory.createEmptyBorder());

    table.setTableHeader(headerTable);

    JScrollPane scrollPane = new JScrollPane(table);
    scrollPane.setOpaque(false);
    scrollPane.getViewport().setOpaque(false);
    scrollPane.setBorder(null);

    scrollPane.getVerticalScrollBar().setUnitIncrement(16);

    RoundedPanel tableContainer = new RoundedPanel(20);
    tableContainer.setLayout(new BorderLayout());
    tableContainer.setBackground(new Color(0, 0, 0, 140));
    tableContainer.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    tableContainer.setOpaque(false);

    tableContainer.add(scrollPane, BorderLayout.CENTER);

    containerDroit.add(tableContainer, BorderLayout.CENTER);


    EmpruntDAO dao = new EmpruntDAO();

    for (Emprunt u : dao.getAllEmprunts()) {
        String statut;
        java.util.Date today = new java.util.Date();
        
        if (u.getDateRetourEffective() != null) {
            statut = "Terminé";
        } else if (u.getDateRetourPrevue() != null && u.getDateRetourPrevue().before(today)) {
            statut = "En retard";
        } else {
            statut = "En cours";
        }
        
        modelTable.addRow(new Object[]{
            u.getIdEmprunt(), 
            u.getIdUtilisateur(),
            u.getIdLivre(),
            u.getDateEmprunt(),
            u.getDateRetourPrevue(),
            u.getDateRetourEffective(),
            u.getPenalite(),
            statut,
            "" 
        });
    }
    
    
    setContentPane(panel);
    setTitle("Gestion emprunts");
    setSize(1200, 650);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setVisible(true);
}

 private JLabel menuItem(String text) {
    JLabel label = new JLabel(text);
    label.setForeground(Color.WHITE);
    label.setFont(new Font("Segoe UI", Font.PLAIN, 10));
    label.setCursor(new Cursor(Cursor.HAND_CURSOR));
    label.setAlignmentX(Component.LEFT_ALIGNMENT);
    
    return label;
}


private JPanel menuTitle(String iconPath, String text, int iconSize) {

    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
    panel.setOpaque(false);
    panel.setAlignmentX(Component.LEFT_ALIGNMENT);

    ImageIcon icon = new ImageIcon(getClass().getResource(iconPath));
    Image img = icon.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH);
    JLabel iconLabel = new JLabel(new ImageIcon(img));

    JLabel title = new JLabel(text);
    title.setForeground(Color.WHITE);
    title.setFont(new Font("Segoe UI", Font.BOLD, 16));

    panel.add(iconLabel);
    panel.add(Box.createHorizontalStrut(5));
    panel.add(title);

    return panel;
}

private JLabel menuItemHover(
        String iconPath,
        String text,
        int iconSize,
        Runnable action
) {
    JLabel label = new JLabel(text);
    label.setLayout(new BorderLayout());

    if (iconPath != null) {
        ImageIcon icon = new ImageIcon(getClass().getResource(iconPath));
        Image img = icon.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH);
        label.setIcon(new ImageIcon(img));
        label.setIconTextGap(12);
    }

    label.setFont(new Font("Segoe UI", Font.PLAIN, 15));
    label.setForeground(Color.WHITE);
    label.setCursor(new Cursor(Cursor.HAND_CURSOR));


    label.setOpaque(true);
    label.setBackground(new Color(0, 0, 0, 0)); // transparent au départ

    
    label.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
    label.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
    label.setAlignmentX(Component.LEFT_ALIGNMENT);

    Color hoverBg = new Color(180, 40, 40, 180); //  rouge semi-transparent
    Color normalBg = new Color(0, 0, 0, 0);

    label.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            label.setBackground(hoverBg);
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            label.setBackground(normalBg);
        }

        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {
            action.run();
        }
    });

    return label;
}

private JPanel searchBar(TableRowSorter<DefaultTableModel> sorter){
    RoundedPanel searchPanel = new RoundedPanel(20);
    searchPanel.setLayout(new BorderLayout(10, 0));
    searchPanel.setBackground(new Color(0, 0, 0, 204));
    searchPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
    searchPanel.setOpaque(false);
    searchPanel.setPreferredSize(new Dimension(300, 40));

    ImageIcon searchIcon = new ImageIcon(
        new ImageIcon(getClass().getResource("/ressources/icons/search.png"))
                .getImage()
                .getScaledInstance(18, 18, Image.SCALE_SMOOTH)
    );
    JLabel iconLabel = new JLabel(searchIcon);

    JTextField searchField = new JTextField();
    searchField.setBorder(null);
    searchField.setOpaque(false);
    searchField.setForeground(Color.WHITE);
    searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    searchField.setCaretColor(Color.WHITE);
    searchField.setText("Rechercher par id Emprunt ou utilisateur");

    searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
    private void filter() {
        String text = searchField.getText();

        if (text.trim().isEmpty() ||
            text.equals("Rechercher par id Emprunt ou utilisateur")) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text, 0, 1));
        }
    }

    @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { filter(); }
    @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { filter(); }
    @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { filter(); }
});


    searchField.addFocusListener(new java.awt.event.FocusAdapter() {
        @Override
        public void focusGained(java.awt.event.FocusEvent e) {
            if (searchField.getText().equals("Rechercher par id Emprunt ou utilisateur")) {
                searchField.setText("");
            }
        }

        @Override
        public void focusLost(java.awt.event.FocusEvent e) {
            if (searchField.getText().isEmpty()) {
                searchField.setText("Rechercher par id Emprunt ou utilisateur");
            }
        }
    });

    searchPanel.add(iconLabel, BorderLayout.WEST);
    searchPanel.add(searchField, BorderLayout.CENTER);

    return searchPanel;
}

private JButton addEmpruntButton() {

    JButton btn = new JButton(" Enregistrer un Emprunt");

    ImageIcon plusIcon = new ImageIcon(
        new ImageIcon(getClass().getResource("/ressources/icons/plus.png"))
                .getImage()
                .getScaledInstance(14, 14, Image.SCALE_SMOOTH)
    );

    btn.setIcon(plusIcon);
    btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
    btn.setForeground(Color.WHITE);
    btn.setBackground(new Color(165, 11, 11,255));
    btn.setFocusPainted(false);
    btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

    btn.setContentAreaFilled(false);
    btn.setOpaque(true);

    btn.addActionListener(e -> {
        new Page_enregistrer_Emprunt();
        dispose();
    });

    return btn;
}

private JButton filterButton(String text, boolean isActive, DefaultTableModel model) {
    JButton btn = new JButton(text);
    btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
    btn.setForeground(Color.WHITE);
    btn.setFocusPainted(false);
    btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
    btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    btn.setContentAreaFilled(false);
    btn.setOpaque(true);
    
    if (isActive) {
        btn.setBackground(new Color(165, 11, 11, 255));
    } else {
        btn.setBackground(new Color(128, 128, 128, 180));
    }
    
    btn.addActionListener(e -> {
        Container parent = btn.getParent();
        for (Component comp : parent.getComponents()) {
            if (comp instanceof JButton) {
                JButton otherBtn = (JButton) comp;
                otherBtn.setBackground(new Color(128, 128, 128, 180));
            }
        }
        
        btn.setBackground(new Color(165, 11, 11, 255));
        
        filterTableByStatus(model, text);
    });
    
    return btn;
}

private void filterTableByStatus(DefaultTableModel model, String filterType) {
    EmpruntDAO dao = new EmpruntDAO();
    model.setRowCount(0); 
    
    for (Emprunt u : dao.getAllEmprunts()) {
        String statut;
        java.util.Date today = new java.util.Date();
        
        if (u.getDateRetourEffective() != null) {
            statut = "Terminé";
        } else if (u.getDateRetourPrevue() != null && u.getDateRetourPrevue().before(today)) {
            statut = "En retard";
        } else {
            statut = "En cours";
        }
        
        boolean shouldAdd = false;
        switch (filterType) {
            case "Tous":
                shouldAdd = true;
                break;
            case "En cours":
                shouldAdd = statut.equals("En cours");
                break;
            case "Terminés":
                shouldAdd = statut.equals("Terminé");
                break;
            case "Retards":
                shouldAdd = statut.equals("En retard");
                break;
        }
        
        if (shouldAdd) {
            model.addRow(new Object[]{
                u.getIdEmprunt(), 
                u.getIdUtilisateur(),
                u.getIdLivre(),
                u.getDateEmprunt(),
                u.getDateRetourPrevue(),
                u.getDateRetourEffective(),
                u.getPenalite(),
                statut,
                "" 
            });
        }
    }
}

}