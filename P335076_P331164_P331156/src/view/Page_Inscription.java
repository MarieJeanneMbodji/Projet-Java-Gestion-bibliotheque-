package view;
import dao.authentificationDao;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import model.authentification;

public class Page_Inscription extends JFrame {
     final private Font acceuilFont = new Font("Segeo print", Font.BOLD, 45);
     public Page_Inscription() {
            Inscription();
    }

    public void Inscription() {

        BackgroundPanel panel = new BackgroundPanel();
    
         //pannel texte
        JLabel lbWelcome = new JLabel(
    "Inscription",
        SwingConstants.CENTER
        );

        lbWelcome.setFont(acceuilFont);
        lbWelcome.setBounds(50, 50, 500, 60); 
        lbWelcome.setForeground(Color.WHITE);
        lbWelcome.setAlignmentX(Component.CENTER_ALIGNMENT);


         // Panel Container
        RoundedPanel container = new RoundedPanel(30);
        container.setBackground(new Color(245, 245, 245, 255));
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        container.setPreferredSize(new Dimension(350, 350));


         //Les TextFiels
        RoundedTextField nom =new RoundedTextField("Nom & Prenom", "/ressources/icons/user.png");
        nom.setPreferredSize(new Dimension(300, 45));
        nom.setAlignmentX(Component.CENTER_ALIGNMENT);

        RoundedTextField email = new RoundedTextField("Email", "/ressources/icons/email.png");
        email.setPreferredSize(new Dimension(300, 45));
        email.setAlignmentX(Component.CENTER_ALIGNMENT);


        RoundedTextField matricule =new RoundedTextField("Matricule", "/ressources/icons/matricule.png");
        matricule.setPreferredSize(new Dimension(300, 45));
        matricule.setAlignmentX(Component.CENTER_ALIGNMENT);


        RoundedTextField password =new RoundedTextField("Mot de passe", "/ressources/icons/lock.png");
        password.setPreferredSize(new Dimension(300, 45));
        password.setAlignmentX(Component.CENTER_ALIGNMENT);


         // bouton s'inscrire
        RoundedButton btnInscription = new RoundedButton("S'inscrire", 20);
        btnInscription.setFont(new Font("Segeo print", Font.BOLD, 20));
        btnInscription.setMaximumSize(new Dimension(200, 45));
        btnInscription.setBackground(Color.WHITE);
        btnInscription.setForeground(new Color(173, 100, 69));
        btnInscription.setAlignmentX(Component.CENTER_ALIGNMENT);
        //le bouton Inscription nous dirige vers la page Tableau de bord
        btnInscription.addActionListener(e -> {

        String nomPrenomTxt = nom.getText().trim();
        String emailTxt = email.getText().trim();
        String matriculeTxt = matricule.getText().trim();
        String mot_passeTxt= password.getText().trim();

        if (nomPrenomTxt.isEmpty() || emailTxt.isEmpty() || matriculeTxt.isEmpty() || mot_passeTxt.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Veuillez remplir tous les champs",
                "Erreur",
                JOptionPane.ERROR_MESSAGE
        );
        return;
        }

        authentification u = new authentification(nomPrenomTxt, emailTxt, matriculeTxt, mot_passeTxt);
        authentificationDao dao= new authentificationDao();

    if (dao.inscrire(u)) {
        JOptionPane.showMessageDialog(
                this,
                "Utilisateur ajouté avec succès",
                "Succès",
                JOptionPane.INFORMATION_MESSAGE
        );
            new Tableau_de_bord(); 
            dispose();            
        }else {
        JOptionPane.showMessageDialog(
                this,
                "Erreur lors de l'enregistrement",
                "Erreur",
                JOptionPane.ERROR_MESSAGE
        );
    }
});


        // champs creer se connecter à son compte
         JLabel lblRegister = new JLabel(
    "<html><span style='color:#A65A2E'>Vous avez déjà un compte ? <u>Se Connecter</u></span></html>"
    );
    lblRegister.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    lblRegister.setAlignmentX(Component.CENTER_ALIGNMENT);
    lblRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));

    lblRegister.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            new Page_Connexion();
            dispose(); // ferme la page connexion
        }
    });

         //ajouts dans Container
        container.add(nom);
        container.add(Box.createVerticalStrut(15));

        container.add(email);
        container.add(Box.createVerticalStrut(15));

        container.add(matricule);
        container.add(Box.createVerticalStrut(15));

        container.add(password);
        container.add(Box.createVerticalStrut(15));

        container.add(btnInscription);
        container.add(Box.createVerticalStrut(10));

        container.add(lblRegister);
        

         // Global
        JPanel global = new JPanel();
        global.setLayout(new BoxLayout(global, BoxLayout.Y_AXIS));
        global.setOpaque(false);

        global.add(lbWelcome);
        global.add(Box.createVerticalStrut(60));
        global.add(container);

    

        panel.add(global);

        setContentPane(panel);
        setTitle("Page Inscription");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

    }
}
