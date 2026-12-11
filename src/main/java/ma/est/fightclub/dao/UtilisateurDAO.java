package ma.est.fightclub.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import ma.est.fightclub.model.Utilisateur;

public class UtilisateurDAO implements UtilisateurRepository {
    public Utilisateur parNom(String nom) throws SQLException {
        String sql = "SELECT id, nom_utilisateur, mot_de_passe, role FROM utilisateur WHERE nom_utilisateur = ?";
        try (Connection c = ConnexionDB.obtenirConnexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nom);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                Utilisateur u = new Utilisateur();
                u.setId(rs.getInt("id")); u.setNomUtilisateur(rs.getString("nom_utilisateur"));
                u.setMotDePasse(rs.getString("mot_de_passe")); u.setRole(rs.getString("role")); return u;
            }
        }
    }
    public void inscrire(String nom, String empreinte) throws SQLException {
        try (Connection c = ConnexionDB.obtenirConnexion();
             PreparedStatement ps = c.prepareStatement("INSERT INTO utilisateur(nom_utilisateur,mot_de_passe) VALUES(?,?)")) {
            ps.setString(1, nom); ps.setString(2, empreinte); ps.executeUpdate();
        }
    }
}
