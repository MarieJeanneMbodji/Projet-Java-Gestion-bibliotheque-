package view;

import java.awt.*;
import javax.swing.*;
import controler.EmpruntController;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Page_enregistrer_Emprunt extends JFrame {

    final private Font acceuilFont = new Font("Segeo print", Font.BOLD, 35);

    public Page_enregistrer_Emprunt() {
        enregistrer_Emprunt();
    }

    public void enregistrer_Emprunt() {

        BackgroundPanel panel = new BackgroundPanel();

        // Titre
        JLabel lbWelcome = new JLabel("Enregistrer un Emprunt", SwingConstants.CENTER);
        lbWelcome.setFont(acceuilFont);
        lbWelcome.setForeground(Color.white);
        lbWelcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Container
        RoundedPanel container = new RoundedPanel(30);
        container.setBackground(new Color(245, 245, 245, 255));
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        container.setPreferredSize(new Dimension(500, 450));
        container.setMaximumSize(new Dimension(500, 500));
        container.setMinimumSize(new Dimension(500, 500));
        container.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lbUtilisateur = new JLabel("ID Utilisateur");
        JLabel lbLivre = new JLabel("Livre");
        JLabel lbEmprunt = new JLabel("Date d'Emprunt");
        JLabel lbRetour = new JLabel("Date de Retour");

        lbUtilisateur.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbLivre.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbEmprunt.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbRetour.setAlignmentX(Component.LEFT_ALIGNMENT);

        RoundedTextFieldNoIcon Utilisateur = new RoundedTextFieldNoIcon("ID Utilisateur");
        
        // ComboBox pour sélectionner le livre par son titre
        JComboBox<String> comboLivres = new JComboBox<>();
        comboLivres.setPreferredSize(new Dimension(460, 45));
        comboLivres.setMaximumSize(new Dimension(460, 45));
        comboLivres.setMinimumSize(new Dimension(460, 45));
        comboLivres.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboLivres.setAlignmentX(Component.LEFT_ALIGNMENT);
        comboLivres.setBackground(Color.WHITE);
        
        // Charger les livres disponibles depuis la base de données
        try {
            java.sql.Connection conn = utils.bdConnexion.getConnection();
            String sql = "SELECT id_livre, titre, quantite_disponible FROM Livres WHERE quantite_disponible > 0 ORDER BY titre";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            java.sql.ResultSet rs = pst.executeQuery();
            
            comboLivres.addItem("-- Sélectionnez un livre --");
            while (rs.next()) {
                int id = rs.getInt("id_livre");
                String titre = rs.getString("titre");
                int qte = rs.getInt("quantite_disponible");
                comboLivres.addItem(titre + " (ID: " + id + ", Dispo: " + qte + ")");
            }
            
            rs.close();
            pst.close();
            conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des livres", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
        
        RoundedTextFieldNoIcon txtDateEmprunt = new RoundedTextFieldNoIcon("Date d'Emprunt");
        RoundedTextFieldNoIcon txtDateRetour = new RoundedTextFieldNoIcon("Date de Retour");

        Utilisateur.setPreferredSize(new Dimension(300, 45));
        txtDateEmprunt.setPreferredSize(new Dimension(300, 45));
        txtDateRetour.setPreferredSize(new Dimension(300, 45));

        Utilisateur.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtDateEmprunt.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtDateRetour.setAlignmentX(Component.LEFT_ALIGNMENT);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date currentDate = new Date();
        Date dateRetourAuto = new Date(currentDate.getTime() + (15L * 24 * 60 * 60 * 1000));

        txtDateEmprunt.setText(sdf.format(currentDate));
        txtDateRetour.setText(sdf.format(dateRetourAuto));

        txtDateEmprunt.setEnabled(false);
        txtDateRetour.setEnabled(false);

        // Bouton Enregistrer
        RoundedButton btnEnregistrer = new RoundedButton("Enregistrer", 20);
        btnEnregistrer.setFont(new Font("Segeo print", Font.BOLD, 20));
        btnEnregistrer.setMaximumSize(new Dimension(200, 45));
        btnEnregistrer.setBackground(new Color(160, 20, 20));
        btnEnregistrer.setForeground(Color.white);

        btnEnregistrer.addActionListener(e -> {
            try {
                int idUtilisateur = Integer.parseInt(Utilisateur.getText().trim());
                
                // Extraire l'ID du livre depuis le ComboBox
                String selectedItem = (String) comboLivres.getSelectedItem();
                
                if (selectedItem == null || selectedItem.equals("-- Sélectionnez un livre --")) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Veuillez sélectionner un livre",
                            "Erreur",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }
                
                // Extraire l'ID du livre depuis le texte "Titre (ID: 123, Dispo: 5)"
                int idLivre = -1;
                try {
                    String idPart = selectedItem.substring(selectedItem.indexOf("ID: ") + 4);
                    idPart = idPart.substring(0, idPart.indexOf(","));
                    idLivre = Integer.parseInt(idPart.trim());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Erreur lors de l'extraction de l'ID du livre",
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                System.out.println("Tentative d'emprunt - ID utilisateur: " + idUtilisateur + ", ID livre: " + idLivre);

                EmpruntController controller = new EmpruntController();
                
                // Vérifier d'abord la quantité disponible
                int quantiteDispo = controller.getQuantiteDisponible(idLivre);
                System.out.println("Quantité disponible du livre " + idLivre + " : " + quantiteDispo);
                
                if (quantiteDispo <= 0) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Désolé, ce livre n'est plus disponible.",
                            "Livre non disponible",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }

                // Effectuer l'emprunt
                boolean ok = controller.emprunter(idUtilisateur, idLivre);

                if (ok) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Emprunt enregistré avec succès !",
                            "Succès",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    new Gestion_emprunt();
                    dispose();
                } else {
                    // Regardez la console pour voir la vraie raison
                    JOptionPane.showMessageDialog(
                            this,
                            "Impossible d'enregistrer l'emprunt.\n" +
                            "Raisons possibles :\n" +
                            "- L'utilisateur n'existe pas\n" +
                            "- Nombre maximum d'emprunts atteint\n" +
                            "- Le livre n'existe pas\n\n" +
                            "Consultez la console pour plus de détails.",
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Veuillez entrer un ID utilisateur valide",
                        "Erreur de saisie",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // Bouton Annuler
        RoundedButton btnAnnuler = new RoundedButton("Annuler", 20);
        btnAnnuler.setFont(new Font("Segeo print", Font.BOLD, 20));
        btnAnnuler.setMaximumSize(new Dimension(200, 45));
        btnAnnuler.setBackground(Color.white);
        btnAnnuler.setForeground(Color.black);
        btnAnnuler.addActionListener(e -> {
            new Gestion_emprunt();
            dispose();
        });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        btnPanel.setOpaque(false);
        btnPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnPanel.add(btnAnnuler);
        btnPanel.add(Box.createHorizontalStrut(150));
        btnPanel.add(btnEnregistrer);

        container.add(lbUtilisateur);
        container.add(Box.createVerticalStrut(5));
        container.add(Utilisateur);
        container.add(Box.createVerticalStrut(15));

        container.add(lbLivre);
        container.add(Box.createVerticalStrut(5));
        container.add(comboLivres);
        container.add(Box.createVerticalStrut(15));

        container.add(lbEmprunt);
        container.add(Box.createVerticalStrut(5));
        container.add(txtDateEmprunt);
        container.add(Box.createVerticalStrut(15));

        container.add(lbRetour);
        container.add(Box.createVerticalStrut(5));
        container.add(txtDateRetour);
        container.add(Box.createVerticalStrut(15));

        container.add(btnPanel);

        JPanel global = new JPanel();
        global.setLayout(new BoxLayout(global, BoxLayout.Y_AXIS));
        global.setOpaque(false);
        global.add(lbWelcome);
        global.add(Box.createVerticalStrut(50));
        global.add(container);

        panel.add(global);

        setContentPane(panel);
        setTitle("Page Enregistrer un Emprunt");
        setSize(600, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Page_enregistrer_Emprunt();
    }
}