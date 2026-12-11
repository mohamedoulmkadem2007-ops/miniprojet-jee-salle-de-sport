package ma.est.fightclub.model;

public class Reservation {
    private String membre;
    private String seance;
    private String dateHeure;
    private String dateReservation;

    public String getMembre() { return membre; }
    public void setMembre(String membre) { this.membre = membre; }
    public String getSeance() { return seance; }
    public void setSeance(String seance) { this.seance = seance; }
    public String getDateHeure() { return dateHeure; }
    public void setDateHeure(String dateHeure) { this.dateHeure = dateHeure; }
    public String getDateReservation() { return dateReservation; }
    public void setDateReservation(String dateReservation) { this.dateReservation = dateReservation; }
}
