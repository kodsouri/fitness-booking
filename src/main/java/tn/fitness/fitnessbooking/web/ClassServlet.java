package tn.fitness.fitnessbooking.web;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import tn.fitness.fitnessbooking.security.UserSession;
import tn.fitness.fitnessbooking.service.BookingService;
import tn.fitness.fitnessbooking.service.ClassService;

@WebServlet("/classes")
public class ClassServlet extends HttpServlet {
    @Inject private ClassService service;
    @Inject private BookingService bookingService;
    @Inject private UserSession userSession;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        var list = service.upcoming();
        req.setAttribute("classes", list);
        req.setAttribute("free", bookingService.freePlaces(list));
        req.setAttribute("booked", bookingService.myBookings(userSession.getUserId()));
        req.setAttribute("positions", bookingService.myPositions(userSession.getUserId()));
        req.getRequestDispatcher("/WEB-INF/views/classes.jsp").forward(req, resp);
    }
}