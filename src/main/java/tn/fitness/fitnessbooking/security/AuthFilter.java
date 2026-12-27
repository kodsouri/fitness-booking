package tn.fitness.fitnessbooking.security;

import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;
import tn.fitness.fitnessbooking.model.Role;

@WebFilter("/*")
public class AuthFilter extends HttpFilter {
    @Inject private UserSession userSession;

    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse resp,
                            FilterChain chain) throws IOException, ServletException {
        req.setCharacterEncoding("UTF-8");
        String path = req.getServletPath();

        if (path.startsWith("/api")) {   // l'API a son propre contrôle
            chain.doFilter(req, resp);
            return;
        }
        if (req.getMethod().equals("POST")
                && !userSession.getCsrfToken().equals(req.getParameter("csrf"))) {
            resp.sendError(403);
            return;
        }
        if (!path.equals("/login") && !path.startsWith("/css/")) {
            if (!userSession.isLoggedIn()) {
                resp.sendRedirect(req.getContextPath() + "/login");
                return;
            }
            if ((path.equals("/rooms") || path.startsWith("/admin"))
                    && userSession.getRole() != Role.ADMIN) {
                resp.sendError(403);
                return;
            }
        }
        chain.doFilter(req, resp);
    }
}