package com.bookstore.resources;

import com.bookstore.models.Author;
import com.bookstore.models.Book;
import com.bookstore.exceptions.AuthorNotFoundException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Path("/authors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthorResource {

    private static List<Author> authorList = new ArrayList<>();
    private static int authorIdCounter = 1;

    private static List<Book> bookList = BookResource.getBookList();  // Access book list for /authors/{id}/books

    // POST /authors - Create new author
    @POST
    public Response createAuthor(Author author) {
        author.setId(authorIdCounter++);
        authorList.add(author);
        return Response.status(Response.Status.CREATED).entity(author).build();
    }

    // GET /authors - Retrieve all authors
    @GET
    public List<Author> getAllAuthors() {
        return authorList;
    }

    // GET /authors/{id} - Retrieve author by ID
    @GET
    @Path("/{id}")
    public Response getAuthorById(@PathParam("id") int id) {
        Author author = findAuthorById(id);
        return Response.ok(author).build();
    }

    // PUT /authors/{id} - Update author
    @PUT
    @Path("/{id}")
    public Response updateAuthor(@PathParam("id") int id, Author updatedAuthor) {
        Author author = findAuthorById(id);
        author.setName(updatedAuthor.getName());
        author.setBiography(updatedAuthor.getBiography());
        return Response.ok(author).build();
    }

    // DELETE /authors/{id} - Delete author
    @DELETE
    @Path("/{id}")
    public Response deleteAuthor(@PathParam("id") int id) {
        Author author = findAuthorById(id);
        authorList.remove(author);
        return Response.status(Response.Status.NO_CONTENT).build();
    }

    // GET /authors/{id}/books - Get books by author
    @GET
    @Path("/{id}/books")
    public Response getBooksByAuthor(@PathParam("id") int id) {
        findAuthorById(id);  // Check if author exists
        List<Book> booksByAuthor = bookList.stream()
                .filter(book -> book.getAuthorId() == id)
                .collect(Collectors.toList());
        return Response.ok(booksByAuthor).build();
    }

    // Helper method
    private Author findAuthorById(int id) {
        return authorList.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElseThrow(() -> new AuthorNotFoundException("Author with ID " + id + " does not exist."));
    }
}
