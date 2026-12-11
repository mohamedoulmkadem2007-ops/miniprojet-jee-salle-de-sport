package ma.est.fightclub.model;

public class Seance {
    private int id;
    private String titre;
    private String coach;
    private String dateHeure;
    private int capacite;
    private int reservations;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getCoach() { return coach; }
    public void setCoach(String coach) { this.coach = coach; }
    public String getDateHeure() { return dateHeure; }
    public void setDateHeure(String dateHeure) { this.dateHeure = dateHeure; }
    public int getCapacite() { return capacite; }
    public void setCapacite(int capacite) { this.capacite = capacite; }
    public int getReservations() { return reservations; }
    public void setReservations(int reservations) { this.reservations = reservations; }
}
