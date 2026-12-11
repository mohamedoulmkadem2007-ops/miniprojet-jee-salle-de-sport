package ma.est.fightclub.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

public class StatistiquesDAO implements StatistiquesRepository {
    public Map<String,Integer> compter() throws SQLException {
        Map<String,Integer> valeurs=new LinkedHashMap<>();
        try(Connection c=ConnexionDB.obtenirConnexion()){
            valeurs.put("membres",compter(c,"SELECT COUNT(*) FROM membre"));
            valeurs.put("abonnements",compter(c,"SELECT COUNT(*) FROM abonnement WHERE date_fin>=CURRENT_DATE"));
            valeurs.put("seances",compter(c,"SELECT COUNT(*) FROM seance WHERE date_heure>NOW()"));
            valeurs.put("reservations",compter(c,"SELECT COUNT(*) FROM reservation"));
        }
        return valeurs;
    }
    private int compter(Connection c,String sql)throws SQLException{try(PreparedStatement p=c.prepareStatement(sql);ResultSet r=p.executeQuery()){r.next();return r.getInt(1);}}
}
