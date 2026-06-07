package model;

public class Utilisateur {

    private int id;
    private String nom;
    private String prenom;
    private String matricule;
    private String type;

    public Utilisateur() {}

    public Utilisateur(int id, String nom, String prenom, String matricule, String type) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.matricule = matricule;
        this.type = type;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getMatricule() { return matricule; }
    public String getType() { return type; }
}
