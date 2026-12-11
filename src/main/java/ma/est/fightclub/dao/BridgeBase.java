package ma.est.fightclub.dao;

import java.sql.Connection;
import java.sql.SQLException;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public interface BridgeBase {
    Connection ouvrir() throws SQLException;

    static BridgeBase mysql() {
        return () -> {
            try {
                return ((DataSource) new InitialContext().lookup("java:comp/env/jdbc/FightClub")).getConnection();
            } catch (NamingException e) {
                throw new SQLException("La source de données jdbc/FightClub n'est pas configurée.", e);
            }
        };
    }
}
