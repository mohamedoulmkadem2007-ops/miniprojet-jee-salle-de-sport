package ma.est.fightclub.dao;

import java.sql.SQLException;
import java.util.List;
import ma.est.fightclub.model.Seance;

public interface SeanceRepository {
    List<Seance> lister() throws SQLException;
    Seance chercher(int id) throws SQLException;
    void enregistrer(Seance seance) throws SQLException;
    void supprimer(int id) throws SQLException;
}
