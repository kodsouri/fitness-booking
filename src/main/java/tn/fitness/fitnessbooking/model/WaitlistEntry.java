package tn.fitness.fitnessbooking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "waitlist_entries",
        uniqueConstraints = @UniqueConstraint(columnNames = {"member_id", "class_id"}))
public class WaitlistEntry {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "member_id")
    private User member;

    @ManyToOne(optional = false)
    @JoinColumn(name = "class_id")
    private FitnessClass fitnessClass;

    private LocalDateTime joinedAt = LocalDateTime.now();

    protected WaitlistEntry() {}
    public WaitlistEntry(User member, FitnessClass fitnessClass) {
        this.member = member;
        this.fitnessClass = fitnessClass;
    }

    public Long getId() { return id; }
    public User getMember() { return member; }
    public FitnessClass getFitnessClass() { return fitnessClass; }
    public LocalDateTime getJoinedAt() { return joinedAt; }
}
