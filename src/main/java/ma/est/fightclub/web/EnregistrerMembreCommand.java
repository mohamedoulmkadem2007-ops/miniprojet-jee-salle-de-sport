package ma.est.fightclub.web;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.Part;
import ma.est.fightclub.model.Membre;
import ma.est.fightclub.dao.Demarrage;

public class EnregistrerMembreCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p) throws Exception {
        if(!"POST".equalsIgnoreCase(r.getMethod())){p.sendError(405);return;}
        String sid=r.getParameter("id");
        Membre m=sid==null||sid.isBlank()?new Membre():Demarrage.SERVICE_MEMBRES.chercher(Integer.parseInt(sid));
        if(m==null){p.sendError(404);return;}
        m.setNom(propre(r.getParameter("nom"))); m.setPrenom(propre(r.getParameter("prenom")));
        m.setTelephone(propre(r.getParameter("telephone"))); m.setEmail(propre(r.getParameter("email")));
        Part photo=r.getPart("photo");
        if(photo!=null&&photo.getSize()>0){
            String type=photo.getContentType(); String ext="image/png".equals(type)?".png":"image/jpeg".equals(type)?".jpg":"";
            if(ext.isEmpty()||photo.getSize()>5*1024*1024) throw new IllegalArgumentException("Choisissez une image PNG ou JPEG de moins de 5 Mo.");
            String nom=UUID.randomUUID()+ext; String dossier=r.getServletContext().getRealPath("/uploads");
            if(dossier==null) throw new IllegalStateException("Le dossier uploads du serveur est indisponible.");
            Files.createDirectories(Path.of(dossier)); photo.write(Path.of(dossier,nom).toString()); m.setPhoto(nom);
        }
        Demarrage.SERVICE_MEMBRES.enregistrer(m); Flash.ajouter(r,"success","Les informations du membre ont été enregistrées.");
        p.sendRedirect(r.getContextPath()+"/app/membres");
    }
    private String propre(String s){return s==null?"":s.trim();}
}
