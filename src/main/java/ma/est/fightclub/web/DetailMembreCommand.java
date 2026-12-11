package ma.est.fightclub.web;
import jakarta.servlet.http.*;
import ma.est.fightclub.dao.Demarrage;
public class DetailMembreCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p) throws Exception {
        var m=Demarrage.SERVICE_MEMBRES.chercher(Integer.parseInt(r.getParameter("id")));
        if(m==null){p.sendError(404);return;} r.setAttribute("membre",m); r.getRequestDispatcher("/WEB-INF/vues/detail.jsp").forward(r,p);
    }
}
