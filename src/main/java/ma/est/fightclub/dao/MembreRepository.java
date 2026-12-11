package ma.est.fightclub.dao;

import java.sql.SQLException;
import java.util.List;
import ma.est.fightclub.model.Membre;

public interface MembreRepository {
    List<Membre> lister(String recherche, String statut) throws SQLException;
    Membre chercher(int id) throws SQLException;
    void enregistrer(Membre membre) throws SQLException;
    void supprimer(int id) throws SQLException;
}
