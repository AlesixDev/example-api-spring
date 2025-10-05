package dev.alesixdev.example_api_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HealthCheckResponse {

    private String status;
    private LocalDateTime timestamp;
    private Map<String, ComponentHealth> components;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ComponentHealth {
        private String status;
        private Map<String, String> details;
        private String error;
    }
}
