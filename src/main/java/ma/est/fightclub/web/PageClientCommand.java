package ma.est.fightclub.web;
import jakarta.servlet.http.*;
public class PageClientCommand implements Command {
    public void executer(HttpServletRequest r,HttpServletResponse p) throws Exception { r.getRequestDispatcher("/WEB-INF/vues/client.jsp").forward(r,p); }
}
