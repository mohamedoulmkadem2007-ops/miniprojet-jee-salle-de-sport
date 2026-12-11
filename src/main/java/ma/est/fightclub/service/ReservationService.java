package ma.est.fightclub.service;

import java.sql.SQLException;
import ma.est.fightclub.dao.ReservationRepository;

public class ReservationService {
    private final ReservationRepository reservations;
    public ReservationService(ReservationRepository reservations){this.reservations=reservations;}
    public void reserver(int membreId,int seanceId)throws SQLException{
        if(membreId<1||seanceId<1)throw new IllegalArgumentException("Choisissez un adhérent et une séance.");
        reservations.reserver(membreId,seanceId);
    }
}
