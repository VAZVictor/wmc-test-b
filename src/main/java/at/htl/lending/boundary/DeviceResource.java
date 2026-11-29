package at.htl.lending.boundary;

import at.htl.lending.model.Device;
import at.htl.lending.model.LendRequest;
import at.htl.lending.service.DeviceService;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;

// TODO (Aufgabe 4): @Path("/devices"), @Produces + @Consumes(MediaType.APPLICATION_JSON),
// privates Feld DeviceService + Konstruktor-Injection
@Path("/devices")
@Consumes
@Produces
public class DeviceResource {

    private final DeviceService service;

    public DeviceResource(DeviceService service) {
        this.service = service;
    }

    // TODO: @GET, Parameter mit @QueryParam("type")
    @GET
    public List<Device> list(@QueryParam("type") String type) {
        return service.list(type);
    }

    // TODO: @GET @Path("/{id}"), Parameter mit @PathParam("id")
    @GET
    @Path("/{id}")
    public Device get(@PathParam("id") long id) {
        return service.get(id);
    }

    // TODO: @POST, @Valid am Body!
    // Antwort: 201 + Location-Header "/devices/{id}" + gespeichertes Device als Body
    // -> Response.created(URI.create(...)).entity(...).build()
    @POST
    public Response create(@Valid Device device) {
        Device create = service.create(device);

        return Response.created(URI.create("/devices/" + create.id()))
                .entity(create)
                .build();
    }

    // TODO: @POST @Path("/{id}/lend"), @PathParam("id"), @Valid am Body!
    @POST
    @Path("/{id}/lend")
    public Device lend(@PathParam("id") long id, @Valid LendRequest request) {
        return service.lend(id, request.pupil());
    }
}