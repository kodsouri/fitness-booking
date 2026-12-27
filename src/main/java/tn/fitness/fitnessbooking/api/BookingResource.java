package tn.fitness.fitnessbooking.api;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import tn.fitness.fitnessbooking.service.*;

@Path("/bookings")
@RequestScoped
public class BookingResource {
    @Inject private BookingService bookings;
    @Inject private RosterService rosters;
    @Inject private ApiSecurity security;

    @DELETE
    @Path("/{id}")
    public Response cancel(@PathParam("id") Long id,
                           @HeaderParam("X-CSRF-Token") String csrf) {
        Long me = security.member(csrf);
        if (!rosters.ownsBooking(me, id)) return Response.status(404).build();
        return Response.status(bookings.cancel(me, id) ? 204 : 409).build();
    }
}