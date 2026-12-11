package ma.est.fightclub.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ma.est.fightclub.model.Membre;

public class MembreDAO implements MembreRepository {

    public List<Membre> lister() throws SQLException { return lister("", ""); }

    @Override public List<Membre> lister(String recherche, String statut) throws SQLException {
        List<Membre> membres = new ArrayList<>();
        String sql = "SELECT m.*, COALESCE((SELECT a.type FROM abonnement a WHERE a.membre_id=m.id ORDER BY a.date_fin DESC LIMIT 1),'Aucun') AS abonnement FROM membre m WHERE (m.nom LIKE ? OR m.prenom LIKE ? OR m.email LIKE ? OR m.telephone LIKE ?) AND (?='' OR (?='actif' AND EXISTS (SELECT 1 FROM abonnement a WHERE a.membre_id=m.id AND a.date_fin>=CURRENT_DATE)) OR (?='expire' AND NOT EXISTS (SELECT 1 FROM abonnement a WHERE a.membre_id=m.id AND a.date_fin>=CURRENT_DATE))) ORDER BY m.id DESC";
        try (Connection c = ConnexionDB.obtenirConnexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            String terme = "%" + (recherche == null ? "" : recherche.trim()) + "%";
            for (int i = 1; i <= 4; i++) ps.setString(i, terme);
            String filtre = statut == null ? "" : statut;
            ps.setString(5, filtre); ps.setString(6, filtre); ps.setString(7, filtre);
            try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) membres.add(lireMembre(rs));
            }
        }
        return membres;
    }

    public Membre chercher(int id) throws SQLException {
        String sql = "SELECT m.*, COALESCE((SELECT a.type FROM abonnement a WHERE a.membre_id=m.id ORDER BY a.date_fin DESC LIMIT 1),'Aucun') AS abonnement FROM membre m WHERE m.id = ?";
        try (Connection c = ConnexionDB.obtenirConnexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return lireMembre(rs);
            }
        }
        return null;
    }

    private Membre lireMembre(ResultSet rs) throws SQLException {
        Membre m = new Membre();
        m.setId(rs.getInt("id"));
        m.setNom(rs.getString("nom"));
        m.setPrenom(rs.getString("prenom"));
        m.setTelephone(rs.getString("telephone"));
        m.setEmail(rs.getString("email"));
        m.setAbonnement(rs.getString("abonnement"));
        m.setPhoto(rs.getString("photo"));
        m.setDateInscription(rs.getString("date_inscription"));
        m.setActif(rs.getBoolean("actif"));
        return m;
    }

    public void enregistrer(Membre m) throws SQLException {
        if (m.getId() == 0) {
            String sql = "INSERT INTO membre (nom, prenom, telephone, email, photo, date_inscription, actif) VALUES (?, ?, ?, ?, ?, CURRENT_DATE, 1)";
            try (Connection c = ConnexionDB.obtenirConnexion();
                 PreparedStatement ps = c.prepareStatement(sql)) {
                remplir(ps, m);
                ps.executeUpdate();
            }
        } else {
            String sql = "UPDATE membre SET nom=?, prenom=?, telephone=?, email=?, photo=? WHERE id=?";
            try (Connection c = ConnexionDB.obtenirConnexion();
                 PreparedStatement ps = c.prepareStatement(sql)) {
                remplir(ps, m);
                ps.setInt(6, m.getId());
                ps.executeUpdate();
            }
        }
    }

    private void remplir(PreparedStatement ps, Membre m) throws SQLException {
        ps.setString(1, m.getNom());
        ps.setString(2, m.getPrenom());
        ps.setString(3, m.getTelephone());
        ps.setString(4, m.getEmail());
        ps.setString(5, m.getPhoto());
    }

    public void supprimer(int id) throws SQLException {
        try (Connection c = ConnexionDB.obtenirConnexion();
             PreparedStatement ps = c.prepareStatement("DELETE FROM membre WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
