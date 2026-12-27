package tn.fitness.fitnessbooking.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import tn.fitness.fitnessbooking.model.Room;
import tn.fitness.fitnessbooking.repository.RoomRepository;

@Stateless
public class RoomService {
    @Inject
    private RoomRepository rooms;

    public List<Room> list() { return rooms.findAll(); }

    public Map<String, String> validate(String name) {
        Map<String, String> errors = new LinkedHashMap<>();
        if (name == null || name.isBlank()) {
            errors.put("name", "Le nom est obligatoire.");
        } else if (name.trim().length() > 100) {
            errors.put("name", "100 caractères maximum.");
        } else if (rooms.existsByName(name.trim())) {
            errors.put("name", "Ce nom est déjà utilisé.");
        }
        return errors;
    }

    public boolean create(String name) {
        if (!validate(name).isEmpty()) {
            return false;
        }
        rooms.save(new Room(name.trim()));
        return true;
    }
}