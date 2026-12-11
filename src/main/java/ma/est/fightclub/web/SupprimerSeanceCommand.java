package ma.est.fightclub.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.fightclub.dao.Demarrage;

public class SupprimerSeanceCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p)throws Exception{if(!"POST".equalsIgnoreCase(r.getMethod())){p.sendError(405);return;}Demarrage.SERVICE_CLUB.supprimerSeance(Integer.parseInt(r.getParameter("id")));Flash.ajouter(r,"success","La séance a été supprimée.");p.sendRedirect(r.getContextPath()+"/app/seances");}
}
