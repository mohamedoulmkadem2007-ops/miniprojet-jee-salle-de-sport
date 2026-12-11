package ma.est.fightclub.dao;

import java.sql.SQLException;
import java.util.List;
import ma.est.fightclub.model.Abonnement;

public interface AbonnementRepository {
    List<Abonnement> lister() throws SQLException;
    Abonnement chercher(int id) throws SQLException;
    void enregistrer(Abonnement abonnement) throws SQLException;
    void supprimer(int id) throws SQLException;
}
