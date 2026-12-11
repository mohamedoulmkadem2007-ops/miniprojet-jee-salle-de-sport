package ma.est.fightclub.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.fightclub.dao.Demarrage;

public class SeancesCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p)throws Exception{
        Flash.afficher(r);String edit=r.getParameter("edit");
        if(edit!=null){var x=Demarrage.SERVICE_CLUB.seance(Integer.parseInt(edit));if(x!=null)r.setAttribute("seanceModifiee",x);}
        r.setAttribute("seances",Demarrage.SERVICE_CLUB.seances());r.getRequestDispatcher("/WEB-INF/vues/seances.jsp").forward(r,p);
    }
}
