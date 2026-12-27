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
        show(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = String.valueOf(req.getParameter("action"));
        if (action.equals("create")) {
            create(req, resp);
            return;
        }
        boolean ok;
        try {
            ok = switch (action) {
                case "capacity" -> admin.changeCapacity(
                        Long.valueOf(req.getParameter("id")),
                        Integer.parseInt(req.getParameter("capacity")));
                case "delete" -> admin.delete(Long.valueOf(req.getParameter("id")));
                default -> false;
            };
        } catch (NumberFormatException e) {
            ok = false;
        }
        resp.sendRedirect(req.getContextPath() + "/admin/classes?ok=" + ok);
    }

    private void create(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String title = req.getParameter("title");
        LocalDateTime startsAt = date(req.getParameter("startsAt"));
        Integer duration = integer(req.getParameter("duration"));
        Integer capacity = integer(req.getParameter("capacity"));
        Long room = id(req.getParameter("room"));
        Long instructor = id(req.getParameter("instructor"));

        var errors = admin.validate(title, startsAt, duration, capacity, room, instructor);
        if (errors.isEmpty()) {
            boolean ok = admin.create(title, startsAt, duration, capacity, room, instructor);
            resp.sendRedirect(req.getContextPath() + "/admin/classes?ok=" + ok);
            return;
        }
        req.setAttribute("errors", errors);
        show(req, resp);
    }

    private void show(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("classes", classes.upcoming());
        req.setAttribute("rooms", admin.rooms());
        req.setAttribute("instructors", admin.instructors());
        req.getRequestDispatcher("/WEB-INF/views/admin-classes.jsp").forward(req, resp);
    }

    private static Integer integer(String value) {
        try {
            return Integer.valueOf(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static Long id(String value) {
        try {
            return Long.valueOf(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static LocalDateTime date(String value) {
        try {
            return value == null ? null : LocalDateTime.parse(value);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}