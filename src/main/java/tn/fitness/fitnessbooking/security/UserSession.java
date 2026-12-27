package tn.fitness.fitnessbooking.security;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.UUID;
import tn.fitness.fitnessbooking.model.Role;
import tn.fitness.fitnessbooking.model.User;

@Named
@SessionScoped
public class UserSession implements Serializable {
    private Long userId;
    private String fullName;
    private Role role;
    private final String csrfToken = UUID.randomUUID().toString();

    public void login(User user) {
        userId = user.getId();
        fullName = user.getFullName();
        role = user.getRole();
    }

    public boolean isLoggedIn() { return userId != null; }
    public Long getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public Role getRole() { return role; }
    public String getCsrfToken() { return csrfToken; }
}
