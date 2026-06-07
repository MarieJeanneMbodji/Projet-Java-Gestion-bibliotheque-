package model;

public class Livre {

    private int id;
    private String titre;
    private String auteur;
    private String isbn;
    private int quantite_total;
    private int quantite_disponible;

    public Livre(int id, String titre, String auteur, String isbn, int quantite_total, int quantite_disponible) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
        this.quantite_total = quantite_total;
        this.quantite_disponible = quantite_disponible;

    }

    public int getId() { return id; }
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public String getIsbn() { return isbn; }
    public int getQuaniteTotal() { return quantite_total;}
    public int getQuaniteDispo() { return quantite_disponible; }
     
}
