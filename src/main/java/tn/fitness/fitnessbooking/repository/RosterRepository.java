package tn.fitness.fitnessbooking.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.List;
import tn.fitness.fitnessbooking.model.*;

@ApplicationScoped
public class RosterRepository {
    @PersistenceContext(unitName = "fitnessPU")
    private EntityManager em;

    public FitnessClass findClass(Long id) { return em.find(FitnessClass.class, id); }
    public Booking findBooking(Long id) { return em.find(Booking.class, id); }

    public List<String> memberNames(Long classId) {
        return em.createQuery("SELECT b.member.fullName FROM Booking b "
                        + "WHERE b.fitnessClass.id = :classId AND b.status = :status "
                        + "ORDER BY b.member.fullName", String.class)
                .setParameter("classId", classId)
                .setParameter("status", BookingStatus.CONFIRMED)
                .getResultList();
    }
}