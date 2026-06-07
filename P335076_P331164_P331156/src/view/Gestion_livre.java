package view;

import dao.LivreDAO;
import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.*;
import model.Livre;
import view.tables.action_faire_livre;
import view.tables.action_modifier_livre;

public class Gestion_livre extends JFrame {

    private JTable table;
    private DefaultTableModel modelTable;

    public Gestion_livre() {
        Inspecter();
    }

    public void Inspecter() {

        BackgroundPanel panel = new BackgroundPanel();
        panel.setLayout(new BorderLayout());

        JPanel containergauche = new RoundedPanel(20);
        containergauche.setBackground(new Color(0, 0, 0, 170));
        containergauche.setLayout(new BoxLayout(containergauche, BoxLayout.Y_AXIS));
        containergauche.setBorder(BorderFactory.createEmptyBorder(20, 15, 30, 15));

        JPanel leftWrapper = new JPanel(new GridBagLayout());
        leftWrapper.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.insets = new Insets(20, 20, 20, 0);
        gbc.fill = GridBagConstraints.NONE;
        gbc.weighty = 1.0;

        leftWrapper.add(containergauche, gbc);
        panel.add(leftWrapper, BorderLayout.WEST);

        containergauche.add(menuTitle("/ressources/icons/book.png", "<html>Bibliothèque<br>universitaire</html>", 40));
        containergauche.add(Box.createVerticalStrut(25));

        JSeparator separator = new JSeparator();
        separator.setForeground(Color.WHITE);
        separator.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        containergauche.add(separator);
        containergauche.add(Box.createVerticalStrut(10));

        containergauche.add(menuItemHover(null, "Tableau de bord", 0, () -> {
            new Tableau_de_bord();
            dispose();
        }));
        containergauche.add(Box.createVerticalStrut(10));

        containergauche.add(menuItemHover("/ressources/icons/user.png", "Utilisateurs", 18, () -> {
            new Gestion_utilisateur();
            dispose();
        }));
        containergauche.add(Box.createVerticalStrut(10));

        containergauche.add(menuItemHover("/ressources/icons/livre.png", "Livre", 18, () -> {
            new Gestion_livre();
            dispose();
        }));
        containergauche.add(Box.createVerticalStrut(10));

        containergauche.add(menuItemHover("/ressources/icons/emprunt.png", "Emprunts", 18, () -> {
            new Gestion_emprunt();
            dispose();
        }));

        containergauche.add(Box.createVerticalStrut(10));

        containergauche.add(menuItemHover("/ressources/icons/stats.png", "Statistiques", 18, () -> {
            new Page_Statistique();
            dispose();
        }));

        containergauche.add(Box.createVerticalStrut(10));

        containergauche.add(Box.createVerticalGlue());
        containergauche.add(menuItemHover("/ressources/icons/logout.png", "Déconnexion", 18, () -> {
            new Page_Acceuil();
            dispose();
        }));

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

        JLabel titre = new JLabel("Gestion des livres");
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

        String[] colonnes = {"Identifiant", "Titre", "Auteur", "ISBN", "Quantité totale", "Quantité disponible", "Actions"};
        modelTable = new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 6; 
            }
        };

        table = new JTable(modelTable);
        table.setRowHeight(32);
        table.setFillsViewportHeight(true);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setBackground(new Color(0, 0, 0, 0));
        table.setOpaque(false);
        table.setShowHorizontalLines(false);
        table.setShowVerticalLines(false);

        table.getColumn("Actions").setCellRenderer(new action_faire_livre());
        table.getColumn("Actions").setCellEditor(new action_modifier_livre(table));

        table.getColumnModel().getColumn(0).setPreferredWidth(40);  // ID
        table.getColumnModel().getColumn(1).setPreferredWidth(150); // Titre
        table.getColumnModel().getColumn(2).setPreferredWidth(120); // Auteur
        table.getColumnModel().getColumn(3).setPreferredWidth(100); // ISBN
        table.getColumnModel().getColumn(4).setPreferredWidth(80);  // Quantité totale
        table.getColumnModel().getColumn(5).setPreferredWidth(100); // Quantité disponible
        table.getColumnModel().getColumn(6).setPreferredWidth(80);  // Actions

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column
            ) {
                JLabel cell = (JLabel) super.getTableCellRendererComponent(
                    table, value, false, false, row, column
                );
                cell.setForeground(Color.WHITE);
                cell.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                cell.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                cell.setOpaque(true);

                if (row % 2 == 0) {
                    cell.setBackground(new Color(158, 158, 158, 102));
                } else {
                    cell.setBackground(new Color(0, 0, 0, 80));
                }
                return cell;
            }
        });

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modelTable);
        table.setRowSorter(sorter);

        JPanel actionsBar = new JPanel(new BorderLayout());
        actionsBar.setOpaque(false);
        actionsBar.add(searchBar(sorter), BorderLayout.WEST);
        actionsBar.add(addLivreButton(), BorderLayout.EAST);

        JPanel barre_rech = new JPanel();
        barre_rech.setLayout(new BoxLayout(barre_rech, BoxLayout.Y_AXIS));
        barre_rech.setOpaque(false);
        barre_rech.add(header);
        barre_rech.add(Box.createVerticalStrut(15));
        barre_rech.add(actionsBar);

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

        LivreDAO dao = new LivreDAO();
        for (Livre u : dao.getAllLivres()) {
            modelTable.addRow(new Object[]{
                u.getId(),
                u.getTitre(),
                u.getAuteur(),
                u.getIsbn(),
                u.getQuaniteTotal(),
                u.getQuaniteDispo(),
                "" 
            });
        }

        setContentPane(panel);
        setTitle("Gestion livres");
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

    private JLabel menuItemHover(String iconPath, String text, int iconSize, Runnable action) {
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
        label.setBackground(new Color(0, 0, 0, 0));
        label.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        label.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        Color hoverBg = new Color(180, 40, 40, 180);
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

    private JPanel searchBar(TableRowSorter<DefaultTableModel> sorter) {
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
        searchField.setText("Rechercher par Titre, Auteur ou ISBN");

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            private void filter() {
                String text = searchField.getText();
                if (text.trim().isEmpty() || text.equals("Rechercher par Titre, Auteur ou ISBN")) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text, 1, 2, 3));
                    // colonne 1 = Titre, colonne 2 = Auteur, colonne 3 = ISBN
                }
            }
            @Override public void insertUpdate(DocumentEvent e) { filter(); }
            @Override public void removeUpdate(DocumentEvent e) { filter(); }
            @Override public void changedUpdate(DocumentEvent e) { filter(); }
        });

        searchField.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (searchField.getText().equals("Rechercher par Titre, Auteur ou ISBN")) {
                    searchField.setText("");
                }
            }
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (searchField.getText().isEmpty()) {
                    searchField.setText("Rechercher par Titre, Auteur ou ISBN");
                }
            }
        });

        searchPanel.add(iconLabel, BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);

        return searchPanel;
    }

    private JButton addLivreButton() {
        JButton btn = new JButton(" Ajouter un Livre");

        ImageIcon plusIcon = new ImageIcon(
            new ImageIcon(getClass().getResource("/ressources/icons/plus.png"))
                    .getImage()
                    .getScaledInstance(14, 14, Image.SCALE_SMOOTH)
        );

        btn.setIcon(plusIcon);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(165, 11, 11, 255));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);

        btn.addActionListener(e -> {
            new Page_ajout_livre();
            dispose();
        });

        return btn;
    }
}