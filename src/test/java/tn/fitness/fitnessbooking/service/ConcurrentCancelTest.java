package tn.fitness.fitnessbooking.service;

import static org.junit.jupiter.api.Assertions.*;

import jakarta.persistence.*;
import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.concurrent.*;
import org.junit.jupiter.api.*;
import tn.fitness.fitnessbooking.model.*;
import tn.fitness.fitnessbooking.repository.*;

class ConcurrentCancelTest {
    private EntityManagerFactory emf;

    private interface Work<T> {
        T run(EntityManager em, BookingService service) throws Exception;
    }

    @BeforeEach
    void setUp() {
        emf = Persistence.createEntityManagerFactory("testPU");
    }

    @AfterEach
    void tearDown() {
        emf.close();
    }

    @RepeatedTest(10)
    void twoCancellationsPromoteTwoDifferentMembers() throws Exception {
        Long classId = inTx((em, s) -> {
            User coach = new User("coach", "coach@test.tn", "x", Role.INSTRUCTOR);
            Room room = new Room("Salle C");
            Instructor i = new Instructor(coach, "Yoga");
            FitnessClass c = new FitnessClass("Yoga",
                    LocalDateTime.now().plusDays(2), 60, 2, room, i);
            em.persist(coach);
            em.persist(room);
            em.persist(i);
            em.persist(c);
            return c.getId();
        });
        Long m1 = member("m1");
        Long m2 = member("m2");
        Long m3 = member("m3");
        Long m4 = member("m4");

        assertTrue((Boolean) inTx((em, s) -> s.book(m1, classId)));
        assertTrue((Boolean) inTx((em, s) -> s.book(m2, classId)));
        assertTrue((Boolean) inTx((em, s) -> s.join(m3, classId)));
        assertTrue((Boolean) inTx((em, s) -> s.join(m4, classId)));
        Long b1 = inTx((em, s) -> s.myBookings(m1).get(classId));
        Long b2 = inTx((em, s) -> s.myBookings(m2).get(classId));

        CyclicBarrier start = new CyclicBarrier(2);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            Future<Boolean> first = pool.submit(() -> inTx((em, s) -> {
                start.await(5, TimeUnit.SECONDS);
                return s.cancel(m1, b1);
            }));
            Future<Boolean> second = pool.submit(() -> inTx((em, s) -> {
                start.await(5, TimeUnit.SECONDS);
                return s.cancel(m2, b2);
            }));
            assertTrue(first.get(10, TimeUnit.SECONDS));
            assertTrue(second.get(10, TimeUnit.SECONDS));
        } finally {
            pool.shutdownNow();
        }

        assertTrue(inTx((em, s) -> s.myBookings(m3)).containsKey(classId));
        assertTrue(inTx((em, s) -> s.myBookings(m4)).containsKey(classId));
    }

    private Long member(String name) throws Exception {
        return inTx((em, s) -> {
            User u = new User(name, name + "@test.tn", "x", Role.MEMBER);
            em.persist(u);
            return u.getId();
        });
    }

    // Chaque appel : son EntityManager et sa transaction
    private <T> T inTx(Work<T> work) throws Exception {
        try (EntityManager em = emf.createEntityManager()) {
            BookingService service = new BookingService();
            inject(service, "bookings", withEm(new BookingRepository(), em));
            inject(service, "waitlist", withEm(new WaitlistRepository(), em));
            inject(service, "classes", withEm(new FitnessClassRepository(), em));
            inject(service, "users", withEm(new UserRepository(), em));
            em.getTransaction().begin();
            try {
                T result = work.run(em, service);
                em.getTransaction().commit();
                return result;
            } finally {
                if (em.getTransaction().isActive()) em.getTransaction().rollback();
            }
        }
    }

    private <T> T withEm(T repository, EntityManager em) throws Exception {
        inject(repository, "em", em);
        return repository;
    }

    private static void inject(Object target, String name, Object value) throws Exception {
        Field field = target.getClass().getDeclaredField(name);
        field.setAccessible(true);
        field.set(target, value);
    }
}