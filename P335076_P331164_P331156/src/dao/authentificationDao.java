package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.authentification;
import utils.bdConnexion;

public class authentificationDao {

    public boolean inscrire(authentification auth) {
        String sql = """
                    INSERT INTO authentification
                    (nom_prenom, email, matricule, mot_de_passe)
                    VALUES (?, ?, ?, ?)
                """;
        try (Connection conn = bdConnexion.getConnection()) {

            if (conn == null) {
                System.out.println(" Connexion à la base impossible");
                return false;
            }

            PreparedStatement ps = conn.prepareStatement(sql);


            ps.setString(1, auth.getNomPrenom());
            ps.setString(2, auth.getEmail());
            ps.setString(3, auth.getMatricule());
            ps.setString(4, auth.getMotDePasse());

            ps.executeUpdate(); 

            System.out.println("Utilisateur ajouté avec succès");
            return true;

        } catch (SQLException e) {


            if (e.getErrorCode() == 1062) {
                System.out.println("Matricule déjà existant");
            } else {
                System.out.println(" Erreur SQL");
                e.printStackTrace();
            }

            return false;
        }

    }

public boolean seConnecter(String matricule, String password) {

        String sql = """
            SELECT * FROM authentification
            WHERE matricule = ? AND mot_de_passe = ?
        """;

        try (Connection con = bdConnexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, matricule);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next(); 

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
