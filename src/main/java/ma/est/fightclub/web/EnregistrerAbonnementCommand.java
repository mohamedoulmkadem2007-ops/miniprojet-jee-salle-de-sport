package ma.est.fightclub.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.fightclub.model.Abonnement;
import ma.est.fightclub.dao.Demarrage;

public class EnregistrerAbonnementCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p)throws Exception{
        if(!"POST".equalsIgnoreCase(r.getMethod())){p.sendError(405);return;}
        Abonnement a=new Abonnement();String id=r.getParameter("id");if(id!=null&&!id.isBlank())a.setId(Integer.parseInt(id));
        String type=r.getParameter("type");
        if(type==null||type.isBlank()||type.trim().length()>60)throw new IllegalArgumentException("Saisissez un nom d'abonnement (60 caractères maximum).");
        a.setMembreId(Integer.parseInt(r.getParameter("membreId")));a.setType(type.trim());a.setDateDebut(r.getParameter("dateDebut"));a.setDateFin(r.getParameter("dateFin"));a.setPrix(Double.parseDouble(r.getParameter("prix")));
        Demarrage.SERVICE_CLUB.enregistrerAbonnement(a);Flash.ajouter(r,"success","L'abonnement a été enregistré.");p.sendRedirect(r.getContextPath()+"/app/abonnements");
    }
}
