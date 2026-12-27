package tn.fitness.fitnessbooking.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.Optional;
import tn.fitness.fitnessbooking.model.User;

@ApplicationScoped
public class UserRepository {
    @PersistenceContext(unitName = "fitnessPU")
    private EntityManager em;

    public void save(User user) { em.persist(user); }

    public User findById(Long id) { return em.find(User.class, id); }

    public Optional<User> findByEmail(String email) {
        return em.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst();
    }

    public long count() {
        return em.createQuery("SELECT COUNT(u) FROM User u", Long.class)
                .getSingleResult();
    }
}