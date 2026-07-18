package com.programacion.distribuida.books.health;

import io.agroal.api.AgroalDataSource;
import jakarta.inject.Inject;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;

@Readiness
public class BookDbHealthCheck implements HealthCheck {

    @Inject
    AgroalDataSource dataSource;

    @Override
    public HealthCheckResponse call() {
        try (var connection = dataSource.getConnection()) {
            boolean valid = connection.isValid(2);
            return HealthCheckResponse.named("book-database")
                    .status(valid)
                    .build();
        } catch (Exception e) {
            return HealthCheckResponse.named("book-database")
                    .down()
                    .withData("error", e.getMessage())
                    .build();
        }
    }
}