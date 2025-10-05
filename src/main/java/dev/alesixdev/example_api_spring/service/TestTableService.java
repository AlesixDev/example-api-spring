package dev.alesixdev.example_api_spring.service;

import dev.alesixdev.example_api_spring.dto.TestTableListResponse;
import dev.alesixdev.example_api_spring.dto.TestTableRequest;
import dev.alesixdev.example_api_spring.dto.TestTableResponse;
import dev.alesixdev.example_api_spring.entity.TestTable;
import dev.alesixdev.example_api_spring.repository.TestTableRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TestTableService {

    private final TestTableRepository repository;

    @Transactional
    @CacheEvict(value = "testTableList", allEntries = true)
    public TestTableResponse createRecord(TestTableRequest request) {
        log.info("Creating new record with name: {}", request.getName());

        TestTable entity = new TestTable();
        entity.setName(request.getName());
        entity.setDescription(request.getDescription());

        TestTable saved = repository.save(entity);
        log.info("Record created with ID: {}", saved.getId());

        return mapToResponse(saved);
    }

    @Cacheable(value = "testTableList", key = "#sort + '_' + #direction")
    public TestTableListResponse getAllRecords(String sort, String direction) {
        log.info("Fetching all records sorted by {} {}", sort, direction);

        Sort.Direction sortDirection = "DESC".equalsIgnoreCase(direction)
            ? Sort.Direction.DESC
            : Sort.Direction.ASC;

        List<TestTable> records = repository.findAll(Sort.by(sortDirection, sort));

        List<TestTableResponse> responseList = records.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());

        log.info("Fetched {} records from database", responseList.size());

        return new TestTableListResponse(responseList, (long) responseList.size());
    }

    @Cacheable(value = "testTableById", key = "#id")
    public TestTableResponse getRecordById(Long id) {
        log.info("Fetching record with ID: {}", id);

        TestTable entity = repository.findById(id)
            .orElseThrow(() -> {
                log.error("Record with ID {} not found", id);
                return new RuntimeException("Registro con ID " + id + " no encontrado");
            });

        return mapToResponse(entity);
    }

    private TestTableResponse mapToResponse(TestTable entity) {
        return new TestTableResponse(
            entity.getId(),
            entity.getName(),
            entity.getDescription(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }
}
