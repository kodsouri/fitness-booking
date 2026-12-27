package tn.fitness.fitnessbooking.api;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import java.util.Map;
import tn.fitness.fitnessbooking.security.UserSession;
import tn.fitness.fitnessbooking.service.AuthService;

@Path("/login")
@RequestScoped
public class AuthResource {
    @Inject private AuthService auth;
    @Inject private UserSession session;
    @Context private HttpServletRequest request;

    public record Credentials(String email, String password) {}

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Map<String, String> login(Credentials c) {
        if (c == null) throw new WebApplicationException(400);
        var user = auth.login(c.email(), c.password())
                .orElseThrow(() -> new WebApplicationException(401));
        request.getSession();
        request.changeSessionId();
        session.login(user);
        return Map.of("csrfToken", session.getCsrfToken());
    }
}
