package tn.fitness.fitnessbooking.api;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import tn.fitness.fitnessbooking.security.UserSession;
import tn.fitness.fitnessbooking.service.*;

@Path("/classes")
@RequestScoped
@Produces(MediaType.APPLICATION_JSON)
public class ClassResource {
    @Inject private ClassService classes;
    @Inject private BookingService bookings;
    @Inject private RosterService rosters;
    @Inject private ApiSecurity security;
    @Inject private UserSession session;

    public record ClassDto(Long id, String title, String startsAt, String room,
                           String instructor, int capacity) {}

    @GET
    public List<ClassDto> list(@QueryParam("date") String date) {
        security.user();
        LocalDate day;
        try {
            day = date == null ? null : LocalDate.parse(date);
        } catch (DateTimeParseException e) {
            throw new WebApplicationException(400);
        }
        return classes.upcoming().stream()
                .filter(c -> day == null || c.getStartsAt().toLocalDate().equals(day))
                .map(c -> new ClassDto(c.getId(), c.getTitle(), c.getStartsAt().toString(),
                        c.getRoom().getName(), c.getInstructor().getUser().getFullName(),
                        c.getCapacity()))
                .toList();
    }

    @POST
    @Path("/{id}/bookings")
    public Response book(@PathParam("id") Long id,
                         @HeaderParam("X-CSRF-Token") String csrf) {
        Long me = security.member(csrf);
        requireClass(id);
        return Response.status(bookings.book(me, id) ? 201 : 409).build();
    }

    @POST
    @Path("/{id}/waitlist")
    public Response join(@PathParam("id") Long id,
                         @HeaderParam("X-CSRF-Token") String csrf) {
        Long me = security.member(csrf);
        requireClass(id);
        return Response.status(bookings.join(me, id) ? 201 : 409).build();
    }

    @GET
    @Path("/{id}/roster")
    public List<String> roster(@PathParam("id") Long id) {
        Long me = security.user();
        requireClass(id);
        if (!rosters.canSee(id, me, session.getRole())) {
            throw new WebApplicationException(403);
        }
        return rosters.roster(id);
    }

    private void requireClass(Long id) {
        if (!rosters.classExists(id)) throw new WebApplicationException(404);
    }
}