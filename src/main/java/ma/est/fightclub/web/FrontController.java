package ma.est.fightclub.web;

import java.io.IOException;
import java.util.Set;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.fightclub.dao.Demarrage;

@WebServlet("/app/*")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024, maxRequestSize = 6 * 1024 * 1024)
public class FrontController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Set<String> ACTIONS_ADMIN = Set.of("/ajouter", "/modifier", "/supprimer", "/enregistrerAbonnement", "/supprimerAbonnement", "/enregistrerSeance", "/supprimerSeance", "/csv");

    @Override protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8"); res.setCharacterEncoding("UTF-8");
        String action = req.getPathInfo(); if (action == null || action.equals("/")) action = "/tableau";
        boolean publicAction = action.equals("/connexion") || action.equals("/inscription") || action.equals("/deconnexion");
        try {
            if (req.getSession(false) == null || req.getSession(false).getAttribute("utilisateur") == null) restaurerSession(req);
            if (!publicAction && (req.getSession(false) == null || req.getSession(false).getAttribute("utilisateur") == null)) {
                res.sendRedirect(req.getContextPath() + "/app/connexion"); return;
            }
            if (ACTIONS_ADMIN.contains(action) && !"ADMIN".equals(((ma.est.fightclub.model.Utilisateur) req.getSession().getAttribute("utilisateur")).getRole())) { res.sendError(HttpServletResponse.SC_FORBIDDEN); return; }
            Command command = commande(action);
            if (command == null) { res.sendError(404); return; }
            command.executer(req, res);
        } catch (Exception e) {
            getServletContext().log("Erreur FightClub, action " + action, e);
            Flash.ajouter(req, "error", e instanceof IllegalArgumentException ? e.getMessage() : "Une erreur est survenue. Vérifiez la base et les données saisies.");
            boolean authentifie = req.getSession(false) != null && req.getSession(false).getAttribute("utilisateur") != null;
            res.sendRedirect(req.getContextPath() + (authentifie ? "/app/tableau" : "/app/connexion"));
        }
    }

    private void restaurerSession(HttpServletRequest req) throws Exception {
        String nom = RememberMe.lire(req); if (nom == null) return;
        var u = Demarrage.AUTHENTIFICATION.chercherUtilisateur(nom); if (u != null) req.getSession(true).setAttribute("utilisateur", u);
    }

    private Command commande(String action) {
        return switch (action) {
            case "/connexion" -> new ConnexionCommand(); case "/inscription" -> new InscriptionCommand();
            case "/deconnexion" -> new DeconnexionCommand(); case "/tableau" -> new TableauCommand(); case "/membres" -> new ListeMembresCommand();
            case "/detail" -> new DetailMembreCommand(); case "/ajouter", "/modifier" -> new EnregistrerMembreCommand();
            case "/supprimer" -> new SupprimerMembreCommand(); case "/rechercher" -> new RechercherMembresCommand();
            case "/csv" -> new ExportCsvCommand(); case "/api/membres" -> new ApiMembresCommand();
            case "/client" -> new PageClientCommand(); case "/abonnements" -> new AbonnementsCommand(); case "/seances" -> new SeancesCommand();
            case "/reservations" -> new ReservationsCommand(); case "/enregistrerAbonnement" -> new EnregistrerAbonnementCommand();
            case "/supprimerAbonnement" -> new SupprimerAbonnementCommand(); case "/enregistrerSeance" -> new EnregistrerSeanceCommand();
            case "/supprimerSeance" -> new SupprimerSeanceCommand(); case "/reserver" -> new ReserverCommand(); default -> null;
        };
    }

    static void cookie(HttpServletRequest req, HttpServletResponse res, String value, int age) {
        Cookie c = new Cookie("fightclub_remember", value); c.setHttpOnly(true); c.setSecure(req.isSecure()); c.setPath(req.getContextPath().isEmpty() ? "/" : req.getContextPath()); c.setMaxAge(age);
        res.addHeader("Set-Cookie", c.getName() + "=" + c.getValue() + "; Path=" + c.getPath() + "; Max-Age=" + age + "; HttpOnly; SameSite=Lax" + (req.isSecure() ? "; Secure" : ""));
    }
}

