package view;
import controler.EmpruntController;
import controler.LivreController;
import controler.UtilisateurController;
import java.awt.*;
import javax.swing.*;

public class Tableau_de_bord extends JFrame{

     public Tableau_de_bord() {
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
        "Livre",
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

    //le header avec titre, icône utilisateur et bouton rafraîchir
    JPanel header = new JPanel(new BorderLayout());
    header.setOpaque(false);

    //le titre à gauche
    JLabel titre = new JLabel("Tableau de bord");
    titre.setFont(new Font("Segoe UI", Font.BOLD, 26));
    titre.setForeground(Color.WHITE);
    header.add(titre, BorderLayout.WEST);

    // Panel pour les éléments à droite (bouton rafraîchir + icône utilisateur)
    JPanel rightHeaderPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
    rightHeaderPanel.setOpaque(false);

    // Bouton rafraîchir
    JButton btnRefresh = new JButton("⟳ Rafraîchir");
    btnRefresh.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    btnRefresh.setForeground(Color.WHITE);
    btnRefresh.setBackground(new Color(165, 11, 11));
    btnRefresh.setFocusPainted(false);
    btnRefresh.setBorderPainted(false);
    btnRefresh.setCursor(new Cursor(Cursor.HAND_CURSOR));
    btnRefresh.setOpaque(true);
    btnRefresh.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

    btnRefresh.addActionListener(e -> {
        dispose();
        new Tableau_de_bord();
    });

    // l'icône utilisateur
    ImageIcon userIcon = new ImageIcon(
        new ImageIcon(getClass().getResource("/ressources/icons/person.png"))
            .getImage()
            .getScaledInstance(12, 12, Image.SCALE_SMOOTH)
    );
    JLabel userLabel = new JLabel(userIcon);
    userLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

    rightHeaderPanel.add(btnRefresh);
    rightHeaderPanel.add(userLabel);

    header.add(rightHeaderPanel, BorderLayout.EAST);

    containerDroit.add(header, BorderLayout.NORTH);

    //zone affichant les livres dispo/ emprunts en cours/ utilisateurs inscrits
    JPanel contenu = new JPanel(new BorderLayout());
    contenu.setOpaque(false);

    JPanel ligne1 = new JPanel();
    ligne1.setOpaque(false);
    ligne1.setLayout(new BoxLayout(ligne1, BoxLayout.X_AXIS));

    LivreController livreController = new LivreController();
    ligne1.add(
    dashboardCard(
        new Color(243, 37, 37, 255),
        "/ressources/icons/book.png",
        String.valueOf(livreController.getNombreLivresDisponibles()),
        "Livres disponibles"
    )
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
    
    //la deuxième ligne 
    JPanel ligne2 = new JPanel();
    ligne2.setOpaque(false);
    ligne2.setLayout(new BoxLayout(ligne2, BoxLayout.X_AXIS));

    ligne2.add(
    actionCard(
        new Color(165, 11, 11),
        "/ressources/icons/person.png",
        "Gestion des utilisateurs",
        () -> {
            new Gestion_utilisateur();
            dispose();
        }
    )
    );

    ligne2.add(Box.createHorizontalStrut(20));

    ligne2.add(
    actionCard(
        new Color(38, 107, 27),
        "/ressources/icons/livre.png",
        "Gestion des livres",
        () -> {
            new Gestion_livre();
            dispose();
        }
    )
    );

    ligne2.add(Box.createHorizontalGlue()); 

    //la troixième ligne 
    JPanel ligne3 = new JPanel();
    ligne3.setOpaque(false);
    ligne3.setLayout(new BoxLayout(ligne3, BoxLayout.X_AXIS));
   ligne3.add(
    actionCard3(
        new Color(0, 60, 121,255),
        "/ressources/icons/livre_coche.png",
        "Gestion des Emprunts",
        () -> {
            new Gestion_emprunt();
            dispose();
        }
    )
    );

    ligne3.add(Box.createHorizontalGlue());

    //empilation des lignes
    JPanel cartesContainer = new JPanel();
    cartesContainer.setOpaque(false);
    cartesContainer.setLayout(new BoxLayout(cartesContainer, BoxLayout.Y_AXIS));

    cartesContainer.add(ligne1);
    cartesContainer.add(Box.createVerticalStrut(20));
    cartesContainer.add(ligne2);
    cartesContainer.add(Box.createVerticalStrut(20));
    cartesContainer.add(ligne3);

    contenu.add(cartesContainer, BorderLayout.NORTH);

    containerDroit.add(contenu, BorderLayout.CENTER);
    
    setContentPane(panel);
    setTitle("Tableau de bord");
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
            .getScaledInstance(30, 30, Image.SCALE_SMOOTH)
    );
    JLabel iconLabel = new JLabel(icon);

    JLabel numberLabel = new JLabel(number);
    numberLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
    numberLabel.setForeground(Color.WHITE);

    topRow.add(iconLabel);
    topRow.add(Box.createHorizontalStrut(10));
    topRow.add(numberLabel);
    topRow.add(Box.createHorizontalGlue());

    //  Texte en bas
    JLabel textLabel = new JLabel(labelText);
    textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    textLabel.setForeground(Color.WHITE);

    card.add(topRow);
    card.add(Box.createVerticalStrut(5));
    card.add(textLabel);

    card.setPreferredSize(new Dimension(180, 120));
    card.setMaximumSize(new Dimension(180, 120));

    return card;
}

//méthode pour gérer les cartes de la deuxième ligne
private JPanel actionCard(
        Color bgColor,
        String iconPath,
        String text,
        Runnable action
) {
    JPanel card = new RoundedPanel(15);
    card.setOpaque(false);
    card.setBackground(bgColor);
    card.setLayout(new BoxLayout(card, BoxLayout.X_AXIS));
    card.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
    card.setCursor(new Cursor(Cursor.HAND_CURSOR));

    ImageIcon icon = new ImageIcon(
        new ImageIcon(getClass().getResource(iconPath))
            .getImage()
            .getScaledInstance(26, 26, Image.SCALE_SMOOTH)
    );
    JLabel iconLabel = new JLabel(icon);

    JLabel textLabel = new JLabel(text);
    textLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    textLabel.setForeground(Color.WHITE);

    card.add(iconLabel);
    card.add(Box.createHorizontalStrut(25));
    card.add(textLabel);
    card.add(Box.createHorizontalGlue());

    card.setPreferredSize(new Dimension(280, 80));
    card.setMaximumSize(new Dimension(280, 80));

    // clic
    card.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {
            action.run();
        }
    });

    return card;
}

//méthode pour gérer les cartes de la troixième ligne
private JPanel actionCard3(
        Color bgColor,
        String iconPath,
        String text,
        Runnable action
) {
    JPanel card = new RoundedPanel(15);
    card.setOpaque(false);
    card.setBackground(bgColor);
    card.setLayout(new BoxLayout(card, BoxLayout.X_AXIS));
    card.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
    card.setCursor(new Cursor(Cursor.HAND_CURSOR));

    ImageIcon icon = new ImageIcon(
        new ImageIcon(getClass().getResource(iconPath))
            .getImage()
            .getScaledInstance(50, 50, Image.SCALE_SMOOTH)
    );
    JLabel iconLabel = new JLabel(icon);

    JLabel textLabel = new JLabel(text);
    textLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
    textLabel.setForeground(Color.WHITE);

    card.add(iconLabel);
    card.add(Box.createHorizontalStrut(50));
    card.add(textLabel);
    card.add(Box.createHorizontalGlue());

    card.setPreferredSize(new Dimension(500, 100));
    card.setMaximumSize(new Dimension(500, 100));

    // clic
    card.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {
            action.run();
        }
    });

    return card;
}

}