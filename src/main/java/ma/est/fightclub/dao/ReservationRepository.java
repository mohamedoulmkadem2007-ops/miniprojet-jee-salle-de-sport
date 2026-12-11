package ma.est.fightclub.dao;

import java.sql.SQLException;
import java.util.List;
import ma.est.fightclub.model.Reservation;

public interface ReservationRepository {
    List<Reservation> lister() throws SQLException;
    void reserver(int membreId, int seanceId) throws SQLException;
}
