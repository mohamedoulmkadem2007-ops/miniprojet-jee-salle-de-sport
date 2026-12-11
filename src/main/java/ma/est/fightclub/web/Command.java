package ma.est.fightclub.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface Command { void executer(HttpServletRequest request, HttpServletResponse response) throws Exception; }
