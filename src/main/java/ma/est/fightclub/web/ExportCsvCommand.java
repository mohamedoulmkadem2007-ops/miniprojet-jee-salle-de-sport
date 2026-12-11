package ma.est.fightclub.web;
import java.nio.charset.StandardCharsets;
import jakarta.servlet.http.*;
import ma.est.fightclub.model.Membre;
import ma.est.fightclub.dao.Demarrage;
public class ExportCsvCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p) throws Exception {
        p.setContentType("text/csv; charset=UTF-8"); p.setHeader("Content-Disposition","attachment; filename= fightclub-membres.csv");
        var out=p.getOutputStream(); out.write(new byte[]{(byte)0xEF,(byte)0xBB,(byte)0xBF});
        StringBuilder b=new StringBuilder("id;nom;prenom;telephone;email;abonnement;date_inscription\r\n");
        for(Membre m:Demarrage.SERVICE_MEMBRES.pourCsv()) b.append(m.getId()).append(';').append(cell(m.getNom())).append(';').append(cell(m.getPrenom())).append(';').append(cell(m.getTelephone())).append(';').append(cell(m.getEmail())).append(';').append(cell(m.getAbonnement())).append(';').append(cell(m.getDateInscription())).append("\r\n");
        out.write(b.toString().getBytes(StandardCharsets.UTF_8)); out.flush();
    }
    private String cell(String s){return "\""+(s==null?"":s.replace("\"","\"\""))+"\"";}
}
