package view;
import dao.EmpruntDAO;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import controler.EmpruntController;
import controler.LivreController;
import controler.UtilisateurController;

public class Page_Statistique extends JFrame{

    public Page_Statistique() {
        Inspecter();
    }

    public void Inspecter() {

        BackgroundPanel panel = new BackgroundPanel();
        panel.setLayout(new BorderLayout());


        // container qui est à gauche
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



        // ajout dans le pannel principal
        panel.add(leftWrapper, BorderLayout.WEST);


        //ajout des items dans containerGauche
        containergauche.add(
                menuTitle( "/ressources/icons/book.png", "<html>Bibliothèque<br>universitaire</html>", 40 )
        );
        containergauche.add(Box.createVerticalStrut(25));

        //ligne blanche séparateur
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
                        "Statistique",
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


// container droit
        JPanel containerDroit = new RoundedPanel(20);
        containerDroit.setOpaque(false);
        containerDroit.setBackground(new Color(0, 0, 0, 170));
        containerDroit.setLayout(new BorderLayout(50, 50));
        containerDroit.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        //pour pouvoir laisser une marge au container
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

        //le header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        //le titre
        JLabel titre = new JLabel("Statistiques & Rapports");
        titre.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titre.setForeground(Color.WHITE);

        header.add(titre, BorderLayout.WEST);

        // l'icône
        ImageIcon userIcon = new ImageIcon(
                new ImageIcon(getClass().getResource("/ressources/icons/person.png"))
                        .getImage()
                        .getScaledInstance(12, 12, Image.SCALE_SMOOTH)
        );

        JLabel userLabel = new JLabel(userIcon);
        userLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        header.add(userLabel, BorderLayout.EAST);

        containerDroit.add(header, BorderLayout.NORTH);

        //ligne 1: zone affichant les livres dispo/ emprunts en cours/ utilisateurs inscrits
        JPanel contenu = new JPanel(new BorderLayout());
        contenu.setOpaque(false);

        JPanel ligne1 = new JPanel();
        ligne1.setOpaque(false);
        ligne1.setLayout(new BoxLayout(ligne1, BoxLayout.X_AXIS));

        LivreController livreController = new LivreController();
        ligne1.add(dashboardCard( new Color(243, 37, 37, 255),
                "/ressources/icons/book.png",
                String.valueOf(livreController.getNombreLivresDisponibles()),
                "Livres disponibles")
        );
        ligne1.add(Box.createHorizontalStrut(15));

        EmpruntController empruntController = new EmpruntController();
        ligne1.add(dashboardCard( new Color(0, 60, 121, 255),
                "/ressources/icons/coche.png",
                String.valueOf(empruntController.getNombreEmpruntsEnCours()),
                "Emprunts en cours")
        );
        ligne1.add(Box.createHorizontalStrut(15));

        UtilisateurController utilisateurController = new UtilisateurController();
        ligne1.add(dashboardCard( new Color(243, 126, 37, 255),
                "/ressources/icons/person.png",
                String.valueOf(utilisateurController.getNombreUtilisateurs()),
                "Utilisateurs Inscrits")
        );
        ligne1.add(Box.createHorizontalGlue());

      
        JPanel cartesContainer = new JPanel();
        cartesContainer.setOpaque(false);
        cartesContainer.setLayout(new BoxLayout(cartesContainer, BoxLayout.Y_AXIS));

        cartesContainer.add(ligne1);
        cartesContainer.add(Box.createVerticalStrut(20));

        //ligne 2: avec les deux tableaux
        JPanel ligne2 = new JPanel();
        ligne2.setOpaque(false);
        ligne2.setLayout(new BoxLayout(ligne2, BoxLayout.X_AXIS));

        // tableau gauche (livres les plus empruntés)
        String[] colsLivres = {"Titre", "Auteur", "Nb emprunts"};

        JTable tableauLivres = createSimpleTable(colsLivres);
        styliserHeader(tableauLivres);
        DefaultTableModel modelLivres = (DefaultTableModel) tableauLivres.getModel();

        EmpruntDAO dao = new EmpruntDAO();
        for (Object[] row : dao.getLivresPlusEmpruntes()) {
        modelLivres.addRow(row);
        }

        JScrollPane scrollLivres = new JScrollPane(tableauLivres);
        scrollLivres.setOpaque(false);
        scrollLivres.getViewport().setOpaque(false);
        scrollLivres.setBorder(null);

        JPanel tableLivresContainer =createTableContainer("Livres les plus empruntés", "/ressources/icons/podium.png");
        tableLivresContainer.setMaximumSize(new Dimension(420, 250));
        tableLivresContainer.add(scrollLivres, BorderLayout.CENTER);

        ligne2.add(tableLivresContainer);
        ligne2.add(Box.createHorizontalStrut(20));

        // tableau droit (utilisateurs les plus actifs)
        String[] colsUsers = {"Nom", "Matricule", "Nb emprunts"};
        JTable tableauUsers = createSimpleTable(colsUsers);
        styliserHeader(tableauUsers);
        DefaultTableModel modelUsers = (DefaultTableModel) tableauUsers.getModel();

        EmpruntDAO da0 = new EmpruntDAO();
        for (Object[] row : dao.getUtilisateursPlusActifs()) {
        modelUsers.addRow(row);
        }

        JScrollPane scrollUsers = new JScrollPane(tableauUsers);
        scrollUsers.setOpaque(false);
        scrollUsers.getViewport().setOpaque(false);
        scrollUsers.setBorder(null);

        JPanel tableUsersContainer =
        createTableContainer("Utilisateurs les plus actifs", "/ressources/icons/star.png");
        tableUsersContainer.setMaximumSize(new Dimension(420, 250));

        tableUsersContainer.add(scrollUsers, BorderLayout.CENTER);
        ligne2.add(tableUsersContainer);
        ligne2.add(Box.createHorizontalGlue());

        cartesContainer.add(ligne2);
        cartesContainer.add(Box.createVerticalStrut(25));

        // ligne 3 avec le grand tableau
        JPanel ligne3 = new JPanel();
        ligne3.setOpaque(false);
        ligne3.setLayout(new BoxLayout(ligne3, BoxLayout.X_AXIS));

       String[] colsRetard = {
        "Nom",
        "Livre",
        "Date de Retour prévu",
        "Jours retard",
        "Pénalité"
        };

        JTable tableRetard = createSimpleTable(colsRetard);
        styliserHeader(tableRetard);
        DefaultTableModel modelRetard =
                (DefaultTableModel) tableRetard.getModel();

        EmpruntDAO daoRetard = new EmpruntDAO();
        for (Object[] row : daoRetard.getEmpruntsEnRetard()) {
        modelRetard.addRow(row);
        }

        JScrollPane scrollRetard = new JScrollPane(tableRetard);
        scrollRetard.setOpaque(false);
        scrollRetard.getViewport().setOpaque(false);
        scrollRetard.setBorder(null);

        JPanel tableRetards =
        createTableContainer("Emprunts en retard", "/ressources/icons/alert.png");

        tableRetards.add(scrollRetard, BorderLayout.CENTER);
        tableRetards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 260));

        ligne3.add(tableRetards);


        cartesContainer.add(ligne3);
        contenu.add(cartesContainer, BorderLayout.CENTER);
        containerDroit.add(contenu, BorderLayout.CENTER);

        setContentPane(panel);
        setTitle("Statistique");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    //espace menu cliquable
    private JLabel menuItem(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        label.setCursor(new Cursor(Cursor.HAND_CURSOR));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }


    //Titre
    private JPanel menuTitle(String iconPath, String text, int iconSize) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.setOpaque(false);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Icône
        ImageIcon icon = new ImageIcon(getClass().getResource(iconPath));
        Image img = icon.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH);
        JLabel iconLabel = new JLabel(new ImageIcon(img));

        // Texte
        JLabel title = new JLabel(text);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));

        panel.add(iconLabel);
        panel.add(Box.createHorizontalStrut(5));
        panel.add(title);

        return panel;
    }

    // méthode pour menu cliquable et rouge au survol
    private JLabel menuItemHover(
            String iconPath,
            String text,
            int iconSize,
            Runnable action
    ) {
        JLabel label = new JLabel(text);
        label.setLayout(new BorderLayout());

        // Icône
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

    //méthode pour les carées contenants les livres dispo et autres
    private JPanel dashboardCard(
            Color bgColor,
            String iconPath,
            String number,
            String labelText
    ) {
        JPanel card = new RoundedPanel(15);
        card.setOpaque(false);
        card.setBackground(bgColor);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Ligne du haut : icône + nombre
        JPanel topRow = new JPanel();
        topRow.setOpaque(false);
        topRow.setLayout(new BoxLayout(topRow, BoxLayout.X_AXIS));

        ImageIcon icon = new ImageIcon(
                new ImageIcon(getClass().getResource(iconPath))
                        .getImage()
                        .getScaledInstance(25, 25, Image.SCALE_SMOOTH)
        );
        JLabel iconLabel = new JLabel(icon);

        JLabel numberLabel = new JLabel(number);
        numberLabel.setFont(new Font("Segoe UI", Font.BOLD, 25));
        numberLabel.setForeground(Color.WHITE);

        topRow.add(iconLabel);
        topRow.add(Box.createHorizontalStrut(5));
        topRow.add(numberLabel);
        topRow.add(Box.createHorizontalGlue());

        //  Texte en bas
        JLabel textLabel = new JLabel(labelText);
        textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textLabel.setForeground(Color.WHITE);

        card.add(topRow);
        card.add(Box.createVerticalStrut(0));
        card.add(textLabel);

        card.setPreferredSize(new Dimension(300, 70));
        card.setMaximumSize(new Dimension(300, 120));

        return card;
    }

    //méthode pour l'affichage des 3 tableaux
    private JPanel createTableContainer( String title,String iconPath ) {
    JPanel container = new RoundedPanel(15);
    container.setOpaque(false);
    container.setBackground(new Color(0, 0, 0, 150));
    container.setLayout(new BorderLayout());
    container.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

    // header du tableau
    JPanel header = new JPanel();
    header.setOpaque(true);
    header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));
    header.setBackground(new Color(165,11,11,255));
    // l'icône
    ImageIcon icon = new ImageIcon(
            new ImageIcon(getClass().getResource(iconPath))
                    .getImage()
                    .getScaledInstance(12, 12, Image.SCALE_SMOOTH)
    );
    JLabel iconLabel = new JLabel(icon);
    // Titre
    JLabel titleLabel = new JLabel(title);
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    titleLabel.setForeground(Color.WHITE);

    header.add(iconLabel);
    header.add(Box.createHorizontalStrut(8));
    header.add(titleLabel);
    header.add(Box.createHorizontalGlue());

    container.add(header, BorderLayout.NORTH);

    JPanel tableArea = new JPanel();
    tableArea.setOpaque(false);

    container.add(tableArea, BorderLayout.CENTER);

    return container;
}

