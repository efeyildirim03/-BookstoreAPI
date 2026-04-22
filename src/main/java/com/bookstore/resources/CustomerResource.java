package com.bookstore.resources;

import com.bookstore.models.Customer;
import com.bookstore.exceptions.CustomerNotFoundException;
import com.bookstore.exceptions.InvalidInputException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerResource {

    private static List<Customer> customerList = new ArrayList<>();
    private static int customerIdCounter = 1;

    // POST /customers - Create Customer
    @POST
    public Response createCustomer(Customer customer) {
        validateCustomerInput(customer);
        customer.setId(customerIdCounter++);
        customerList.add(customer);
        return Response.status(Response.Status.CREATED).entity(customer).build();
    }

    // GET /customers - Get All Customers
    @GET
    public List<Customer> getAllCustomers() {
        return customerList;
    }

    // GET /customers/{id}
    @GET
    @Path("/{id}")
    public static Response getCustomerById(@PathParam("id") int id) {
        Customer customer = findCustomerById(id);
        return Response.ok(customer).build();
    }

    // PUT /customers/{id}
    @PUT
    @Path("/{id}")
    public Response updateCustomer(@PathParam("id") int id, Customer updatedCustomer) {
        Customer existingCustomer = findCustomerById(id);
        validateCustomerInput(updatedCustomer);
        existingCustomer.setName(updatedCustomer.getName());
        existingCustomer.setEmail(updatedCustomer.getEmail());
        existingCustomer.setPassword(updatedCustomer.getPassword());
        return Response.ok(existingCustomer).build();
    }

    // DELETE /customers/{id}
    @DELETE
    @Path("/{id}")
    public Response deleteCustomer(@PathParam("id") int id) {
        Customer customer = findCustomerById(id);
        customerList.remove(customer);
        return Response.status(Response.Status.NO_CONTENT).build();
    }

    // Helper Methods
    private static Customer findCustomerById(int id) {
        return customerList.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElseThrow(() -> new CustomerNotFoundException("Customer with ID " + id + " does not exist."));
    }

    private void validateCustomerInput(Customer customer) {
        if (customer.getName() == null || customer.getName().isEmpty()) {
            throw new InvalidInputException("Customer name cannot be empty.");
        }
        if (customer.getEmail() == null || !isValidEmail(customer.getEmail())) {
            throw new InvalidInputException("Invalid email format.");
        }
        if (customer.getPassword() == null || customer.getPassword().length() < 4) {
            throw new InvalidInputException("Password must be at least 4 characters long.");
        }
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.matches(emailRegex, email);
    }
    public static Customer getCustomerById1(int id) {
        return customerList.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }

}
