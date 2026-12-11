package ma.est.fightclub.dao;

import java.sql.Connection;
import java.sql.SQLException;

public final class ConnexionDB {
    private ConnexionDB() { }
    public static Connection obtenirConnexion() throws SQLException {
        return Demarrage.BASE.ouvrir();
    }
}
