package com.bookstore.exceptions;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.HashMap;
import java.util.Map;

@Provider
public class GenericExceptionMapper implements ExceptionMapper<RuntimeException> {

	@Override
	public Response toResponse(RuntimeException exception) {
	    Map<String, String> errorResponse = new HashMap<>();

	    if (exception instanceof BookNotFoundException) {
	        errorResponse.put("error", "Book Not Found");
	        errorResponse.put("message", exception.getMessage());
	        return Response.status(Response.Status.NOT_FOUND).entity(errorResponse).build();
	    } else if (exception instanceof AuthorNotFoundException) {
	        errorResponse.put("error", "Author Not Found");
	        errorResponse.put("message", exception.getMessage());
	        return Response.status(Response.Status.NOT_FOUND).entity(errorResponse).build();
	    } else if (exception instanceof CustomerNotFoundException) {
	        errorResponse.put("error", "Customer Not Found");
	        errorResponse.put("message", exception.getMessage());
	        return Response.status(Response.Status.NOT_FOUND).entity(errorResponse).build();
	    } else if (exception instanceof CartNotFoundException) {
	        errorResponse.put("error", "Cart Not Found");
	        errorResponse.put("message", exception.getMessage());
	        return Response.status(Response.Status.NOT_FOUND).entity(errorResponse).build();
	    } else if (exception instanceof OutOfStockException) {
	        errorResponse.put("error", "Out of Stock");
	        errorResponse.put("message", exception.getMessage());
	        return Response.status(Response.Status.BAD_REQUEST).entity(errorResponse).build();
	    } else if (exception instanceof InvalidInputException) {
	        errorResponse.put("error", "Invalid Input");
	        errorResponse.put("message", exception.getMessage());
	        return Response.status(Response.Status.BAD_REQUEST).entity(errorResponse).build();
	    } else {
	        errorResponse.put("error", "Internal Server Error");
	        errorResponse.put("message", exception.getMessage());
	        return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(errorResponse).build();
	    }
	}

}
