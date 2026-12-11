package ma.est.fightclub.dao;

import java.sql.SQLException;
import java.util.Map;

public interface StatistiquesRepository {
    Map<String,Integer> compter() throws SQLException;
}
