package at.htl.lending.boundary;

import at.htl.lending.model.Device;
import at.htl.lending.model.LendRequest;
import at.htl.lending.service.DeviceService;
import jakarta.ws.rs.core.Response;

import java.util.List;

// TODO (Aufgabe 4): @Path("/devices"), @Produces + @Consumes(MediaType.APPLICATION_JSON),
// privates Feld DeviceService + Konstruktor-Injection
public class DeviceResource {

    // TODO: @GET, Parameter mit @QueryParam("type")
    public List<Device> list(String type) {
        throw new UnsupportedOperationException("TODO: service.list(...)");
    }

    // TODO: @GET @Path("/{id}"), Parameter mit @PathParam("id")
    public Device get(long id) {
        throw new UnsupportedOperationException("TODO: service.get(...)");
    }

    // TODO: @POST, @Valid am Body!
    // Antwort: 201 + Location-Header "/devices/{id}" + gespeichertes Device als Body
    // -> Response.created(URI.create(...)).entity(...).build()
    public Response create(Device device) {
        throw new UnsupportedOperationException("TODO: service.create(...)");
    }

    // TODO: @POST @Path("/{id}/lend"), @PathParam("id"), @Valid am Body!
    public Device lend(long id, LendRequest request) {
        throw new UnsupportedOperationException("TODO: service.lend(...)");
    }
}