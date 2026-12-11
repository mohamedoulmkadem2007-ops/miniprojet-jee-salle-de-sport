package ma.est.fightclub.dao;

import ma.est.fightclub.service.AuthentificationService;
import ma.est.fightclub.service.ClubService;
import ma.est.fightclub.service.MembreService;
import ma.est.fightclub.service.ReservationService;

public final class Demarrage {
    public static final BridgeBase BASE = BridgeBase.mysql();
    public static final MembreRepository MEMBRES = new MembreDAO();
    public static final UtilisateurRepository UTILISATEURS = new UtilisateurDAO();
    public static final AbonnementRepository ABONNEMENTS = new AbonnementDAO();
    public static final SeanceRepository SEANCES = new SeanceDAO();
    public static final ReservationRepository RESERVATIONS = new ReservationDAO();
    public static final StatistiquesRepository STATISTIQUES = new StatistiquesDAO();
    public static final AuthentificationService AUTHENTIFICATION = new AuthentificationService(UTILISATEURS);
    public static final MembreService SERVICE_MEMBRES = new MembreService(MEMBRES);
    public static final ClubService SERVICE_CLUB = new ClubService(MEMBRES, ABONNEMENTS, SEANCES, RESERVATIONS, STATISTIQUES);
    public static final ReservationService SERVICE_RESERVATIONS = new ReservationService(RESERVATIONS);
    private Demarrage() { }
}
