package tn.fitness.fitnessbooking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings",
        uniqueConstraints = @UniqueConstraint(columnNames = {"member_id", "class_id"}))
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "member_id")
    private User member;

    @ManyToOne(optional = false)
    @JoinColumn(name = "class_id")
    private FitnessClass fitnessClass;

    @Enumerated(EnumType.STRING)
    private BookingStatus status = BookingStatus.CONFIRMED;

    private LocalDateTime createdAt = LocalDateTime.now();

    protected Booking() {}
    public Booking(User member, FitnessClass fitnessClass) {
        this.member = member;
        this.fitnessClass = fitnessClass;
    }

    public void cancel()  { status = BookingStatus.CANCELLED; }
    public void confirm() { status = BookingStatus.CONFIRMED; }

    public Long getId() { return id; }
    public User getMember() { return member; }
    public FitnessClass getFitnessClass() { return fitnessClass; }
    public BookingStatus getStatus() { return status; }
}
