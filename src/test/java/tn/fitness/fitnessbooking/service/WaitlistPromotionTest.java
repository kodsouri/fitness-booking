package tn.fitness.fitnessbooking.service;

import static org.junit.jupiter.api.Assertions.*;

import jakarta.persistence.*;
import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.function.Supplier;
import org.junit.jupiter.api.*;
import tn.fitness.fitnessbooking.model.*;
import tn.fitness.fitnessbooking.repository.*;

class WaitlistPromotionTest {
    private EntityManagerFactory emf;
    private EntityManager em;
    private BookingService service;

    @BeforeEach
    void setUp() throws Exception {
        emf = Persistence.createEntityManagerFactory("testPU");
        em = emf.createEntityManager();
        service = new BookingService();
        inject(service, "bookings", withEm(new BookingRepository()));
        inject(service, "waitlist", withEm(new WaitlistRepository()));
        inject(service, "classes", withEm(new FitnessClassRepository()));
        inject(service, "users", withEm(new UserRepository()));
    }

    @AfterEach
    void tearDown() {
        em.close();
        emf.close();
    }

    @Test
    void cancellationPromotesFirstWaitlistedMember() {
        User coach = user("coach", Role.INSTRUCTOR);
        User m1 = user("m1", Role.MEMBER);
        User m2 = user("m2", Role.MEMBER);
        User m3 = user("m3", Role.MEMBER);
        User m4 = user("m4", Role.MEMBER);
        FitnessClass yoga = tx(() -> {
            Room room = new Room("Salle T");
            Instructor i = new Instructor(coach, "Yoga");
            FitnessClass c = new FitnessClass("Yoga",
                    LocalDateTime.now().plusDays(2), 60, 1, room, i);
            em.persist(room);
            em.persist(i);
            em.persist(c);
            return c;
        });
        Long id = yoga.getId();

        assertTrue(tx(() -> service.book(m1.getId(), id)));
        assertTrue(tx(() -> service.join(m2.getId(), id)));
        assertTrue(tx(() -> service.join(m3.getId(), id)));
        assertTrue(tx(() -> service.join(m4.getId(), id)));

        Long bookingId = tx(() -> service.myBookings(m1.getId()).get(id));
        assertTrue(tx(() -> service.cancel(m1.getId(), bookingId)));

        assertTrue(tx(() -> service.myBookings(m2.getId())).containsKey(id));
        assertEquals(1L, tx(() -> service.myPositions(m3.getId())).get(id));
        assertEquals(2L, tx(() -> service.myPositions(m4.getId())).get(id));
    }

    private User user(String name, Role role) {
        return tx(() -> {
            User u = new User(name, name + "@test.tn", "x", role);
            em.persist(u);
            return u;
        });
    }

    private <T> T tx(Supplier<T> work) {
        em.getTransaction().begin();
        T result = work.get();
        em.getTransaction().commit();
        em.clear();
        return result;
    }

    private <T> T withEm(T repository) throws Exception {
        inject(repository, "em", em);
        return repository;
    }

    private static void inject(Object target, String name, Object value) throws Exception {
        Field field = target.getClass().getDeclaredField(name);
        field.setAccessible(true);
        field.set(target, value);
    }
}