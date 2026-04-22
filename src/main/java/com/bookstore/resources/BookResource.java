package com.bookstore.resources;

import com.bookstore.models.Book;
import com.bookstore.exceptions.BookNotFoundException;
import com.bookstore.exceptions.InvalidInputException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BookResource {

    private static List<Book> bookList = new ArrayList<>();
    private static int bookIdCounter = 1;

    @POST
    public Response createBook(Book book) {
        int currentYear = java.time.Year.now().getValue();

        // Validate publication year
        if (book.getPublicationYear() > currentYear) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"Invalid Input\",\"message\":\"Publication year cannot be in the future.\"}")
                    .build();
        }

        // Validate authorId
        if (book.getAuthorId() <= 0) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\":\"Author Not Found\",\"message\":\"Author with ID " + book.getAuthorId() + " does not exist.\"}")
                    .build();
        }

        book.setId(bookIdCounter++);
        bookList.add(book);
        return Response.status(Response.Status.CREATED).entity(book).build();
    }


    // GET /books - Get all books
    @GET
    public List<Book> getAllBooks() {
        return bookList;
    }

    

    // PUT /books/{id} - Update book by ID
    @GET
    @Path("/{id}")
    public static Response getBookById(@PathParam("id") int id) {
        for (Book book : bookList) {
            if (book.getId() == id) {
                return Response.ok(book).build();
            }
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity("{\"error\":\"Book Not Found\",\"message\":\"Book with ID " + id + " does not exist.\"}")
                .type(MediaType.APPLICATION_JSON)
                .build();
    }

    @PUT
    @Path("/{id}")
    public Response updateBook(@PathParam("id") int id, Book updatedBook) {
        Book existingBook = findBookById(id);
        validateBookInput(updatedBook);
        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthorId(updatedBook.getAuthorId());
        existingBook.setIsbn(updatedBook.getIsbn());
        existingBook.setPublicationYear(updatedBook.getPublicationYear());
        existingBook.setPrice(updatedBook.getPrice());
        existingBook.setStock(updatedBook.getStock());
        return Response.ok(existingBook).build();
    }

    // DELETE /books/{id} - Delete book by ID
    @DELETE
    @Path("/{id}")
    public Response deleteBook(@PathParam("id") int id) {
        Book book = findBookById(id);
        bookList.remove(book);
        return Response.status(Response.Status.NO_CONTENT).build();
    }

    // Helper method to find book or throw exception
    private Book findBookById(int id) {
        return bookList.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException("Book with ID " + id + " does not exist."));
    }

    // Helper method for input validation
    private void validateBookInput(Book book) {
        if (book.getPublicationYear() > Year.now().getValue()) {
            throw new InvalidInputException("Publication year cannot be in the future.");
        }
        // Simulate author existence check
        if (book.getAuthorId() <= 0) {
            throw new BookNotFoundException("Author with ID " + book.getAuthorId() + " does not exist.");
        }
    }
    public static List<Book> getBookList() {
        return bookList;
    }
    public static Book getBookById1(int id) {
        return bookList.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
    }
 // Inside BookResource.java
    public static List<Book> bookList1 = new ArrayList<>();

    public static Book findBookByIdStatic(int id) {
        return bookList.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }



}
