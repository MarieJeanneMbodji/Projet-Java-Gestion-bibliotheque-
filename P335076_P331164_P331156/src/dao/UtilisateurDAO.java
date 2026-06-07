package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.ConnexionDB;
import model.Utilisateur;

public class UtilisateurDAO {

    // récupérer tous les utilisateurs
    public List<Utilisateur> getAllUtilisateurs() {

        List<Utilisateur> liste = new ArrayList<>();
        String sql = "SELECT * FROM utilisateurs";

        try (Connection cnx = ConnexionDB.getConnection();
             Statement st = cnx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Utilisateur u = new Utilisateur(
                        rs.getInt("id_utilisateur"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("matricule"),
                        rs.getString("type_utilisateur")
                );
                liste.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    public boolean ajouterUtilisateur(Utilisateur u) {

        String sql = "INSERT INTO utilisateurs (nom, prenom, matricule, type_utilisateur) VALUES (?, ?, ?, ?)";

        try (Connection con = ConnexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNom());
            ps.setString(2, u.getPrenom());
            ps.setString(3, u.getMatricule());
            ps.setString(4, u.getType());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean supprimerUtilisateur(int idUtilisateur) {

        String sql = "DELETE FROM utilisateurs WHERE id_utilisateur = ?";

        try (Connection con = ConnexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUtilisateur);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean modifierUtilisateur(Utilisateur u) {

        String sql = "UPDATE utilisateurs SET nom=?, prenom=?, matricule=?, type_utilisateur=? WHERE id_utilisateur=?";

        try (Connection con = ConnexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNom());
            ps.setString(2, u.getPrenom());
            ps.setString(3, u.getMatricule());
            ps.setString(4, u.getType());
            ps.setInt(5, u.getId());

            int result = ps.executeUpdate();
            
            // Log pour déboguer
            if (result > 0) {
                System.out.println("Utilisateur modifié avec succès - ID: " + u.getId());
            } else {
                System.out.println("Aucune ligne affectée pour l'utilisateur ID: " + u.getId());
            }
            
            return result > 0;

        } catch (SQLException e) {
            System.err.println("Erreur SQL lors de la modification de l'utilisateur:");
            e.printStackTrace();
            return false;
        }
    }

    public int getNombreUtilisateurs() {

        String sql = "SELECT COUNT(*) FROM utilisateurs";

        try (Connection c = ConnexionDB.getConnection(); // Utiliser ConnexionDB au lieu de bdConnexion
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}