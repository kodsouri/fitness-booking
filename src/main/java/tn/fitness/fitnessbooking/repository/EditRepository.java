package tn.fitness.fitnessbooking.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import tn.fitness.fitnessbooking.model.*;

@ApplicationScoped
public class EditRepository {
    @PersistenceContext(unitName = "fitnessPU")
    private EntityManager em;

    public Room room(Long id) { return em.find(Room.class, id); }
    public Instructor instructor(Long id) { return em.find(Instructor.class, id); }
    public void delete(Room room) { em.remove(room); }

    public long classesIn(Long roomId) {
        return em.createQuery("SELECT COUNT(c) FROM FitnessClass c WHERE c.room.id = :id", Long.class)
                .setParameter("id", roomId).getSingleResult();
    }

    public FitnessClass classWithDetails(Long id) {
        return em.createQuery("SELECT c FROM FitnessClass c JOIN FETCH c.room "
                        + "JOIN FETCH c.instructor WHERE c.id = :id", FitnessClass.class)
                .setParameter("id", id)
                .getResultStream().findFirst().orElse(null);
    }
}
