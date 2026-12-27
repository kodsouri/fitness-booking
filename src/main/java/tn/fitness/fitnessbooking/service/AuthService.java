package tn.fitness.fitnessbooking.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.Optional;
import tn.fitness.fitnessbooking.model.User;
import tn.fitness.fitnessbooking.repository.UserRepository;
import tn.fitness.fitnessbooking.security.PasswordHasher;

@Stateless
public class AuthService {
    @Inject private UserRepository users;
    @Inject private PasswordHasher hasher;

    public Optional<User> login(String email, String password) {
        if (email == null || password == null) {
            return Optional.empty();
        }
        return users.findByEmail(email.trim().toLowerCase())
                .filter(u -> hasher.matches(password, u.getPasswordHash()));
    }
}