package com.programacion.distribuida.books.clients;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/ping")
@RegisterRestClient(baseUri = "stork://authors-api")
public interface AuthorPingClient {

    @GET
    String ping();
}