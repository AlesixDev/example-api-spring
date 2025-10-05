package dev.alesixdev.example_api_spring.service;

import dev.alesixdev.example_api_spring.entity.ApiKey;
import dev.alesixdev.example_api_spring.repository.ApiKeyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ApiKeyService {

    private final ApiKeyRepository repository;

    public boolean isValidApiKey(String keyValue) {
        return repository.findByKeyValueAndIsActive(keyValue, true).isPresent();
    }

    public ApiKey createApiKey(String keyValue) {
        log.info("Creating new API key");

        ApiKey apiKey = new ApiKey();
        apiKey.setKeyValue(keyValue);
        apiKey.setIsActive(true);

        ApiKey saved = repository.save(apiKey);
        log.info("API key created successfully with ID: {}", saved.getId());

        return saved;
    }

    public boolean hasActiveApiKey() {
        return repository.findFirstByIsActive(true).isPresent();
    }
}
