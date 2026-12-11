package ma.est.fightclub.service;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import ma.est.fightclub.dao.AbonnementRepository;
import ma.est.fightclub.dao.MembreRepository;
import ma.est.fightclub.dao.ReservationRepository;
import ma.est.fightclub.dao.SeanceRepository;
import ma.est.fightclub.dao.StatistiquesRepository;
import ma.est.fightclub.model.Abonnement;
import ma.est.fightclub.model.Membre;
import ma.est.fightclub.model.Reservation;
import ma.est.fightclub.model.Seance;

public class ClubService {
    private final MembreRepository membres;
    private final AbonnementRepository abonnements;
    private final SeanceRepository seances;
    private final ReservationRepository reservations;
    private final StatistiquesRepository statistiques;
    public ClubService(MembreRepository membres,AbonnementRepository abonnements,SeanceRepository seances,ReservationRepository reservations,StatistiquesRepository statistiques){this.membres=membres;this.abonnements=abonnements;this.seances=seances;this.reservations=reservations;this.statistiques=statistiques;}
    public List<Membre> membres(String recherche,String statut)throws SQLException{return membres.lister(recherche,statut);}
    public List<Abonnement> abonnements()throws SQLException{return abonnements.lister();}
    public Abonnement abonnement(int id)throws SQLException{return abonnements.chercher(id);}
    public List<Seance> seances()throws SQLException{return seances.lister();}
    public Seance seance(int id)throws SQLException{return seances.chercher(id);}
    public List<Reservation> reservations()throws SQLException{return reservations.lister();}
    public Map<String,Integer> statistiques()throws SQLException{return statistiques.compter();}
    public void supprimerAbonnement(int id)throws SQLException{abonnements.supprimer(id);}
    public void supprimerSeance(int id)throws SQLException{seances.supprimer(id);}

    public void enregistrerAbonnement(Abonnement a)throws SQLException{
        if(a.getMembreId()<1||a.getType()==null||a.getType().isBlank()||a.getType().trim().length()>60)throw new IllegalArgumentException("Vérifiez l'adhérent et le nom de l'abonnement (60 caractères maximum).");
        LocalDate debut=LocalDate.parse(a.getDateDebut()),fin=LocalDate.parse(a.getDateFin());
        if(fin.isBefore(debut)||a.getPrix()<0)throw new IllegalArgumentException("La date de fin doit suivre la date de début et le prix doit être positif.");
        abonnements.enregistrer(a);
    }

    public void enregistrerSeance(Seance s)throws SQLException{
        if(s.getTitre()==null||s.getTitre().isBlank()||s.getCoach()==null||s.getCoach().isBlank()||s.getCapacite()<1)throw new IllegalArgumentException("Remplissez les informations de la séance et indiquez une capacité positive.");
        if(LocalDate.parse(s.getDateHeure().substring(0,10)).isBefore(LocalDate.now()))throw new IllegalArgumentException("La date de la séance doit être future.");
        seances.enregistrer(s);
    }
}
