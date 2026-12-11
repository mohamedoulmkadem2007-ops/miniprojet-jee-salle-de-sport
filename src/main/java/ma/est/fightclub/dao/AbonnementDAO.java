package ma.est.fightclub.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ma.est.fightclub.model.Abonnement;

public class AbonnementDAO implements AbonnementRepository {
    public List<Abonnement> lister() throws SQLException {
        List<Abonnement> resultat = new ArrayList<>();
        String sql = "SELECT a.*, CONCAT(m.prenom,' ',m.nom) AS nom_membre FROM abonnement a JOIN membre m ON m.id=a.membre_id ORDER BY a.date_fin DESC";
        try (Connection c=ConnexionDB.obtenirConnexion(); PreparedStatement p=c.prepareStatement(sql); ResultSet r=p.executeQuery()) {
            while (r.next()) resultat.add(lire(r));
        }
        return resultat;
    }

    public Abonnement chercher(int id) throws SQLException {
        try (Connection c=ConnexionDB.obtenirConnexion(); PreparedStatement p=c.prepareStatement("SELECT a.*, CONCAT(m.prenom,' ',m.nom) AS nom_membre FROM abonnement a JOIN membre m ON m.id=a.membre_id WHERE a.id=?")) {
            p.setInt(1,id);
            try (ResultSet r=p.executeQuery()) { return r.next()?lire(r):null; }
        }
    }

    public void enregistrer(Abonnement a) throws SQLException {
        String sql=a.getId()==0?"INSERT INTO abonnement(membre_id,type,date_debut,date_fin,prix) VALUES(?,?,?,?,?)":"UPDATE abonnement SET membre_id=?,type=?,date_debut=?,date_fin=?,prix=? WHERE id=?";
        try (Connection c=ConnexionDB.obtenirConnexion(); PreparedStatement p=c.prepareStatement(sql)) {
            p.setInt(1,a.getMembreId()); p.setString(2,a.getType()); p.setString(3,a.getDateDebut()); p.setString(4,a.getDateFin()); p.setDouble(5,a.getPrix());
            if(a.getId()!=0)p.setInt(6,a.getId()); p.executeUpdate();
        }
    }

    public void supprimer(int id) throws SQLException {
        try(Connection c=ConnexionDB.obtenirConnexion();PreparedStatement p=c.prepareStatement("DELETE FROM abonnement WHERE id=?")){p.setInt(1,id);p.executeUpdate();}
    }

    private Abonnement lire(ResultSet r) throws SQLException {
        Abonnement a=new Abonnement(); a.setId(r.getInt("id")); a.setMembreId(r.getInt("membre_id")); a.setNomMembre(r.getString("nom_membre"));
        a.setType(r.getString("type")); a.setDateDebut(r.getString("date_debut")); a.setDateFin(r.getString("date_fin")); a.setPrix(r.getDouble("prix")); return a;
    }
}
