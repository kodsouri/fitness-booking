package tn.fitness.fitnessbooking.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;
import tn.fitness.fitnessbooking.model.*;
import tn.fitness.fitnessbooking.repository.RosterRepository;

@Stateless
public class RosterService {
    @Inject private RosterRepository repo;

    public boolean classExists(Long classId) { return repo.findClass(classId) != null; }

    public boolean ownsBooking(Long memberId, Long bookingId) {
        Booking b = repo.findBooking(bookingId);
        return b != null && b.getMember().getId().equals(memberId);
    }

    // admin : tous les cours ; coach : les siens seulement
    public boolean canSee(Long classId, Long userId, Role role) {
        if (role == Role.ADMIN) return true;
        return role == Role.INSTRUCTOR && repo.findClass(classId)
                .getInstructor().getUser().getId().equals(userId);
    }

    public List<String> roster(Long classId) { return repo.memberNames(classId); }
}
