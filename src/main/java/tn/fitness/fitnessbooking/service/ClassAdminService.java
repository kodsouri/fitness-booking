package tn.fitness.fitnessbooking.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.time.*;
import java.util.List;
import tn.fitness.fitnessbooking.model.*;
import tn.fitness.fitnessbooking.repository.*;

@Stateless
public class ClassAdminService {
    @Inject private AdminRepository admin;
    @Inject private FitnessClassRepository classes;
    @Inject private RoomRepository rooms;
    @Inject private BookingRepository bookings;
    @Inject private WaitlistRepository waitlist;

    public List<Room> rooms() { return rooms.findAll(); }
    public List<Instructor> instructors() { return admin.instructors(); }

    public boolean create(String title, LocalDateTime startsAt, int duration,
                          int capacity, Long roomId, Long instructorId) {
        Room room = admin.room(roomId);
        Instructor instructor = admin.instructor(instructorId);
        if (title == null || title.isBlank() || title.length() > 100
                || !startsAt.isAfter(now()) || duration < 15 || duration > 240
                || capacity < 1 || capacity > 100 || room == null || instructor == null) {
            return false;
        }
        classes.save(new FitnessClass(title.trim(), startsAt, duration,
                capacity, room, instructor));
        return true;
    }

    // jamais sous le nombre réservé ; une hausse promeut la liste d'attente
    public boolean changeCapacity(Long classId, int capacity) {
        FitnessClass fc = classes.lock(classId);
        if (fc == null || capacity < 1 || capacity > 100) return false;
        long confirmed = bookings.countConfirmed(classId);
        if (capacity < confirmed) return false;
        fc.setCapacity(capacity);

        while (fc.getStartsAt().isAfter(now()) && confirmed < capacity) {
            WaitlistEntry next = waitlist.first(classId).orElse(null);
            if (next == null) break;
            User member = next.getMember();
            bookings.find(member.getId(), classId).ifPresentOrElse(
                    Booking::confirm,
                    () -> bookings.save(new Booking(member, fc)));
            waitlist.delete(next);
            confirmed++;
        }
        return true;
    }

    public boolean delete(Long classId) {
        FitnessClass fc = classes.lock(classId);
        if (fc == null || admin.hasHistory(classId)) return false;
        admin.delete(fc);
        return true;
    }

    private LocalDateTime now() {
        return LocalDateTime.now(ZoneId.of("Africa/Tunis"));
    }
}