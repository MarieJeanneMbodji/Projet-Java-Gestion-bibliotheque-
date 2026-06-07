package view;
import controler.authentificationController;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;



public class Page_Connexion extends JFrame  {

    final private Font acceuilFont = new Font("Segeo print", Font.BOLD, 25);

    private authentificationController controller
        = new authentificationController();


    public Page_Connexion() {
        Connexion();
    }

    public void Connexion() {

        BackgroundPanel panel = new BackgroundPanel();
    
         //pannel texte
        JLabel lbWelcome = new JLabel(
    "Connexion à votre espace",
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
        container.setPreferredSize(new Dimension(350, 250));

        
        //Les TextFiels
        RoundedTextField matricule =new RoundedTextField("Matricule", "/ressources/icons/user.png");
        matricule.setPreferredSize(new Dimension(300, 45));
        matricule.setAlignmentX(Component.CENTER_ALIGNMENT);

        RoundedTextField password = new RoundedTextField("Mot de passe", "/ressources/icons/lock.png");
        password.setPreferredSize(new Dimension(300, 45));
        password.setAlignmentX(Component.CENTER_ALIGNMENT);

        // bouton se connecter
        RoundedButton btnConnexion = new RoundedButton("Se connecter", 20);
        btnConnexion.setFont(new Font("Segeo print", Font.BOLD, 20));
        btnConnexion.setMaximumSize(new Dimension(200, 45));
        btnConnexion.setBackground(Color.WHITE);
        btnConnexion.setForeground(new Color(173, 100, 69));
        btnConnexion.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnConnexion.addActionListener(e -> {  
            
            //appel de la fonction connecter du controller pour vérifier les infos si c correcte il se connecte
            boolean ok = controller.connecter(
            matricule.getText(),
            password.getText()
    );

    if (ok) {
        JOptionPane.showMessageDialog(this,
                "Connexion réussie !");

        // c pour la redirection vers la page d'accueil si la connexion est bonne 
        new Tableau_de_bord(); 
        dispose();

    } else {
        int choix = JOptionPane.showConfirmDialog(
                this,
                "Compte inexistant ou mot de passe incorrect.\nCréer un compte ?",
                "Erreur de connexion",
                JOptionPane.YES_NO_OPTION
        );

        // ici c pour lui proposer de créer un compte si le mot de passe ou le matricule est incorrect
        if (choix == JOptionPane.YES_OPTION) {
            new Page_Inscription();
            dispose();
        }
    }
            
});

       JLabel lblRegister = new JLabel(
    "<html><span style='color:#A65A2E'>Vous n’avez pas de compte ? <u>Créer un compte</u></span></html>"
    );
    lblRegister.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    lblRegister.setAlignmentX(Component.CENTER_ALIGNMENT);
    lblRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));

    lblRegister.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            new Page_Inscription();
            dispose(); // ferme la page connexion
        }
    });



        container.add(matricule);
        container.add(Box.createVerticalStrut(15));

        container.add(password);
        container.add(Box.createVerticalStrut(15));

        container.add(btnConnexion);
        container.add(Box.createVerticalStrut(20));

        container.add(lblRegister);


        // Global
        JPanel global = new JPanel();
        global.setLayout(new BoxLayout(global, BoxLayout.Y_AXIS));
        global.setOpaque(false);

        global.add(lbWelcome);
        global.add(Box.createVerticalStrut(30));
        global.add(container);

        panel.add(global);

        setContentPane(panel);
        setTitle("Page Connexion");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

    }

    

}
