package tn.fitness.fitnessbooking.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import tn.fitness.fitnessbooking.model.Instructor;

@ApplicationScoped
public class InstructorRepository {
    @PersistenceContext(unitName = "fitnessPU")
    private EntityManager em;

    public void save(Instructor instructor) { em.persist(instructor); }
}
