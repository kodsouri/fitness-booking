package tn.fitness.fitnessbooking.web;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import tn.fitness.fitnessbooking.service.*;

@WebServlet("/admin/class-edit")
public class ClassEditServlet extends HttpServlet {
    @Inject private EditService edits;
    @Inject private ClassAdminService admin;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            var fc = edits.find(Long.valueOf(req.getParameter("id")));
            if (fc == null) {
                resp.sendError(404);
                return;
            }
            req.setAttribute("fc", fc);
        } catch (NumberFormatException e) {
            resp.sendError(400);
            return;
        }
        req.setAttribute("rooms", admin.rooms());
        req.setAttribute("instructors", admin.instructors());
        req.getRequestDispatcher("/WEB-INF/views/class-edit.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        boolean ok;
        try {
            ok = edits.updateClass(Long.valueOf(req.getParameter("id")),
                    req.getParameter("title"),
                    LocalDateTime.parse(String.valueOf(req.getParameter("startsAt"))),
                    Integer.parseInt(req.getParameter("duration")),
                    Long.valueOf(req.getParameter("room")),
                    Long.valueOf(req.getParameter("instructor")));
        } catch (NumberFormatException | DateTimeParseException e) {
            ok = false;
        }
        resp.sendRedirect(req.getContextPath() + "/admin/classes?ok=" + ok);
    }
}
