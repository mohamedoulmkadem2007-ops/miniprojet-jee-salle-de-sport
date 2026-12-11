package ma.est.fightclub.web;
import jakarta.servlet.http.*;
import ma.est.fightclub.dao.Demarrage;

public class InscriptionCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p) throws Exception {
        if (!"POST".equalsIgnoreCase(r.getMethod())) { Flash.afficher(r); r.getRequestDispatcher("/WEB-INF/vues/inscription.jsp").forward(r,p); return; }
        try { Demarrage.AUTHENTIFICATION.inscrire(r.getParameter("nomUtilisateur"),r.getParameter("motDePasse"));
            Flash.ajouter(r,"success","Compte créé. Connectez-vous."); p.sendRedirect(r.getContextPath()+"/app/connexion");
        } catch (IllegalArgumentException e) { r.setAttribute("erreur",e.getMessage()); r.getRequestDispatcher("/WEB-INF/vues/inscription.jsp").forward(r,p); }
    }
}
