package tn.fitness.fitnessbooking.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import tn.fitness.fitnessbooking.model.FitnessClass;

@ApplicationScoped
public class FitnessClassRepository {
    @PersistenceContext(unitName = "fitnessPU")
    private EntityManager em;

    public void save(FitnessClass fitnessClass) { em.persist(fitnessClass); }

    public List<FitnessClass> findAfter(LocalDateTime now) {
        return em.createQuery("SELECT c FROM FitnessClass c JOIN FETCH c.room "
                        + "JOIN FETCH c.instructor i JOIN FETCH i.user "
                        + "WHERE c.startsAt > :now ORDER BY c.startsAt", FitnessClass.class)
                .setParameter("now", now)
                .getResultList();
    }

    public FitnessClass lock(Long id) {
        return em.find(FitnessClass.class, id, LockModeType.PESSIMISTIC_WRITE);
    }
}