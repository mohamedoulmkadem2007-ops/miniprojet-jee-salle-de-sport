package ma.est.fightclub.web;
import jakarta.servlet.http.*;
import ma.est.fightclub.model.Utilisateur;
import ma.est.fightclub.dao.Demarrage;

public class ConnexionCommand implements Command {
    public void executer(HttpServletRequest r, HttpServletResponse p) throws Exception {
        if (!"POST".equalsIgnoreCase(r.getMethod())) { Flash.afficher(r); r.getRequestDispatcher("/WEB-INF/vues/connexion.jsp").forward(r,p); return; }
        Utilisateur u = Demarrage.AUTHENTIFICATION.connecter(r.getParameter("nomUtilisateur"), r.getParameter("motDePasse"));
        if (u == null) { r.setAttribute("erreur", "Nom ou mot de passe incorrect."); r.getRequestDispatcher("/WEB-INF/vues/connexion.jsp").forward(r,p); return; }
        r.getSession(true); r.changeSessionId(); r.getSession().setAttribute("utilisateur", u);
        if ("on".equals(r.getParameter("souvenir"))) FrontController.cookie(r,p,RememberMe.creer(u.getNomUtilisateur()),30*24*60*60);
        Flash.ajouter(r,"success","Bienvenue dans votre espace FightClub.");p.sendRedirect(r.getContextPath()+"/app/tableau");
    }
}
