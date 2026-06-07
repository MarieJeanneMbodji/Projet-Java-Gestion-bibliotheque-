package view;

import dao.LivreDAO;
import java.awt.*;
import javax.swing.*;
import model.Livre;

public class Page_ajout_livre extends JFrame {

    final private Font acceuilFont = new Font("Segeo print", Font.BOLD, 35);

    public Page_ajout_livre() {
        ajout_livre();
    }

    public void ajout_livre() {

        BackgroundPanel panel = new BackgroundPanel();

        //Titre
        JLabel lbWelcome = new JLabel("Ajouter un Livre", SwingConstants.CENTER);
        lbWelcome.setFont(acceuilFont);
        lbWelcome.setForeground(Color.white);
        lbWelcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Container
        RoundedPanel container = new RoundedPanel(30);
        container.setBackground(new Color(245, 245, 245, 255));
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        container.setPreferredSize(new Dimension(500, 450));
        container.setMaximumSize(new Dimension(500, 500));
        container.setMinimumSize(new Dimension(500, 500));
        container.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Labels
        JLabel lbLivre = new JLabel("Titre du Livre");
        JLabel lbAuteur = new JLabel("Auteur");
        JLabel lbISBN = new JLabel("ISBN");
        JLabel lbTotal = new JLabel("Quantité Totale");
        JLabel lbDisponible = new JLabel("Quantité Disponible");

        lbLivre.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbAuteur.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbISBN.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbTotal.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbDisponible.setAlignmentX(Component.LEFT_ALIGNMENT);

        //Champs
        RoundedTextFieldNoIcon Titre = new RoundedTextFieldNoIcon("Titre");
        RoundedTextFieldNoIcon Auteur = new RoundedTextFieldNoIcon("Auteur");
        RoundedTextFieldNoIcon ISBN = new RoundedTextFieldNoIcon("ISBN");
        RoundedTextFieldNoIcon Quantite_totale = new RoundedTextFieldNoIcon("Quantité Totale");
        RoundedTextFieldNoIcon Quantite_Disponible = new RoundedTextFieldNoIcon("Quantité Disponible");

        Titre.setPreferredSize(new Dimension(300, 45));
        Auteur.setPreferredSize(new Dimension(300, 45));
        ISBN.setPreferredSize(new Dimension(300, 45));
        Quantite_totale.setPreferredSize(new Dimension(300, 45));
        Quantite_Disponible.setPreferredSize(new Dimension(300, 45));


        Titre.setAlignmentX(Component.LEFT_ALIGNMENT);
        Auteur.setAlignmentX(Component.LEFT_ALIGNMENT);
        ISBN.setAlignmentX(Component.LEFT_ALIGNMENT);
        Quantite_totale.setAlignmentX(Component.LEFT_ALIGNMENT);
        Quantite_Disponible.setAlignmentX(Component.LEFT_ALIGNMENT);


        //Boutons
        RoundedButton btnEnregistrer = new RoundedButton("Enregistrer", 20);
        btnEnregistrer.setFont(new Font("Segeo print", Font.BOLD, 20));
        btnEnregistrer.setMaximumSize(new Dimension(200, 45));
        btnEnregistrer.setBackground(new Color(160, 20, 20));
        btnEnregistrer.setForeground(Color.white);
        btnEnregistrer.addActionListener(e -> {
        String TitreTxt = Titre.getText().trim();
        String AuteurTxt = Auteur.getText().trim();
        String ISBNTxt = ISBN.getText().trim();
        int quantiteTotale = Integer.parseInt(Quantite_totale.getText().trim());
        int quantiteDisponible = Integer.parseInt(Quantite_Disponible.getText().trim());
        

        if (TitreTxt.isEmpty() || AuteurTxt.isEmpty() || ISBNTxt.isEmpty() ) {
            JOptionPane.showMessageDialog(
                this,
                "Veuillez remplir tous les champs",
                "Erreur",
                JOptionPane.ERROR_MESSAGE
        );
        return;
    }

    Livre u = new Livre(
            0, 
            TitreTxt,
            AuteurTxt,
            ISBNTxt,
            quantiteTotale ,
            quantiteDisponible

    );

    LivreDAO dao = new LivreDAO();

    if (dao.ajouterLivre(u)) {
        JOptionPane.showMessageDialog(
                this,
                "Livre ajouté avec succès",
                "Succès",
                JOptionPane.INFORMATION_MESSAGE
        );

        new Gestion_livre();
        dispose();

    } else {
        JOptionPane.showMessageDialog(
                this,
                "Erreur lors de l'enregistrement",
                "Erreur",
                JOptionPane.ERROR_MESSAGE
        );
    }
});



        RoundedButton btnAnnuler = new RoundedButton("Annuler", 20);
        btnAnnuler.setFont(new Font("Segeo print", Font.BOLD, 20));
        btnAnnuler.setMaximumSize(new Dimension(200, 45));
        btnAnnuler.setBackground(Color.white);
        btnAnnuler.setForeground(Color.black);
        btnAnnuler.addActionListener(e -> {
            new Gestion_livre(); 
            dispose();            
        });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        btnPanel.setOpaque(false);
        btnPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnPanel.add(btnAnnuler);
        btnPanel.add(Box.createHorizontalStrut(150));
        btnPanel.add(btnEnregistrer);


        //Ajout au container
        container.add(lbLivre);
        container.add(Box.createVerticalStrut(5));
        container.add(Titre);
        container.add(Box.createVerticalStrut(15));

        container.add(lbAuteur);
        container.add(Box.createVerticalStrut(5));
        container.add(Auteur);
        container.add(Box.createVerticalStrut(15));

        container.add(lbISBN);
        container.add(Box.createVerticalStrut(5));
        container.add(ISBN);
        container.add(Box.createVerticalStrut(15));

        container.add(lbTotal);
        container.add(Box.createVerticalStrut(5));
        container.add(Quantite_totale);
        container.add(Box.createVerticalStrut(15));

        container.add(lbDisponible);
        container.add(Box.createVerticalStrut(5));
        container.add(Quantite_Disponible);
        container.add(Box.createVerticalStrut(20));

        container.add(btnPanel);

        // Global
        JPanel global = new JPanel();
        global.setLayout(new BoxLayout(global, BoxLayout.Y_AXIS));
        global.setOpaque(false);

        global.add(lbWelcome);
        global.add(Box.createVerticalStrut(50));
        global.add(container);

        panel.add(global);

        setContentPane(panel);
        setTitle("Page Ajout Livre");
        setSize(600, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    
}
