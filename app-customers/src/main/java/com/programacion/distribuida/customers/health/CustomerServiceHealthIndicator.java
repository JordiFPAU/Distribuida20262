package com.programacion.distribuida.customers.health;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;

public class CustomerServiceHealthIndicator implements HealthIndicator  {
    @Override
    public Health health() {
        boolean disponible = true;

        if (disponible) {
            return Health.up()
                    .withDetail("service", "app-customers")
                    .build();
        }

        return Health.down()
                .withDetail("service", "app-customers")
                .withDetail("razon", "no disponible")
                .build();
    }
}
