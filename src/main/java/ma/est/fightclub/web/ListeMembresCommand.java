package ma.est.fightclub.web;
import jakarta.servlet.http.*;
import ma.est.fightclub.dao.Demarrage;
public class ListeMembresCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p) throws Exception {
        Flash.afficher(r); String q=r.getParameter("q"), statut=r.getParameter("statut"); r.setAttribute("recherche",q==null?"":q); r.setAttribute("statut",statut==null?"":statut);
        String edit=r.getParameter("edit");
        if(edit!=null) r.setAttribute("membreModifie",Demarrage.SERVICE_MEMBRES.chercher(Integer.parseInt(edit)));
        r.setAttribute("membres",Demarrage.SERVICE_MEMBRES.lister(q,statut)); r.getRequestDispatcher("/WEB-INF/vues/membres.jsp").forward(r,p);
    }
}
