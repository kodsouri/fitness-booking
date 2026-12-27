package tn.fitness.fitnessbooking.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "instructors")
public class Instructor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    private String speciality;

    @OneToMany(mappedBy = "instructor")
    private List<FitnessClass> classes = new ArrayList<>();

    protected Instructor() {}
    public Instructor(User user, String speciality) {
        this.user = user;
        this.speciality = speciality;
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public String getSpeciality() { return speciality; }
    public List<FitnessClass> getClasses() { return classes; }
}
