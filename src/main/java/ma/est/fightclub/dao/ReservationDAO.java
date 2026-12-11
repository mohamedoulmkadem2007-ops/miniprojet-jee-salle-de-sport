package ma.est.fightclub.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ma.est.fightclub.model.Reservation;

public class ReservationDAO implements ReservationRepository {
    public List<Reservation> lister() throws SQLException {
        List<Reservation> resultat=new ArrayList<>();
        String sql="SELECT CONCAT(m.prenom,' ',m.nom) membre,s.titre seance,s.date_heure,r.date_reservation FROM reservation r JOIN membre m ON m.id=r.membre_id JOIN seance s ON s.id=r.seance_id ORDER BY s.date_heure";
        try(Connection c=ConnexionDB.obtenirConnexion();PreparedStatement p=c.prepareStatement(sql);ResultSet r=p.executeQuery()){
            while(r.next()){Reservation x=new Reservation();x.setMembre(r.getString("membre"));x.setSeance(r.getString("seance"));x.setDateHeure(r.getString("date_heure"));x.setDateReservation(r.getString("date_reservation"));resultat.add(x);}
        }
        return resultat;
    }

    public void reserver(int membreId,int seanceId)throws SQLException{
        try(Connection c=ConnexionDB.obtenirConnexion()){
            c.setAutoCommit(false);
            try{
                try(PreparedStatement p=c.prepareStatement("SELECT id FROM abonnement WHERE membre_id=? AND date_fin>=CURRENT_DATE ORDER BY date_fin DESC LIMIT 1 FOR UPDATE")){
                    p.setInt(1,membreId);try(ResultSet r=p.executeQuery()){if(!r.next())throw new IllegalArgumentException("Réservation refusée : l'adhérent n'a pas d'abonnement actif.");}
                }
                int capacite;
                try(PreparedStatement p=c.prepareStatement("SELECT capacite FROM seance WHERE id=? AND date_heure>NOW() FOR UPDATE")){
                    p.setInt(1,seanceId);try(ResultSet r=p.executeQuery()){if(!r.next())throw new IllegalArgumentException("Cette séance n'est pas disponible.");capacite=r.getInt(1);}
                }
                try(PreparedStatement p=c.prepareStatement("SELECT COUNT(*) FROM reservation WHERE seance_id=?")){
                    p.setInt(1,seanceId);try(ResultSet r=p.executeQuery()){r.next();if(r.getInt(1)>=capacite)throw new IllegalArgumentException("Cette séance est complète.");}
                }
                try(PreparedStatement p=c.prepareStatement("INSERT INTO reservation(membre_id,seance_id) VALUES(?,?)")){p.setInt(1,membreId);p.setInt(2,seanceId);p.executeUpdate();}
                c.commit();
            }catch(Exception e){c.rollback();if(e instanceof SQLException s)throw s;if(e instanceof IllegalArgumentException a)throw a;throw new SQLException(e);}
            finally{c.setAutoCommit(true);}
        }
    }
}
