package tn.fitness.fitnessbooking.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.time.*;
import tn.fitness.fitnessbooking.model.*;
import tn.fitness.fitnessbooking.repository.*;

@Stateless
public class EditService {
    @Inject private EditRepository edits;
    @Inject private RoomRepository rooms;
    @Inject private FitnessClassRepository classes;

    public boolean renameRoom(Long id, String name) {
        Room room = edits.room(id);
        String n = name == null ? "" : name.trim();
        if (room == null || n.isEmpty() || n.length() > 100 || rooms.existsByName(n)) return false;
        room.setName(n);
        return true;
    }

    public boolean deleteRoom(Long id) {
        Room room = edits.room(id);
        if (room == null || edits.classesIn(id) > 0) return false;
        edits.delete(room);
        return true;
    }

    public FitnessClass find(Long id) { return edits.classWithDetails(id); }

    public boolean updateClass(Long id, String title, LocalDateTime startsAt,
                               int duration, Long roomId, Long instructorId) {
        FitnessClass fc = classes.lock(id);
        Room room = edits.room(roomId);
        Instructor instructor = edits.instructor(instructorId);
        if (fc == null || room == null || instructor == null
                || title == null || title.isBlank() || title.length() > 100
                || duration < 15 || duration > 240
                || !startsAt.isAfter(LocalDateTime.now(ZoneId.of("Africa/Tunis")))) {
            return false;
        }
        fc.update(title.trim(), startsAt, duration, room, instructor);
        return true;
    }
}
