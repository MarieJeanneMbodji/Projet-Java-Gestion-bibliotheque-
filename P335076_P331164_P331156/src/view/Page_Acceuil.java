package view;
import java.awt.*;
import javax.swing.*;

public class Page_Acceuil extends JFrame {
     final private Font acceuilFont= new Font("Segeo print", Font.BOLD, 25);

    public Page_Acceuil() {
        initialise();
    }

    public void initialise() {
       
        JPanel acceuilPanel= new JPanel();
        acceuilPanel.setLayout(new BorderLayout());


        BackgroundPanel panel = new BackgroundPanel();
        panel.setLayout(null);

        //Pannel Bienvenu
        JLabel lbWelcome = new JLabel(
    "<html><center>Bienvenu à la<br>BIBLIOTHÈQUE UNIVERSITAIRE</center></html>",
        SwingConstants.CENTER
        );

        lbWelcome.setFont(acceuilFont);
        lbWelcome.setBounds(50, 200, 500, 60); 
        lbWelcome.setForeground(Color.WHITE);


        // bouton Commencer
        JButton Commencer = new JButton("Commencer");
        Commencer.setFont(acceuilFont);
        Commencer.setBounds(200, 480, 200, 40);
        Commencer.setBackground(new Color(255, 255, 255, 255));
        Commencer.setForeground(new Color(173, 100, 69, 255));
        Commencer.setOpaque(true);
        Commencer.setBorderPainted(false);
        Commencer.setFocusPainted(false);
        //le bouton Commencer nous dirige vers la page Connexion
        Commencer.addActionListener(e -> {
            new Page_Connexion(); // ouvrir la page connexion
            dispose();            // fermer la page accueil
        });



        panel.add(lbWelcome);
        panel.add(Commencer);

        setContentPane(panel);
        setTitle("Page Accueil");
        setSize(600, 600);
        setMinimumSize(new Dimension(400, 400));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        
    }

    public static void main(String[] args) {
        new Page_Acceuil();
        
    }
}
