package com.bookstore.resources;

import com.bookstore.models.CartItem;
import com.bookstore.models.Order;
import com.bookstore.exceptions.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.*;

@Path("/customers/{customerId}/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderResource {

    // In-memory storage: customerId -> List of Orders
    private static Map<Integer, List<Order>> orderData = new HashMap<>();
    private static int orderIdCounter = 1;

    // POST: Place an order from cart
    @POST
    public Response placeOrder(@PathParam("customerId") int customerId) {
        CartResource cartResource = new CartResource();
        List<CartItem> cart = cartResource.getCartForOrder(customerId);

        if (cart.isEmpty()) {
            throw new CartNotFoundException("Cart is empty. Cannot place order.");
        }

        Order order = new Order(orderIdCounter++, customerId, new ArrayList<>(cart), new Date());
        orderData.computeIfAbsent(customerId, k -> new ArrayList<>()).add(order);

        cart.clear();  // Empty the cart after order placement
        return Response.status(Response.Status.CREATED).entity(order).build();
    }

    // GET: Get all orders for a customer
    @GET
    public Response getOrders(@PathParam("customerId") int customerId) {
        validateCustomerExists(customerId);
        List<Order> orders = orderData.getOrDefault(customerId, new ArrayList<>());
        return Response.ok(orders).build();
    }

    // GET: Get specific order by ID
    @GET
    @Path("/{orderId}")
    public Response getOrderById(@PathParam("customerId") int customerId,
                                 @PathParam("orderId") int orderId) {
        validateCustomerExists(customerId);
        List<Order> orders = orderData.get(customerId);
        if (orders == null) {
            throw new NotFoundException("No orders found for customer ID " + customerId);
        }

        return orders.stream()
                .filter(order -> order.getId() == orderId)
                .findFirst()
                .map(order -> Response.ok(order).build())
                .orElseThrow(() -> new NotFoundException("Order with ID " + orderId + " not found."));
    }

    // --- Helper Method ---
    private void validateCustomerExists(int customerId) {
        if (CustomerResource.getCustomerById(customerId) == null) {
            throw new CustomerNotFoundException("Customer with ID " + customerId + " does not exist.");
        }
    }
}
