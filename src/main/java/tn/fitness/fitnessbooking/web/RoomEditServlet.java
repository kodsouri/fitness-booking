package tn.fitness.fitnessbooking.web;

import jakarta.inject.Inject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import tn.fitness.fitnessbooking.service.EditService;

@WebServlet("/admin/room-edit")
public class RoomEditServlet extends HttpServlet {
    @Inject private EditService edits;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        boolean ok;
        try {
            Long id = Long.valueOf(req.getParameter("id"));
            ok = "delete".equals(req.getParameter("action"))
                    ? edits.deleteRoom(id)
                    : edits.renameRoom(id, req.getParameter("name"));
        } catch (NumberFormatException e) {
            ok = false;
        }
        resp.sendRedirect(req.getContextPath() + "/rooms?ok=" + ok);
    }
}