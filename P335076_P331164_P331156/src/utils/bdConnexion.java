package utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class bdConnexion {
    private static final String URL = "jdbc:mysql://localhost:3306/bibliotheque?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        try {
            // Charger le driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Créer la connexion
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception ex) {
            System.out.println("Erreur connexion : " + ex.getMessage());
            ex.printStackTrace(); // Pour voir la trace complète
            return null;
        }
    }
}
