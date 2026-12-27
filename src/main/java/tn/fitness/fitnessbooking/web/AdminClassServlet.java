package tn.fitness.fitnessbooking.web;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import tn.fitness.fitnessbooking.service.*;

@WebServlet("/admin/classes")
public class AdminClassServlet extends HttpServlet {
    @Inject private ClassAdminService admin;
    @Inject private ClassService classes;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("classes", classes.upcoming());
        req.setAttribute("rooms", admin.rooms());
        req.setAttribute("instructors", admin.instructors());
        req.getRequestDispatcher("/WEB-INF/views/admin-classes.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        boolean ok;
        try {
            ok = switch (String.valueOf(req.getParameter("action"))) {
                case "create" -> admin.create(req.getParameter("title"),
                        LocalDateTime.parse(String.valueOf(req.getParameter("startsAt"))),
                        number(req, "duration"), number(req, "capacity"),
                        Long.valueOf(req.getParameter("room")),
                        Long.valueOf(req.getParameter("instructor")));
                case "capacity" -> admin.changeCapacity(
                        Long.valueOf(req.getParameter("id")), number(req, "capacity"));
                case "delete" -> admin.delete(Long.valueOf(req.getParameter("id")));
                default -> false;
            };
        } catch (NumberFormatException | DateTimeParseException e) {
            ok = false;
        }
        resp.sendRedirect(req.getContextPath() + "/admin/classes?ok=" + ok);
    }

    private int number(HttpServletRequest req, String name) {
        return Integer.parseInt(req.getParameter(name));
    }
}
