package controler;

import dao.LivreDAO;
import javax.swing.JOptionPane;

public class LivreController {

    private LivreDAO dao;

    public LivreController() {
        dao = new LivreDAO();
    }

    public int getNombreLivresDisponibles() {
        return dao.getNombreLivresDisponibles();
    }


    public boolean supprimerLivre(int idLivre) {
        return dao.supprimerLivre(idLivre);
    }

public boolean mettreAJourQuantites(
        int idLivre,
        int quantiteTotale,
        int quantiteDisponible) {

    if (quantiteTotale < 0 || quantiteDisponible < 0) {
        JOptionPane.showMessageDialog(null, "Quantité invalide");
        return false;
    }

    if (quantiteDisponible > quantiteTotale) {
        JOptionPane.showMessageDialog(
                null,
                "La quantité disponible ne peut pas dépasser la quantité totale"
        );
        return false;
    }

    return dao.updateQuantites(idLivre, quantiteTotale, quantiteDisponible);
}


}
