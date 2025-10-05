package dev.alesixdev.example_api_spring;

import dev.alesixdev.example_api_spring.service.ApiKeyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import java.util.UUID;

@SpringBootApplication
@RequiredArgsConstructor
@Slf4j
public class ExampleApiSpringApplication {

	private final ApiKeyService apiKeyService;

	public static void main(String[] args) {
		SpringApplication.run(ExampleApiSpringApplication.class, args);
	}

	@EventListener(ApplicationReadyEvent.class)
	public void onApplicationReady() {
		log.info("Application started successfully");

		// Check if API key already exists
		if (!apiKeyService.hasActiveApiKey()) {
			String apiKey = UUID.randomUUID().toString();
			apiKeyService.createApiKey(apiKey);
			log.info("=".repeat(80));
			log.info("NEW API KEY GENERATED: {}", apiKey);
			log.info("Please save this API key. Use it in the X-API-Key header for all requests.");
			log.info("=".repeat(80));
		} else {
			log.info("Application is using an existing API key from the database");
		}
	}

}
