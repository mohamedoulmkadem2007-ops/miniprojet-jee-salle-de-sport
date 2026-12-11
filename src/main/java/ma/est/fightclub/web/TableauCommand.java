package ma.est.fightclub.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.fightclub.dao.Demarrage;

public class TableauCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p)throws Exception{
        Flash.afficher(r);
        r.setAttribute("stats",Demarrage.SERVICE_CLUB.statistiques());
        r.getRequestDispatcher("/WEB-INF/vues/tableau.jsp").forward(r,p);
    }
}
