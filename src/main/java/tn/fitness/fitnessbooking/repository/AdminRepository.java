package tn.fitness.fitnessbooking.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.List;
import tn.fitness.fitnessbooking.model.*;

@ApplicationScoped
public class AdminRepository {
    @PersistenceContext(unitName = "fitnessPU")
    private EntityManager em;

    public List<Instructor> instructors() {
        return em.createQuery("SELECT i FROM Instructor i JOIN FETCH i.user ORDER BY i.id",
                Instructor.class).getResultList();
    }

    public Room room(Long id) { return em.find(Room.class, id); }
    public Instructor instructor(Long id) { return em.find(Instructor.class, id); }
    public void delete(FitnessClass c) { em.remove(c); }

    public boolean hasHistory(Long classId) {
        return count("SELECT COUNT(b) FROM Booking b WHERE b.fitnessClass.id = :id", classId) > 0
                || count("SELECT COUNT(w) FROM WaitlistEntry w WHERE w.fitnessClass.id = :id", classId) > 0;
    }

    private long count(String jpql, Long id) {
        return em.createQuery(jpql, Long.class).setParameter("id", id).getSingleResult();
    }
}
