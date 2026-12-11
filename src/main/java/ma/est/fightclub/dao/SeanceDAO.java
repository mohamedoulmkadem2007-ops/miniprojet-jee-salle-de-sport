package ma.est.fightclub.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ma.est.fightclub.model.Seance;

public class SeanceDAO implements SeanceRepository {
    public List<Seance> lister() throws SQLException {
        List<Seance> resultat=new ArrayList<>();
        String sql="SELECT s.*, (SELECT COUNT(*) FROM reservation r WHERE r.seance_id=s.id) AS reservations FROM seance s WHERE s.date_heure>NOW() ORDER BY s.date_heure";
        try(Connection c=ConnexionDB.obtenirConnexion();PreparedStatement p=c.prepareStatement(sql);ResultSet r=p.executeQuery()){while(r.next())resultat.add(lire(r));}
        return resultat;
    }

    public Seance chercher(int id) throws SQLException {
        try(Connection c=ConnexionDB.obtenirConnexion();PreparedStatement p=c.prepareStatement("SELECT s.*, (SELECT COUNT(*) FROM reservation r WHERE r.seance_id=s.id) AS reservations FROM seance s WHERE s.id=?")){
            p.setInt(1,id);try(ResultSet r=p.executeQuery()){if(!r.next())return null;Seance s=lire(r);s.setDateHeure(s.getDateHeure().replace(' ','T'));return s;}
        }
    }

    public void enregistrer(Seance s) throws SQLException {
        String sql=s.getId()==0?"INSERT INTO seance(titre,coach,date_heure,capacite) VALUES(?,?,?,?)":"UPDATE seance SET titre=?,coach=?,date_heure=?,capacite=? WHERE id=?";
        try(Connection c=ConnexionDB.obtenirConnexion();PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,s.getTitre());p.setString(2,s.getCoach());p.setString(3,s.getDateHeure().replace('T',' '));p.setInt(4,s.getCapacite());if(s.getId()!=0)p.setInt(5,s.getId());p.executeUpdate();
        }
    }

    public void supprimer(int id) throws SQLException {try(Connection c=ConnexionDB.obtenirConnexion();PreparedStatement p=c.prepareStatement("DELETE FROM seance WHERE id=?")){p.setInt(1,id);p.executeUpdate();}}

    private Seance lire(ResultSet r)throws SQLException{Seance s=new Seance();s.setId(r.getInt("id"));s.setTitre(r.getString("titre"));s.setCoach(r.getString("coach"));s.setDateHeure(r.getString("date_heure"));s.setCapacite(r.getInt("capacite"));s.setReservations(r.getInt("reservations"));return s;}
}
