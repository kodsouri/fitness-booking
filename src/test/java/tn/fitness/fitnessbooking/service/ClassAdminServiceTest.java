package tn.fitness.fitnessbooking.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.fitness.fitnessbooking.model.*;
import tn.fitness.fitnessbooking.repository.*;

@ExtendWith(MockitoExtension.class)
class ClassAdminServiceTest {
    @Mock AdminRepository admin;
    @Mock FitnessClassRepository classes;
    @Mock RoomRepository rooms;
    @Mock BookingRepository bookings;
    @Mock WaitlistRepository waitlist;
    @InjectMocks ClassAdminService service;

    private FitnessClass yoga(int capacity) {
        return new FitnessClass("Yoga", LocalDateTime.now().plusDays(2), 60,
                capacity, null, null);
    }

    @Test
    void capacityCannotGoBelowBookings() {
        FitnessClass fc = yoga(5);
        when(classes.lock(1L)).thenReturn(fc);
        when(bookings.countConfirmed(1L)).thenReturn(3L);

        assertFalse(service.changeCapacity(1L, 2));
        assertEquals(5, fc.getCapacity());
    }

    @Test
    void raisingCapacityPromotesWaitingMember() {
        FitnessClass fc = yoga(1);
        WaitlistEntry entry = new WaitlistEntry(mock(User.class), fc);
        when(classes.lock(1L)).thenReturn(fc);
        when(bookings.countConfirmed(1L)).thenReturn(1L);
        when(waitlist.first(1L)).thenReturn(Optional.of(entry));

        assertTrue(service.changeCapacity(1L, 2));
        verify(bookings).save(any(Booking.class));
        verify(waitlist).delete(entry);
    }

    @Test
    void classWithHistoryIsNotDeleted() {
        when(classes.lock(1L)).thenReturn(yoga(5));
        when(admin.hasHistory(1L)).thenReturn(true);

        assertFalse(service.delete(1L));
        verify(admin, never()).delete(any());
    }
}
