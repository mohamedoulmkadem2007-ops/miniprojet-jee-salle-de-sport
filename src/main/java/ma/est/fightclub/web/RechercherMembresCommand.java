package ma.est.fightclub.web;
import jakarta.servlet.http.*;
public class RechercherMembresCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p) throws Exception { p.sendRedirect(r.getContextPath()+"/app/membres?q="+java.net.URLEncoder.encode(r.getParameter("q")==null?"":r.getParameter("q"),"UTF-8")); }
}
