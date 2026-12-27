package tn.fitness.fitnessbooking.service;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.inject.Inject;
import java.time.*;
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
        add("Admin Test", "admin@fitness.test", "Admin123!", Role.ADMIN);
        User coach = add("Coach Test", "coach@fitness.test", "Coach123!", Role.INSTRUCTOR);
        add("Member Test", "member@fitness.test", "Member123!", Role.MEMBER);
        add("Member Deux", "member2@fitness.test", "Member123!", Role.MEMBER);

        Room room = new Room("Salle A");
        rooms.save(room);
        Instructor instructor = new Instructor(coach, "Cardio");
        instructors.save(instructor);

        LocalDateTime tomorrow = LocalDate.now(ZoneId.of("Africa/Tunis"))
                .plusDays(1).atTime(18, 0);
        classes.save(new FitnessClass("Zumba", tomorrow, 60, 15, room, instructor));
        classes.save(new FitnessClass("Yoga", tomorrow.plusDays(1), 60, 1, room, instructor));
    }

    private User add(String name, String email, String password, Role role) {
        User user = new User(name, email, hasher.hash(password), role);
        users.save(user);
        return user;
    }
}