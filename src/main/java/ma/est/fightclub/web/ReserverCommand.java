package ma.est.fightclub.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.fightclub.dao.Demarrage;

public class ReserverCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p)throws Exception{
        if(!"POST".equalsIgnoreCase(r.getMethod())){p.sendError(405);return;}
        Demarrage.SERVICE_RESERVATIONS.reserver(Integer.parseInt(r.getParameter("membreId")),Integer.parseInt(r.getParameter("seanceId")));
        Flash.ajouter(r,"success","La réservation a été confirmée.");p.sendRedirect(r.getContextPath()+"/app/reservations");
    }
}
