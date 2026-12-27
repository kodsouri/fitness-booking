package tn.fitness.fitnessbooking.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.time.*;
import java.util.List;
import tn.fitness.fitnessbooking.model.FitnessClass;
import tn.fitness.fitnessbooking.repository.FitnessClassRepository;

@Stateless
public class ClassService {
    @Inject private FitnessClassRepository classes;

    public List<FitnessClass> upcoming() {
        return classes.findAfter(LocalDateTime.now(ZoneId.of("Africa/Tunis")));
    }
}