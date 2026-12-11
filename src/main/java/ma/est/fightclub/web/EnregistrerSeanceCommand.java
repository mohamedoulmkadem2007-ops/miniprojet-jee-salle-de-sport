package ma.est.fightclub.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.fightclub.model.Seance;
import ma.est.fightclub.dao.Demarrage;

public class EnregistrerSeanceCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p)throws Exception{
        if(!"POST".equalsIgnoreCase(r.getMethod())){p.sendError(405);return;}
        Seance s=new Seance();String id=r.getParameter("id");if(id!=null&&!id.isBlank())s.setId(Integer.parseInt(id));s.setTitre(r.getParameter("titre"));s.setCoach(r.getParameter("coach"));s.setDateHeure(r.getParameter("dateHeure"));s.setCapacite(Integer.parseInt(r.getParameter("capacite")));
        Demarrage.SERVICE_CLUB.enregistrerSeance(s);Flash.ajouter(r,"success","La séance a été enregistrée.");p.sendRedirect(r.getContextPath()+"/app/seances");
    }
}
