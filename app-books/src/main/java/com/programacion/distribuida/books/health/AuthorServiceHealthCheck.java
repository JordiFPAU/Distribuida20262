package com.programacion.distribuida.books.health;

import com.programacion.distribuida.books.clients.AuthorPingClient;
import jakarta.inject.Inject;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Readiness
public class AuthorServiceHealthCheck implements HealthCheck {

    @Inject
    @RestClient
    AuthorPingClient authorPingClient;

    @Override
    public HealthCheckResponse call() {
        try {
            String response = authorPingClient.ping();
            return HealthCheckResponse.named("author-service")
                    .status("pong".equals(response))
                    .build();
        } catch (Exception e) {
            return HealthCheckResponse.named("author-service")
                    .down()
                    .withData("error", e.getMessage())
                    .build();
        }
    }
}