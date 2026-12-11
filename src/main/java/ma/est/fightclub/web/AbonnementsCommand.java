package ma.est.fightclub.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.fightclub.dao.Demarrage;

public class AbonnementsCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p)throws Exception{
        Flash.afficher(r);String edit=r.getParameter("edit");
        if(edit!=null){var a=Demarrage.SERVICE_CLUB.abonnement(Integer.parseInt(edit));if(a!=null)r.setAttribute("abonnementModifie",a);}
        r.setAttribute("abonnements",Demarrage.SERVICE_CLUB.abonnements());r.setAttribute("membres",Demarrage.SERVICE_MEMBRES.lister(""));
        r.getRequestDispatcher("/WEB-INF/vues/abonnements.jsp").forward(r,p);
    }
}
