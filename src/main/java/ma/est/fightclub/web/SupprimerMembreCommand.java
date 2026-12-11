package ma.est.fightclub.web;
import jakarta.servlet.http.*;
import ma.est.fightclub.dao.Demarrage;
public class SupprimerMembreCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p) throws Exception {
        if(!"POST".equalsIgnoreCase(r.getMethod())){p.sendError(405);return;}
        Demarrage.SERVICE_MEMBRES.supprimer(Integer.parseInt(r.getParameter("id")));
        Flash.ajouter(r,"success","Le membre a été supprimé."); p.sendRedirect(r.getContextPath()+"/app/membres");
    }
}
