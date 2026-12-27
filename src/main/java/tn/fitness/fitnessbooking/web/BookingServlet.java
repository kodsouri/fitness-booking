package tn.fitness.fitnessbooking.web;

import jakarta.inject.Inject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import tn.fitness.fitnessbooking.model.Role;
import tn.fitness.fitnessbooking.security.UserSession;
import tn.fitness.fitnessbooking.service.BookingService;

@WebServlet("/bookings")
public class BookingServlet extends HttpServlet {
    @Inject private BookingService service;
    @Inject private UserSession session;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        if (session.getRole() != Role.MEMBER) {
            resp.sendError(403);
            return;
        }
        long id;
        try {
            id = Long.parseLong(req.getParameter("id"));
        } catch (NumberFormatException e) {
            resp.sendError(400);
            return;
        }
        Long me = session.getUserId();
        boolean ok = switch (String.valueOf(req.getParameter("action"))) {
            case "book" -> service.book(me, id);
            case "cancel" -> service.cancel(me, id);
            case "join" -> service.join(me, id);
            case "leave" -> service.leave(me, id);
            default -> false;
        };
        resp.sendRedirect(req.getContextPath() + "/classes?ok=" + ok);
    }
}
