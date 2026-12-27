package tn.fitness.fitnessbooking.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.time.*;
import java.util.*;
import tn.fitness.fitnessbooking.model.*;
import tn.fitness.fitnessbooking.repository.*;

@Stateless
public class BookingService {
    @Inject private BookingRepository bookings;
    @Inject private WaitlistRepository waitlist;
    @Inject private FitnessClassRepository classes;
    @Inject private UserRepository users;

    public boolean book(Long memberId, Long classId) {
        FitnessClass fc = classes.lock(classId);
        if (!isOpen(fc) || isBooked(memberId, classId)
                || bookings.countConfirmed(classId) >= fc.getCapacity()) {
            return false;
        }
        confirm(users.findById(memberId), fc);
        return true;
    }

    public boolean join(Long memberId, Long classId) {
        FitnessClass fc = classes.lock(classId);
        if (!isOpen(fc) || isBooked(memberId, classId)
                || bookings.countConfirmed(classId) < fc.getCapacity()
                || waitlist.find(memberId, classId).isPresent()) {
            return false;
        }
        waitlist.save(new WaitlistEntry(users.findById(memberId), fc));
        return true;
    }

    public boolean leave(Long memberId, Long classId) {
        classes.lock(classId);
        Optional<WaitlistEntry> entry = waitlist.find(memberId, classId);
        entry.ifPresent(waitlist::delete);
        return entry.isPresent();
    }

    public boolean cancel(Long memberId, Long bookingId) {
        Long classId = bookings.classIdOf(bookingId).orElse(null);
        if (classId == null) return false;

        FitnessClass fc = classes.lock(classId);
        Booking booking = bookings.findById(bookingId);
        if (!isOpen(fc) || !booking.getMember().getId().equals(memberId)
                || booking.getStatus() != BookingStatus.CONFIRMED) {
            return false;
        }
        booking.cancel();

        waitlist.first(classId).ifPresent(next -> {
            confirm(next.getMember(), fc);
            waitlist.delete(next);
        });
        return true;
    }

    public Map<Long, Long> myBookings(Long memberId) {
        Map<Long, Long> result = new HashMap<>();
        for (Booking b : bookings.confirmedOf(memberId)) {
            result.put(b.getFitnessClass().getId(), b.getId());
        }
        return result;
    }

    public Map<Long, Long> myPositions(Long memberId) {
        Map<Long, Long> result = new HashMap<>();
        for (WaitlistEntry e : waitlist.ofMember(memberId)) {
            result.put(e.getFitnessClass().getId(), waitlist.position(e));
        }
        return result;
    }

    public Map<Long, Long> freePlaces(List<FitnessClass> list) {
        Map<Long, Long> result = new HashMap<>();
        for (FitnessClass fc : list) {
            result.put(fc.getId(), fc.getCapacity() - bookings.countConfirmed(fc.getId()));
        }
        return result;
    }

    private boolean isOpen(FitnessClass fc) {
        return fc != null && fc.getStartsAt()
                .isAfter(LocalDateTime.now(ZoneId.of("Africa/Tunis")));
    }

    private boolean isBooked(Long memberId, Long classId) {
        return bookings.find(memberId, classId)
                .map(b -> b.getStatus() == BookingStatus.CONFIRMED)
                .orElse(false);
    }

    private void confirm(User member, FitnessClass fc) {
        bookings.find(member.getId(), fc.getId()).ifPresentOrElse(
                Booking::confirm,
                () -> bookings.save(new Booking(member, fc)));
    }
}
