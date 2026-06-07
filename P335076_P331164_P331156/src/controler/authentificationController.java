package controler;

import dao.authentificationDao;
import model.authentification;

public class authentificationController {

    private authentificationDao dao;

    public authentificationController() {
        dao = new authentificationDao();
    }

    public boolean inscrire(String nom,
            String email,
            String matricule,
            String password) {

        if (nom.isEmpty() || email.isEmpty()
                || matricule.isEmpty() || password.isEmpty()) {
            return false;
        }

        authentification auth = new authentification(
                nom, email, matricule, password);
        return dao.inscrire(auth);
    }

    public boolean connecter(String matricule, String password) {

        if (matricule.isEmpty() || password.isEmpty()) {
            return false;
        }

        return dao.seConnecter(matricule, password);
    }
}
