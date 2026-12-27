package tn.fitness.fitnessbooking.api;

import jakarta.json.bind.JsonbException;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class BadJsonMapper implements ExceptionMapper<ProcessingException> {

    @Override
    public Response toResponse(ProcessingException exception) {
        boolean badJson = exception.getCause() instanceof JsonbException;
        return Response.status(badJson ? 400 : 500)
                .type(MediaType.APPLICATION_JSON)
                .entity(badJson ? "{\"error\":\"Invalid JSON body\"}" : "{\"error\":\"Internal error\"}")
                .build();
    }
}