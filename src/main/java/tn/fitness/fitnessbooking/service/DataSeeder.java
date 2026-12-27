package tn.fitness.fitnessbooking.service;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.inject.Inject;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.time.*;
import java.util.Properties;
import java.util.logging.Logger;
import tn.fitness.fitnessbooking.model.*;
import tn.fitness.fitnessbooking.repository.*;
import tn.fitness.fitnessbooking.security.PasswordHasher;

@Singleton
@Startup
public class DataSeeder {
    @Inject private UserRepository users;
    @Inject private RoomRepository rooms;
    @Inject private InstructorRepository instructors;
    @Inject private FitnessClassRepository classes;
    @Inject private PasswordHasher hasher;

    @PostConstruct
    public void seed() {
        if (users.count() > 0) return;

        boolean prod = isProd();
        String secret = System.getenv("FITNESS_SEED_PASSWORD");
        if (prod && (secret == null || secret.length() < 12)) {
            Logger.getLogger(DataSeeder.class.getName()).warning(
                    "No seeding: set FITNESS_SEED_PASSWORD (12+ characters)");
            return;
        }

        add("Admin Test", "admin@fitness.test", prod ? secret : "Admin123!", Role.ADMIN);
        User coach = add("Coach Test", "coach@fitness.test", prod ? secret : "Coach123!", Role.INSTRUCTOR);
        add("Member Test", "member@fitness.test", prod ? secret : "Member123!", Role.MEMBER);
        add("Member Deux", "member2@fitness.test", prod ? secret : "Member123!", Role.MEMBER);

        Room room = new Room("Salle A");
        rooms.save(room);
        Instructor instructor = new Instructor(coach, "Cardio");
        instructors.save(instructor);

        LocalDateTime tomorrow = LocalDate.now(ZoneId.of("Africa/Tunis"))
                .plusDays(1).atTime(18, 0);
        classes.save(new FitnessClass("Zumba", tomorrow, 60, 15, room, instructor));
        classes.save(new FitnessClass("Yoga", tomorrow.plusDays(1), 60, 1, room, instructor));
    }

    private boolean isProd() {
        try (InputStream in = DataSeeder.class.getResourceAsStream("/app.properties")) {
            Properties p = new Properties();
            p.load(in);
            return "prod".equals(p.getProperty("app.profile"));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private User add(String name, String email, String password, Role role) {
        User user = new User(name, email, hasher.hash(password), role);
        users.save(user);
        return user;
    }
}