//méthode pour créer les JTable
private JTable createSimpleTable(String[] columns) {

    DefaultTableModel model = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    JTable table = new JTable(model);
    table.setRowHeight(30);
    table.setShowGrid(false);
    table.setOpaque(false);
    table.setFillsViewportHeight(true);
    table.setForeground(Color.WHITE);
    table.setFont(new Font("Segoe UI", Font.PLAIN, 13));

    table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {

            JLabel cell = (JLabel) super.getTableCellRendererComponent(
                    table, value, false, false, row, column);

            cell.setForeground(Color.WHITE);
            cell.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            cell.setOpaque(true);

            cell.setBackground(
                    row % 2 == 0
                            ? new Color(255, 255, 255, 40)
                            : new Color(0, 0, 0, 60)
            );

            return cell;
        }
    });

    return table;
}

private void styliserHeader(JTable table) {
    JTableHeader header = table.getTableHeader();
    header.setOpaque(false);
    header.setBackground(new Color(0, 0, 0, 0));
    header.setForeground(Color.WHITE);
    header.setFont(new Font("Segoe UI", Font.BOLD, 13));

    header.setDefaultRenderer(new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {

            JLabel label = (JLabel) super.getTableCellRendererComponent(
                    table, value, false, false, row, column
            );

            label.setHorizontalAlignment(JLabel.LEFT);
            label.setForeground(Color.WHITE);
            label.setFont(new Font("Segoe UI", Font.BOLD, 13));
            label.setOpaque(true);
            label.setBackground(new Color(0, 0, 0, 150)); // fondu
            label.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

            return label;
        }
    });
}






  
}
