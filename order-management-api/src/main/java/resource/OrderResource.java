package resource;

import domain.*;
import service.*;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.net.URI;
import java.util.List;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderResource {

    @Inject
    private OrderServiceBean orderService;

    @GET
    public List<Order> listAll() {
        return orderService.listAll();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        Order order = orderService.findById(id);
        if (order == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(order).build();
    }

    @POST
    public Response create(Order order) {
        Order created = orderService.createOrder(order);
        return Response
                .created(URI.create("/api/orders/" + created.getId()))
                .entity(created)
                .build();
    }

    @PUT
    @Path("/{id}/status")
    public Response changeStatus(@PathParam("id") Long id,
                                 @QueryParam("status") String status) {
        OrderStatus newStatus = OrderStatus.valueOf(status);
        Order updated = orderService.changeStatus(id, newStatus);
        return Response.ok(updated).build();
    }
}

