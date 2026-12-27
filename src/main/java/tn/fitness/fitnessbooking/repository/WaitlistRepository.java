package tn.fitness.fitnessbooking.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.List;
import java.util.Optional;
import tn.fitness.fitnessbooking.model.WaitlistEntry;

@ApplicationScoped
public class WaitlistRepository {
    @PersistenceContext(unitName = "fitnessPU")
    private EntityManager em;

    public void save(WaitlistEntry e) { em.persist(e); }
    public void delete(WaitlistEntry e) { em.remove(e); }

    public Optional<WaitlistEntry> first(Long classId) {
        return em.createQuery("SELECT w FROM WaitlistEntry w WHERE w.fitnessClass.id = :classId "
                        + "ORDER BY w.joinedAt, w.id", WaitlistEntry.class)
                .setParameter("classId", classId)
                .setMaxResults(1)
                .getResultStream().findFirst();
    }

    public Optional<WaitlistEntry> find(Long memberId, Long classId) {
        return em.createQuery("SELECT w FROM WaitlistEntry w WHERE w.member.id = :memberId "
                        + "AND w.fitnessClass.id = :classId", WaitlistEntry.class)
                .setParameter("memberId", memberId)
                .setParameter("classId", classId)
                .getResultStream().findFirst();
    }

    public List<WaitlistEntry> ofMember(Long memberId) {
        return em.createQuery("SELECT w FROM WaitlistEntry w WHERE w.member.id = :memberId",
                        WaitlistEntry.class)
                .setParameter("memberId", memberId)
                .getResultList();
    }

    public long position(WaitlistEntry e) {
        return em.createQuery("SELECT COUNT(w) FROM WaitlistEntry w WHERE w.fitnessClass.id = :classId "
                        + "AND (w.joinedAt < :joinedAt OR (w.joinedAt = :joinedAt AND w.id <= :id))", Long.class)
                .setParameter("classId", e.getFitnessClass().getId())
                .setParameter("joinedAt", e.getJoinedAt())
                .setParameter("id", e.getId())
                .getSingleResult();
    }
}
