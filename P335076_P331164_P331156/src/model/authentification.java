package model;

public class authentification {

    private String nomPrenom;
    private String email;
    private String matricule;
    private String motDePasse;

    public authentification(String nomPrenom, String email,
                            String matricule, String motDePasse) {
        this.nomPrenom = nomPrenom;
        this.email = email;
        this.matricule = matricule;
        this.motDePasse = motDePasse;
    }

    public String getNomPrenom() { return nomPrenom; }
    public String getEmail() { return email; }
    public String getMatricule() { return matricule; }
    public String getMotDePasse() { return motDePasse; }
}
