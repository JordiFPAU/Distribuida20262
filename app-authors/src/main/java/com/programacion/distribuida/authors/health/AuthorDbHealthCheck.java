package com.programacion.distribuida.authors.health;

import io.agroal.api.AgroalDataSource;
import jakarta.inject.Inject;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;

@Readiness
public class AuthorDbHealthCheck implements HealthCheck {

    @Inject
    AgroalDataSource dataSource;

    @Override
    public HealthCheckResponse call() {
        try (var connection = dataSource.getConnection()) {
            boolean valid = connection.isValid(2);
            return HealthCheckResponse.named("author-database")
                    .status(valid)
                    .build();
        } catch (Exception e) {
            return HealthCheckResponse.named("author-database")
                    .down()
                    .withData("error", e.getMessage())
                    .build();
        }
    }
}