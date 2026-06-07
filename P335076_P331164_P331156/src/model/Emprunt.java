package model;

import java.util.Date;

public class Emprunt {

    private int id_emprunt;
    private int id_utilisateur;
    private int id_livre;
    private Date date_emprunt;
    private Date date_retour_prevue;
    private Date date_retour_effective;
    private float  penalite;


    public Emprunt(int id_emprunt,int id_utilisateur,int id_livre, Date date_emprunt, Date date_retour_prevue,Date date_retour_effective,float  penalite) {
        this.id_emprunt = id_emprunt;
        this.id_utilisateur = id_utilisateur;
        this.id_livre = id_livre;
        this.date_emprunt = date_emprunt;
        this.date_retour_prevue = date_retour_prevue;
        this.date_retour_effective = date_retour_effective;
        this.penalite = penalite;

    }

    public int getIdEmprunt() { return id_emprunt; }
    public int getIdUtilisateur() { return id_utilisateur; }
    public int getIdLivre() { return id_livre; }
    public Date getDateEmprunt() { return date_emprunt; }
    public Date getDateRetourPrevue() { return date_retour_prevue; }
    public Date getDateRetourEffective() { return date_retour_effective; }
    public float getPenalite() { return penalite; }
    public void setDateRetourEffective(Date dateRetourEffective) {
        this.date_retour_effective = dateRetourEffective;
    }

    public void setPenalite(float penalite) {
        this.penalite = penalite;
    }

}
