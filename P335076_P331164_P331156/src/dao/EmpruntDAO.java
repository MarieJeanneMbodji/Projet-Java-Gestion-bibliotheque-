package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.ConnexionDB;
import model.Emprunt;
import utils.bdConnexion;

public class EmpruntDAO {

    private Connection getConnection() throws SQLException {
        return bdConnexion.getConnection();
    }

    public List<Emprunt> getAllEmprunts() {
        List<Emprunt> liste = new ArrayList<>();
        String sql = "SELECT * FROM emprunts";

        try (Connection cnx = getConnection();
             Statement st = cnx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Emprunt e = new Emprunt(
                        rs.getInt("id_emprunt"),
                        rs.getInt("id_utilisateur"),
                        rs.getInt("id_livre"),
                        rs.getDate("date_emprunt"),
                        rs.getDate("date_retour_prevue"),
                        rs.getDate("date_retour_effective"),
                        rs.getFloat("penalite")
                );
                liste.add(e);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return liste;
    }

    public int getQuantiteDisponible(int idLivre) {
        int quantite = 0;
        try (Connection conn = getConnection()) {
            String sql = "SELECT quantite_disponible FROM Livres WHERE id_livre = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, idLivre);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                quantite = rs.getInt("quantite_disponible");
            }
            rs.close();
            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return quantite;
    }

    public int getQuantiteTotale(int idLivre) {
        int quantite = 0;
        try (Connection conn = getConnection()) {
            String sql = "SELECT quantite_totale FROM Livres WHERE id_livre = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, idLivre);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                quantite = rs.getInt("quantite_totale");
            }
            rs.close();
            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return quantite;
    }

    private boolean peutEmprunter(int idUtilisateur) {
        try (Connection conn = getConnection()) {
            String sqlType = "SELECT type_utilisateur FROM Utilisateurs WHERE id_utilisateur = ?";
            PreparedStatement pstType = conn.prepareStatement(sqlType);
            pstType.setInt(1, idUtilisateur);
            ResultSet rsType = pstType.executeQuery();

            if (!rsType.next()) {
                System.out.println("Utilisateur ID " + idUtilisateur + " non trouvé.");
                rsType.close();
                pstType.close();
                return false;
            }

            String type = rsType.getString("type_utilisateur");
            int maxEmprunts = type.equalsIgnoreCase("Etudiant") ? 3 : 5;

            rsType.close();
            pstType.close();

            String sqlCount = "SELECT COUNT(*) AS nb FROM Emprunts WHERE id_utilisateur = ? AND date_retour_effective IS NULL";
            PreparedStatement pstCount = conn.prepareStatement(sqlCount);
            pstCount.setInt(1, idUtilisateur);
            ResultSet rsCount = pstCount.executeQuery();
            
            if (rsCount.next()) {
                int nbEmprunts = rsCount.getInt("nb");
                System.out.println("Type utilisateur: " + type);
                System.out.println("Utilisateur " + idUtilisateur + " a " + nbEmprunts + " emprunts en cours (max: " + maxEmprunts + ")");
                
                rsCount.close();
                pstCount.close();
                return nbEmprunts < maxEmprunts;
            }

            rsCount.close();
            pstCount.close();

        } catch (SQLException e) {
            System.out.println("Erreur SQL dans peutEmprunter: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public boolean emprunterLivre(int idUtilisateur, int idLivre) {
        int dispo = getQuantiteDisponible(idLivre);
        
        if (dispo <= 0) {
            System.out.println("Livre non disponible (quantité = " + dispo + ")");
            return false;
        }

        if (!peutEmprunter(idUtilisateur)) {
            System.out.println("Limite d'emprunts atteinte pour l'utilisateur " + idUtilisateur);
            return false;
        }

        try (Connection conn = getConnection()) {
            java.sql.Date dateEmprunt = new java.sql.Date(System.currentTimeMillis());
            long millis15Jours = 15L * 24 * 60 * 60 * 1000; // 15 jours
            java.sql.Date dateRetourPrevue = new java.sql.Date(System.currentTimeMillis() + millis15Jours);

            String sqlEmprunt = "INSERT INTO Emprunts(id_utilisateur, id_livre, date_emprunt, date_retour_prevue, date_retour_effective, penalite) VALUES(?, ?, ?, ?, NULL, 0)";
            PreparedStatement pst = conn.prepareStatement(sqlEmprunt);
            pst.setInt(1, idUtilisateur);
            pst.setInt(2, idLivre);
            pst.setDate(3, dateEmprunt);
            pst.setDate(4, dateRetourPrevue);
            pst.executeUpdate();
            pst.close();

            String sqlLivre = "UPDATE Livres SET quantite_disponible = ? WHERE id_livre = ?";
            PreparedStatement pstLivre = conn.prepareStatement(sqlLivre);
            pstLivre.setInt(1, dispo - 1);
            pstLivre.setInt(2, idLivre);
            pstLivre.executeUpdate();
            pstLivre.close();

            System.out.println("Emprunt effectué avec succès pour l'utilisateur " + idUtilisateur + " et le livre " + idLivre);
            System.out.println("Nouvelle quantité disponible : " + (dispo - 1));
            return true;
            
        } catch (SQLException e) {
            System.out.println("Erreur SQL dans emprunterLivre: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean enregistrerRetour(int idEmprunt, java.util.Date dateRetourEffective, float penalite) {
        try (Connection con = getConnection()) {
            
            // Récupérer l'id du livre pour incrémenter la quantité disponible
            String sqlGetLivre = "SELECT id_livre FROM emprunts WHERE id_emprunt = ?";
            PreparedStatement psGet = con.prepareStatement(sqlGetLivre);
            psGet.setInt(1, idEmprunt);
            ResultSet rs = psGet.executeQuery();
            
            if (!rs.next()) {
                System.out.println("Emprunt avec ID " + idEmprunt + " n'existe pas.");
                rs.close();
                psGet.close();
                return false;
            }
            
            int idLivre = rs.getInt("id_livre");
            rs.close();
            psGet.close();
            
            // Mettre à jour l'emprunt
            String sql = "UPDATE emprunts SET date_retour_effective = ?, penalite = ? WHERE id_emprunt = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDate(1, new java.sql.Date(dateRetourEffective.getTime()));
            ps.setFloat(2, penalite);
            ps.setInt(3, idEmprunt);

            int rowsAffected = ps.executeUpdate();
            ps.close();
            
            if (rowsAffected > 0) {
                // Incrémenter la quantité disponible du livre
                String sqlUpdate = "UPDATE Livres SET quantite_disponible = quantite_disponible + 1 WHERE id_livre = ?";
                PreparedStatement pstUpdate = con.prepareStatement(sqlUpdate);
                pstUpdate.setInt(1, idLivre);
                pstUpdate.executeUpdate();
                pstUpdate.close();
                
                System.out.println("Retour enregistré avec succès pour l'emprunt " + idEmprunt);
                System.out.println("Quantité du livre " + idLivre + " incrémentée de 1");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Erreur SQL dans enregistrerRetour: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
        return false;
    }

    public int getNombreEmpruntsEnCours() {
        String sql = "SELECT COUNT(*) FROM emprunts WHERE date_retour_effective IS NULL";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

public List<Object[]> getLivresPlusEmpruntes() {

    List<Object[]> resultats = new ArrayList<>();

    String sql = """
        SELECT l.titre, l.auteur, COUNT(e.id_emprunt) AS nb_emprunts
        FROM emprunts e
        JOIN livres l ON e.id_livre = l.id_livre
        GROUP BY l.id_livre, l.titre, l.auteur
        ORDER BY nb_emprunts DESC
    """;

    try (Connection con = ConnexionDB.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            resultats.add(new Object[]{
                    rs.getString("titre"),
                    rs.getString("auteur"),
                    rs.getInt("nb_emprunts")
            });
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return resultats;
}

public List<Object[]> getUtilisateursPlusActifs() {

    List<Object[]> liste = new ArrayList<>();

    String sql = """
        SELECT 
            u.nom,
            u.prenom,
            u.matricule,
            COUNT(e.id_emprunt) AS nb_emprunts
        FROM utilisateurs u
        JOIN emprunts e ON u.id_utilisateur = e.id_utilisateur
        GROUP BY u.id_utilisateur, u.nom, u.prenom, u.matricule
        ORDER BY nb_emprunts DESC
    """;

    try (Connection cnx = ConnexionDB.getConnection();
         PreparedStatement ps = cnx.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            liste.add(new Object[]{
                rs.getString("nom") + " " + rs.getString("prenom"),
                rs.getString("matricule"),
                rs.getInt("nb_emprunts")
            });
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return liste;
}


public List<Object[]> getEmpruntsEnRetard() {

    List<Object[]> liste = new ArrayList<>();

    String sql = """
        SELECT u.nom,
               l.titre,
               e.date_retour_prevue,
               DATEDIFF(CURDATE(), e.date_retour_prevue) AS jours_retard,
               e.penalite
        FROM emprunts e
        JOIN utilisateurs u ON u.id_utilisateur = e.id_utilisateur
        JOIN livres l ON l.id_livre = e.id_livre
        WHERE e.date_retour_effective IS NULL
        AND e.date_retour_prevue < CURDATE()
    """;

    try (Connection cnx = ConnexionDB.getConnection();
         PreparedStatement ps = cnx.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            liste.add(new Object[]{
                    rs.getString("nom"),
                    rs.getString("titre"),
                    rs.getDate("date_retour_prevue"),
                    rs.getInt("jours_retard"),
                    rs.getFloat("penalite")
            });
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return liste;
}


    public int getNombreLivresEnRetard() {
        String sql = """
            SELECT COUNT(*) 
            FROM emprunts 
            WHERE date_retour_effective IS NULL 
            AND date_retour_prevue < CURDATE()
            """;

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}