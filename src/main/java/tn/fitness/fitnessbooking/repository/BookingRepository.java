package tn.fitness.fitnessbooking.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.List;
import java.util.Optional;
import tn.fitness.fitnessbooking.model.*;

@ApplicationScoped
public class BookingRepository {
    @PersistenceContext(unitName = "fitnessPU")
    private EntityManager em;

    public void save(Booking b) { em.persist(b); }
    public Booking findById(Long id) { return em.find(Booking.class, id); }

    public long countConfirmed(Long classId) {
        return em.createQuery("SELECT COUNT(b) FROM Booking b "
                        + "WHERE b.fitnessClass.id = :classId AND b.status = :status", Long.class)
                .setParameter("classId", classId)
                .setParameter("status", BookingStatus.CONFIRMED)
                .getSingleResult();
    }

    public Optional<Booking> find(Long memberId, Long classId) {
        return em.createQuery("SELECT b FROM Booking b "
                        + "WHERE b.member.id = :memberId AND b.fitnessClass.id = :classId", Booking.class)
                .setParameter("memberId", memberId)
                .setParameter("classId", classId)
                .getResultStream().findFirst();
    }

    public Optional<Long> classIdOf(Long bookingId) {
        return em.createQuery("SELECT b.fitnessClass.id FROM Booking b WHERE b.id = :id", Long.class)
                .setParameter("id", bookingId)
                .getResultStream().findFirst();
    }

    public List<Booking> confirmedOf(Long memberId) {
        return em.createQuery("SELECT b FROM Booking b WHERE b.member.id = :memberId "
                        + "AND b.status = :status", Booking.class)
                .setParameter("memberId", memberId)
                .setParameter("status", BookingStatus.CONFIRMED)
                .getResultList();
    }
}