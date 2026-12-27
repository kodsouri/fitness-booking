package tn.fitness.fitnessbooking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "fitness_classes")
public class FitnessClass {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private LocalDateTime startsAt;   // heure de Tunis

    private int durationMin;
    private int capacity;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Room room;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Instructor instructor;

    protected FitnessClass() {}
    public FitnessClass(String title, LocalDateTime startsAt, int durationMin,
                        int capacity, Room room, Instructor instructor) {
        this.title = title;
        this.startsAt = startsAt;
        this.durationMin = durationMin;
        this.capacity = capacity;
        this.room = room;
        this.instructor = instructor;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public LocalDateTime getStartsAt() { return startsAt; }
    public int getDurationMin() { return durationMin; }
    public int getCapacity() { return capacity; }
    public Room getRoom() { return room; }
    public Instructor getInstructor() { return instructor; }

    public void setCapacity(int capacity) { this.capacity = capacity; }

    public void update(String title, LocalDateTime startsAt, int durationMin,
                       Room room, Instructor instructor) {
        this.title = title;
        this.startsAt = startsAt;
        this.durationMin = durationMin;
        this.room = room;
        this.instructor = instructor;
    }
}