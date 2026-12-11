package ma.est.fightclub.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.fightclub.dao.Demarrage;

public class ReservationsCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p)throws Exception{
        Flash.afficher(r);
        r.setAttribute("membres",Demarrage.SERVICE_MEMBRES.lister(""));r.setAttribute("seances",Demarrage.SERVICE_CLUB.seances());r.setAttribute("reservations",Demarrage.SERVICE_CLUB.reservations());
        r.getRequestDispatcher("/WEB-INF/vues/reservations.jsp").forward(r,p);
    }
}
