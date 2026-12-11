package ma.est.fightclub.web;

import jakarta.servlet.http.HttpServletRequest;

final class Flash {
    static void ajouter(HttpServletRequest r, String type, String message) {
        r.getSession().setAttribute("flashType", type); r.getSession().setAttribute("flashMessage", message);
    }
    static void afficher(HttpServletRequest r) {
        var s = r.getSession(false); if (s == null) return;
        r.setAttribute("flashType", s.getAttribute("flashType"));
        r.setAttribute("flashMessage", s.getAttribute("flashMessage"));
        s.removeAttribute("flashType"); s.removeAttribute("flashMessage");
    }
    private Flash() { }
}
