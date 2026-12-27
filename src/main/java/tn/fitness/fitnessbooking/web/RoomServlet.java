package tn.fitness.fitnessbooking.web;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import tn.fitness.fitnessbooking.service.RoomService;

@WebServlet("/rooms")
public class RoomServlet extends HttpServlet {
    @Inject
    private RoomService service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        show(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        var errors = service.validate(name);
        if (errors.isEmpty()) {
            service.create(name);
            resp.sendRedirect(req.getContextPath() + "/rooms");
            return;
        }
        req.setAttribute("errors", errors);
        show(req, resp);
    }

    private void show(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("rooms", service.list());
        req.getRequestDispatcher("/WEB-INF/views/rooms.jsp").forward(req, resp);
    }
}