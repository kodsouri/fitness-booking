package tn.fitness.fitnessbooking.api;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import jakarta.ws.rs.WebApplicationException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.fitness.fitnessbooking.security.UserSession;
import tn.fitness.fitnessbooking.service.*;

@ExtendWith(MockitoExtension.class)
class ClassResourceTest {
    @Mock ClassService classes;
    @Mock BookingService bookings;
    @Mock RosterService rosters;
    @Mock ApiSecurity security;
    @Mock UserSession session;
    @InjectMocks ClassResource resource;

    @Test
    void bookingReturns201ThenConflict409() {
        when(security.member("t")).thenReturn(7L);
        when(rosters.classExists(1L)).thenReturn(true);
        when(bookings.book(7L, 1L)).thenReturn(true, false);

        assertEquals(201, resource.book(1L, "t").getStatus());
        assertEquals(409, resource.book(1L, "t").getStatus());
    }

    @Test
    void unknownClassReturns404() {
        when(security.member("t")).thenReturn(7L);
        when(rosters.classExists(99L)).thenReturn(false);

        WebApplicationException e = assertThrows(WebApplicationException.class,
                () -> resource.book(99L, "t"));
        assertEquals(404, e.getResponse().getStatus());
    }

    @Test
    void invalidDateReturns400() {
        WebApplicationException e = assertThrows(WebApplicationException.class,
                () -> resource.list("abc"));
        assertEquals(400, e.getResponse().getStatus());
    }
}
