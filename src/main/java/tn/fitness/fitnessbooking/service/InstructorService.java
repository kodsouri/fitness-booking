package tn.fitness.fitnessbooking.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.*;
import tn.fitness.fitnessbooking.model.*;
import tn.fitness.fitnessbooking.repository.*;
import tn.fitness.fitnessbooking.security.PasswordHasher;

@ApplicationScoped
public class InstructorService {
    @Inject private UserRepository users;
    @Inject private InstructorRepository instructors;
    @Inject private AdminRepository admin;
    @Inject private PasswordHasher hasher;

    public List<Instructor> all() { return admin.instructors(); }

    // compte + profil : les deux ou rien
    @Transactional
    public Map<String, String> create(String name, String email,
                                      String password, String speciality) {
        Map<String, String> errors = new HashMap<>();
        String n = name == null ? "" : name.trim();
        String e = email == null ? "" : email.trim().toLowerCase();
        String s = speciality == null ? "" : speciality.trim();

        if (n.isEmpty() || n.length() > 100) errors.put("name", "Nom obligatoire (100 max).");
        if (!e.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) errors.put("email", "Email invalide.");
        else if (users.findByEmail(e).isPresent()) errors.put("email", "Email déjà utilisé.");
        if (password == null || password.length() < 8 || password.length() > 72)
            errors.put("password", "Entre 8 et 72 caractères.");
        if (s.isEmpty() || s.length() > 100) errors.put("speciality", "Spécialité obligatoire (100 max).");

        if (errors.isEmpty()) {
            User user = new User(n, e, hasher.hash(password), Role.INSTRUCTOR);
            users.save(user);
            instructors.save(new Instructor(user, s));
        }
        return errors;
    }
}
}
