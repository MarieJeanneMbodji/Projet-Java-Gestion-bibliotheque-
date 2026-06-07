package view;

import java.awt.*;
import javax.swing.*;
import dao.UtilisateurDAO;
import model.Utilisateur;

public class Page_ajout_utilisateur extends JFrame {

    final private Font acceuilFont = new Font("Segeo print", Font.BOLD, 35);

    public Page_ajout_utilisateur() {
        ajout_utilisateur();
    }

    public void ajout_utilisateur() {

        BackgroundPanel panel = new BackgroundPanel();

        //Titre
        JLabel lbWelcome = new JLabel("Ajouter un Utilisateur", SwingConstants.CENTER);
        lbWelcome.setFont(acceuilFont);
        lbWelcome.setForeground(Color.white);
        lbWelcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Container
        RoundedPanel container = new RoundedPanel(30);
        container.setBackground(new Color(245, 245, 245, 255));
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        container.setPreferredSize(new Dimension(450, 450));
        container.setMaximumSize(new Dimension(500, 500));
        container.setMinimumSize(new Dimension(500, 500));
        container.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Labels
        JLabel lbid = new JLabel("Identifiant");
        JLabel lbNom = new JLabel("Nom");
        JLabel lbPrenom = new JLabel("Prénom");
        JLabel lbMatricule = new JLabel("Matricule");
        JLabel lbType = new JLabel("Type d'utilisateur");

        lbNom.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbPrenom.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbid.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbMatricule.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbType.setAlignmentX(Component.LEFT_ALIGNMENT);

        //Champs
        RoundedTextFieldNoIcon id = new RoundedTextFieldNoIcon("Identifiant");
        RoundedTextFieldNoIcon nom = new RoundedTextFieldNoIcon("Nom");
        RoundedTextFieldNoIcon prenom = new RoundedTextFieldNoIcon("Prenom");
        RoundedTextFieldNoIcon matricule = new RoundedTextFieldNoIcon("Matricule");

        nom.setPreferredSize(new Dimension(300, 45));
        prenom.setPreferredSize(new Dimension(300, 45));
        id.setPreferredSize(new Dimension(300, 45));
        matricule.setPreferredSize(new Dimension(300, 45));

        nom.setAlignmentX(Component.LEFT_ALIGNMENT);
        prenom.setAlignmentX(Component.LEFT_ALIGNMENT);
        id.setAlignmentX(Component.LEFT_ALIGNMENT);
        matricule.setAlignmentX(Component.LEFT_ALIGNMENT);

        //ComboBox
        JComboBox<String> comboBoxTypeUtilisateur = new JComboBox<>();
        comboBoxTypeUtilisateur.addItem("Etudiant");
        comboBoxTypeUtilisateur.addItem("Enseignant");
        comboBoxTypeUtilisateur.setPreferredSize(new Dimension(300, 45));
        comboBoxTypeUtilisateur.setBackground(Color.white);
        comboBoxTypeUtilisateur.setAlignmentX(Component.LEFT_ALIGNMENT);

        //Boutons
        RoundedButton btnEnregistrer = new RoundedButton("Enregistrer", 20);
        btnEnregistrer.setFont(new Font("Segeo print", Font.BOLD, 20));
        btnEnregistrer.setMaximumSize(new Dimension(200, 45));
        btnEnregistrer.setBackground(new Color(160, 20, 20));
        btnEnregistrer.setForeground(Color.white);
        btnEnregistrer.addActionListener(e -> {
        String nomTxt = nom.getText().trim();
        String prenomTxt = prenom.getText().trim();
        String matriculeTxt = matricule.getText().trim();
        String typeTxt = comboBoxTypeUtilisateur.getSelectedItem().toString();

        if (nomTxt.isEmpty() || prenomTxt.isEmpty() || matriculeTxt.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Veuillez remplir tous les champs",
                "Erreur",
                JOptionPane.ERROR_MESSAGE
        );
        return;
    }

    Utilisateur u = new Utilisateur(
            0, // l'id sera généré par la base
            nomTxt,
            prenomTxt,
            matriculeTxt,
            typeTxt
    );

    UtilisateurDAO dao = new UtilisateurDAO();

    if (dao.ajouterUtilisateur(u)) {
        JOptionPane.showMessageDialog(
                this,
                "Utilisateur ajouté avec succès",
                "Succès",
                JOptionPane.INFORMATION_MESSAGE
        );

        new Gestion_utilisateur();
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
            new Gestion_utilisateur(); 
            dispose();            
        });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        btnPanel.setOpaque(false);
        btnPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnPanel.add(btnAnnuler);
        btnPanel.add(Box.createHorizontalStrut(110));
        btnPanel.add(btnEnregistrer);

        container.add(lbNom);
        container.add(Box.createVerticalStrut(5));
        container.add(nom);
        container.add(Box.createVerticalStrut(15));

        container.add(lbPrenom);
        container.add(Box.createVerticalStrut(5));
        container.add(prenom);
        container.add(Box.createVerticalStrut(15));

        container.add(lbid);
        container.add(Box.createVerticalStrut(5));
        container.add(id);
        container.add(Box.createVerticalStrut(15));

        container.add(lbMatricule);
        container.add(Box.createVerticalStrut(5));
        container.add(matricule);
        container.add(Box.createVerticalStrut(15));

        container.add(lbType);
        container.add(Box.createVerticalStrut(5));
        container.add(comboBoxTypeUtilisateur);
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
        setTitle("Page Ajout utilisateur");
        setSize(600, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }


}
