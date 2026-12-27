package tn.fitness.fitnessbooking.web;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import tn.fitness.fitnessbooking.service.InstructorService;

@WebServlet("/admin/instructors")
public class InstructorServlet extends HttpServlet {
    @Inject private InstructorService service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        show(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        var errors = service.create(req.getParameter("name"), req.getParameter("email"),
                req.getParameter("password"), req.getParameter("speciality"));
        if (errors.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/admin/instructors");
            return;
        }
        req.setAttribute("errors", errors);
        show(req, resp);
    }

    private void show(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("instructors", service.all());
        req.getRequestDispatcher("/WEB-INF/views/instructors.jsp").forward(req, resp);
    }
}
