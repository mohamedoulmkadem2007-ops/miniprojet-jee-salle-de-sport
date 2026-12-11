package ma.est.fightclub.web;
import jakarta.servlet.http.*;
public class DeconnexionCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p) throws Exception {
        if(!"POST".equalsIgnoreCase(r.getMethod())){p.sendError(405);return;}
        if (r.getSession(false)!=null) r.getSession(false).invalidate();
        FrontController.cookie(r,p,"",0); p.sendRedirect(r.getContextPath()+"/app/connexion");
    }
}
