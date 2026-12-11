package ma.est.fightclub.dao;

import java.sql.SQLException;
import ma.est.fightclub.model.Utilisateur;

public interface UtilisateurRepository {
    Utilisateur parNom(String nom) throws SQLException;
    void inscrire(String nom, String empreinte) throws SQLException;
}
