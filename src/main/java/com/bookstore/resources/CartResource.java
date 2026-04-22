package com.bookstore.resources;

import com.bookstore.models.Book;
import com.bookstore.models.CartItem;
import com.bookstore.exceptions.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.*;

@Path("/customers/{customerId}/cart")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CartResource {

    // In-memory storage: customerId -> List of CartItems
    //private Map<Integer, List<CartItem>> cartData = new HashMap<>();
    private static Map<Integer, List<CartItem>> cartData = new HashMap<>();

    // POST: Add item to cart
    @POST
    @Path("/items")
    public Response addItemToCart(@PathParam("customerId") int customerId, CartItem item) {
        validateCustomerExists(customerId);
        Book book = getValidatedBook(item.getBookId());

        if (item.getQuantity() > book.getStock()) {
            throw new OutOfStockException("Only " + book.getStock() + " items available in stock for Book ID " + book.getId());
        }

        List<CartItem> cart = cartData.getOrDefault(customerId, new ArrayList<>());
        cart.add(item);
        cartData.put(customerId, cart);

        return Response.status(Response.Status.CREATED).entity(item).build();
    }

    // GET: View cart
    @GET
    public Response viewCart(@PathParam("customerId") int customerId) {
        validateCustomerExists(customerId);
        List<CartItem> cart = cartData.getOrDefault(customerId, new ArrayList<>());
        return Response.ok(cart).build();
    }

    // PUT: Update quantity
    @PUT
    @Path("/items/{bookId}")
    public Response updateCartItem(@PathParam("customerId") int customerId,
                                   @PathParam("bookId") int bookId,
                                   CartItem updatedItem) {
        validateCustomerExists(customerId);
        Book book = getValidatedBook(bookId);

        if (updatedItem.getQuantity() > book.getStock()) {
            throw new OutOfStockException("Only " + book.getStock() + " items available in stock for Book ID " + book.getId());
        }

        List<CartItem> cart = cartData.get(customerId);
        if (cart == null) throw new CartNotFoundException("Cart is empty for customer ID " + customerId);

        for (CartItem item : cart) {
            if (item.getBookId() == bookId) {
                item.setQuantity(updatedItem.getQuantity());
                return Response.ok(item).build();
            }
        }
        throw new BookNotFoundException("Book with ID " + bookId + " not found in cart.");
    }

    // DELETE: Remove item
    @DELETE
    @Path("/items/{bookId}")
    public Response removeCartItem(@PathParam("customerId") int customerId,
                                   @PathParam("bookId") int bookId) {
        validateCustomerExists(customerId);
        getValidatedBook(bookId);

        List<CartItem> cart = cartData.get(customerId);
        if (cart == null) throw new CartNotFoundException("Cart is empty for customer ID " + customerId);

        boolean removed = cart.removeIf(item -> item.getBookId() == bookId);
        if (!removed) {
            throw new BookNotFoundException("Book with ID " + bookId + " not found in cart.");
        }
        return Response.status(Response.Status.NO_CONTENT).build();
    }

    // -------- Helper Methods --------
    private void validateCustomerExists(int customerId) {
        if (CustomerResource.getCustomerById(customerId) == null) {
            throw new CustomerNotFoundException("Customer with ID " + customerId + " does not exist.");
        }
    }

    private Book getValidatedBook(int bookId) {
        Book book = BookResource.findBookByIdStatic(bookId);
        if (book == null) {
            throw new BookNotFoundException("Book with ID " + bookId + " does not exist.");
        }
        return book;
    }
    public List<CartItem> getCartForOrder(int customerId) {
        validateCustomerExists(customerId);
        return cartData.getOrDefault(customerId, new ArrayList<>());
    }
}
