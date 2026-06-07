package controler;

import dao.UtilisateurDAO;
import java.util.List;
import javax.swing.JOptionPane;
import model.Utilisateur;

public class UtilisateurController {

    private UtilisateurDAO dao;

    public UtilisateurController() {
        dao = new UtilisateurDAO();
    }

    public List<Utilisateur> getAllUtilisateurs() {
        return dao.getAllUtilisateurs();
    }

    public boolean ajouterUtilisateur(Utilisateur u) {
        if (u.getNom() == null || u.getNom().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le nom est obligatoire");
            return false;
        }
        if (u.getPrenom() == null || u.getPrenom().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le prénom est obligatoire");
            return false;
        }
        if (u.getMatricule() == null || u.getMatricule().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le matricule est obligatoire");
            return false;
        }
        
        return dao.ajouterUtilisateur(u);
    }

    public boolean supprimerUtilisateur(int idUtilisateur) {
        return dao.supprimerUtilisateur(idUtilisateur);
    }

    public boolean modifierUtilisateur(Utilisateur u) {
        if (u.getNom() == null || u.getNom().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le nom est obligatoire");
            return false;
        }
        if (u.getPrenom() == null || u.getPrenom().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le prénom est obligatoire");
            return false;
        }
        if (u.getMatricule() == null || u.getMatricule().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le matricule est obligatoire");
            return false;
        }
        
        return dao.modifierUtilisateur(u);
    }

    public int getNombreUtilisateurs() {
        return dao.getNombreUtilisateurs();
    }
}
