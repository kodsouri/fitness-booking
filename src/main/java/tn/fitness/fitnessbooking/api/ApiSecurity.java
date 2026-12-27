package tn.fitness.fitnessbooking.api;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;
import tn.fitness.fitnessbooking.model.Role;
import tn.fitness.fitnessbooking.security.UserSession;

@RequestScoped
public class ApiSecurity {
    @Inject private UserSession session;

    public Long user() {
        if (!session.isLoggedIn()) throw new WebApplicationException(401);
        return session.getUserId();
    }

    public Long member(String csrf) {
        Long id = user();
        if (session.getRole() != Role.MEMBER || !session.getCsrfToken().equals(csrf)) {
            throw new WebApplicationException(403);
        }
        return id;
    }
}