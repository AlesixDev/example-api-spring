package dev.alesixdev.example_api_spring.controller;

import dev.alesixdev.example_api_spring.dto.HealthCheckResponse;
import dev.alesixdev.example_api_spring.service.HealthCheckService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/healthcheck")
@RequiredArgsConstructor
@Slf4j
public class HealthCheckController {

    private final HealthCheckService service;

    @GetMapping
    public ResponseEntity<HealthCheckResponse> healthCheck() {
        log.info("GET /healthcheck - Performing health check");
        HealthCheckResponse response = service.checkHealth();

        HttpStatus status = "UP".equals(response.getStatus())
            ? HttpStatus.OK
            : HttpStatus.SERVICE_UNAVAILABLE;

        return ResponseEntity.status(status).body(response);
    }
}
