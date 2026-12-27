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
        req.setAttribute("rooms", service.list());
        req.getRequestDispatcher("/WEB-INF/views/rooms.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        req.setCharacterEncoding("UTF-8");
        boolean ok = service.create(req.getParameter("name"));
        resp.sendRedirect(req.getContextPath() + "/rooms" + (ok ? "" : "?error=1"));
    }
}
