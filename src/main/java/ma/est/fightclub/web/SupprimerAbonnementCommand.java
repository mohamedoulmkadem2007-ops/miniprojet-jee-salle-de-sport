package ma.est.fightclub.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.fightclub.dao.Demarrage;

public class SupprimerAbonnementCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p)throws Exception{if(!"POST".equalsIgnoreCase(r.getMethod())){p.sendError(405);return;}Demarrage.SERVICE_CLUB.supprimerAbonnement(Integer.parseInt(r.getParameter("id")));Flash.ajouter(r,"success","L'abonnement a été supprimé.");p.sendRedirect(r.getContextPath()+"/app/abonnements");}
}
