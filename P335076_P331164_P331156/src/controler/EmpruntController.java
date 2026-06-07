package controler;

import dao.EmpruntDAO;

public class EmpruntController {

    private EmpruntDAO empruntDao;

    public EmpruntController() {
        empruntDao = new EmpruntDAO();
    }

    public boolean emprunter(int idUtilisateur, int idLivre) {
        return empruntDao.emprunterLivre(idUtilisateur, idLivre);
    }

    public int getQuantiteDisponible(int idLivre) {
        return empruntDao.getQuantiteDisponible(idLivre);
    }

    public int getQuantiteTotale(int idLivre) {
        return empruntDao.getQuantiteTotale(idLivre);
    }

    public EmpruntDAO getDao() {
        return empruntDao;
    }

    public int getNombreEmpruntsEnCours() {
        return empruntDao.getNombreEmpruntsEnCours();
    }

    public int getNombreLivresEnRetard() {
        return empruntDao.getNombreLivresEnRetard();
    }
}