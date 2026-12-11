package ma.est.fightclub.service;

import java.sql.SQLException;
import java.util.List;
import ma.est.fightclub.dao.MembreRepository;
import ma.est.fightclub.model.Membre;

public class MembreService {
    private final MembreRepository dao;
    public MembreService(MembreRepository dao) { this.dao = dao; }
    public List<Membre> lister(String recherche) throws SQLException { return dao.lister(recherche, ""); }
    public List<Membre> lister(String recherche, String statut) throws SQLException { return dao.lister(recherche, statut); }
    public Membre chercher(int id) throws SQLException { return dao.chercher(id); }
    public void enregistrer(Membre membre) throws SQLException {
        if(membre.getNom()==null||membre.getNom().isBlank()||membre.getNom().length()>60||membre.getPrenom()==null||membre.getPrenom().isBlank()||membre.getPrenom().length()>60)throw new IllegalArgumentException("Le nom et le prénom sont obligatoires (60 caractères maximum).");
        if(membre.getTelephone()==null||!membre.getTelephone().matches("[0-9+() .-]{6,20}"))throw new IllegalArgumentException("Le numéro de téléphone n'est pas valide.");
        if(membre.getEmail()==null||!membre.getEmail().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")||membre.getEmail().length()>120)throw new IllegalArgumentException("L'adresse e-mail n'est pas valide.");
        dao.enregistrer(membre);
    }
    public void supprimer(int id) throws SQLException { dao.supprimer(id); }
    public List<Membre> pourCsv() throws SQLException { return dao.lister("", ""); }
}
