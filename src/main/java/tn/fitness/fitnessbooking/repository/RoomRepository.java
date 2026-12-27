package tn.fitness.fitnessbooking.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.List;
import tn.fitness.fitnessbooking.model.Room;

@ApplicationScoped
public class RoomRepository {
    @PersistenceContext(unitName = "fitnessPU")
    private EntityManager em;

    public void save(Room room) { em.persist(room); }

    public List<Room> findAll() {
        return em.createQuery("SELECT r FROM Room r ORDER BY r.name", Room.class)
                .getResultList();
    }

    public boolean existsByName(String name) {
        return em.createQuery("SELECT COUNT(r) FROM Room r WHERE r.name = :name", Long.class)
                .setParameter("name", name)
                .getSingleResult() > 0;
    }
}
