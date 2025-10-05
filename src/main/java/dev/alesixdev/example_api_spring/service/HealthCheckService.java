package dev.alesixdev.example_api_spring.service;

import dev.alesixdev.example_api_spring.dto.HealthCheckResponse;
import dev.alesixdev.example_api_spring.dto.HealthCheckResponse.ComponentHealth;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class HealthCheckService {

    private final DataSource dataSource;
    private final RedisConnectionFactory redisConnectionFactory;

    public HealthCheckResponse checkHealth() {
        log.info("Performing health check");

        Map<String, ComponentHealth> components = new HashMap<>();

        // Check PostgreSQL
        ComponentHealth dbHealth = checkDatabase();
        components.put("database", dbHealth);

        // Check Redis
        ComponentHealth redisHealth = checkRedis();
        components.put("redis", redisHealth);

        // Determine overall status
        String overallStatus = (dbHealth.getStatus().equals("UP") && redisHealth.getStatus().equals("UP"))
            ? "UP"
            : "DOWN";

        log.info("Health check completed. Overall status: {}", overallStatus);

        return new HealthCheckResponse(overallStatus, LocalDateTime.now(), components);
    }

    private ComponentHealth checkDatabase() {
        try {
            long startTime = System.currentTimeMillis();

            try (Connection connection = dataSource.getConnection();
                 Statement statement = connection.createStatement()) {
                statement.execute("SELECT 1");
            }

            long responseTime = System.currentTimeMillis() - startTime;

            Map<String, String> details = new HashMap<>();
            details.put("database", "PostgreSQL");
            details.put("validationQuery", "SELECT 1");
            details.put("responseTime", responseTime + "ms");

            return new ComponentHealth("UP", details, null);

        } catch (Exception e) {
            log.error("Database health check failed", e);
            return new ComponentHealth("DOWN", null, e.getMessage());
        }
    }

    private ComponentHealth checkRedis() {
        try {
            long startTime = System.currentTimeMillis();

            redisConnectionFactory.getConnection().ping();

            long responseTime = System.currentTimeMillis() - startTime;

            Map<String, String> details = new HashMap<>();
            details.put("responseTime", responseTime + "ms");

            return new ComponentHealth("UP", details, null);

        } catch (Exception e) {
            log.error("Redis health check failed", e);
            return new ComponentHealth("DOWN", null, e.getMessage());
        }
    }
}
