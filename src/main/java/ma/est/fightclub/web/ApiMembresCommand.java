package ma.est.fightclub.web;
import jakarta.servlet.http.*;
import ma.est.fightclub.model.Membre;
import ma.est.fightclub.dao.Demarrage;
public class ApiMembresCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p) throws Exception {
        p.setContentType("application/json; charset=UTF-8"); StringBuilder json=new StringBuilder("["); boolean premier=true;
        for(Membre m:Demarrage.SERVICE_MEMBRES.lister("")){if(!premier)json.append(',');premier=false;json.append("{\"id\":").append(m.getId()).append(",\"nom\":\"").append(e(m.getNom())).append("\",\"prenom\":\"").append(e(m.getPrenom())).append("\",\"telephone\":\"").append(e(m.getTelephone())).append("\",\"email\":\"").append(e(m.getEmail())).append("\",\"abonnement\":\"").append(e(m.getAbonnement())).append("\"}");}
        p.getWriter().write(json.append(']').toString());
    }
    private String e(String s){return s==null?"":s.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r");}
}
