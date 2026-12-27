package tn.fitness.fitnessbooking.web;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import tn.fitness.fitnessbooking.model.User;
import tn.fitness.fitnessbooking.security.UserSession;
import tn.fitness.fitnessbooking.service.AuthService;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Inject private AuthService auth;
    @Inject private UserSession userSession;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        User user = auth.login(req.getParameter("email"),
                req.getParameter("password")).orElse(null);
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login?error=1");
            return;
        }
        req.getSession();
        req.changeSessionId();   // contre la fixation de session
        userSession.login(user);
        resp.sendRedirect(req.getContextPath() + "/classes");
    }
}
