package tn.fitness.fitnessbooking.web;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import tn.fitness.fitnessbooking.security.UserSession;
import tn.fitness.fitnessbooking.service.RosterService;

@WebServlet("/roster")
public class RosterServlet extends HttpServlet {
    @Inject private RosterService rosters;
    @Inject private UserSession session;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        long id;
        try {
            id = Long.parseLong(req.getParameter("id"));
        } catch (NumberFormatException e) {
            resp.sendError(400);
            return;
        }
        if (!rosters.classExists(id)) {
            resp.sendError(404);
            return;
        }
        if (!rosters.canSee(id, session.getUserId(), session.getRole())) {
            resp.sendError(403);
            return;
        }
        req.setAttribute("members", rosters.roster(id));
        req.getRequestDispatcher("/WEB-INF/views/roster.jsp").forward(req, resp);
    }
}