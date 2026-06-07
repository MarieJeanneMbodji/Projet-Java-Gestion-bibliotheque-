package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.ConnexionDB;
import model.Livre;

public class LivreDAO {

    public List<Livre> getAllLivres() {

        List<Livre> liste = new ArrayList<>();

        String sql = "SELECT * FROM livres";

        try (Connection cnx = ConnexionDB.getConnection();
             Statement st = cnx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Livre u = new Livre(
                        rs.getInt("id_livre"),
                        rs.getString("titre"),
                        rs.getString("auteur"),
                        rs.getString("isbn"),
                        rs.getInt("quantite_totale"),
                        rs.getInt("quantite_disponible")
                );
                liste.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    // méthode ajout livre
    public boolean ajouterLivre(Livre u) {

        String sql = "INSERT INTO livres (titre, auteur, isbn, quantite_totale, quantite_disponible) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConnexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getTitre());
            ps.setString(2, u.getAuteur());
            ps.setString(3, u.getIsbn());
            ps.setInt(4, u.getQuaniteTotal());
            ps.setInt(5, u.getQuaniteDispo());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // supprimer livre
    public boolean supprimerLivre(int idLivre) {

        String sql = "DELETE FROM livres WHERE id_livre = ?";

        try (Connection con = ConnexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idLivre);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getNombreLivresDisponibles() {

        String sql = "SELECT SUM(quantite_disponible) FROM livres";

        try (Connection c = ConnexionDB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // pour mettre à jour quantite totale et disponible
    public boolean updateQuantites(int idLivre, int quantiteTotale, int quantiteDisponible) {

        String sql = "UPDATE livres SET quantite_totale = ?, quantite_disponible = ? WHERE id_livre = ?";

        try (Connection con = ConnexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantiteTotale);
            ps.setInt(2, quantiteDisponible);
            ps.setInt(3, idLivre);

            int result = ps.executeUpdate();
            
            if (result > 0) {
                System.out.println("Quantités mises à jour avec succès pour le livre ID: " + idLivre);
            } else {
                System.out.println("Aucune ligne affectée pour le livre ID: " + idLivre);
            }
            
            return result > 0;

        } catch (SQLException e) {
            System.err.println("Erreur SQL lors de la mise à jour des quantités:");
            e.printStackTrace();
            return false;
        }
    }
}