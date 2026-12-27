package tn.fitness.fitnessbooking.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;
import tn.fitness.fitnessbooking.model.Room;
import tn.fitness.fitnessbooking.repository.RoomRepository;

@Stateless
public class RoomService {
    @Inject
    private RoomRepository rooms;

    public List<Room> list() { return rooms.findAll(); }

    public boolean create(String name) {
        if (name == null || name.isBlank() || rooms.existsByName(name.trim())) {
            return false;
        }
        rooms.save(new Room(name.trim()));
        return true;
    }
}
