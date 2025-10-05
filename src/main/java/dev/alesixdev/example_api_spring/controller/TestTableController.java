package dev.alesixdev.example_api_spring.controller;

import dev.alesixdev.example_api_spring.dto.TestTableListResponse;
import dev.alesixdev.example_api_spring.dto.TestTableRequest;
import dev.alesixdev.example_api_spring.dto.TestTableResponse;
import dev.alesixdev.example_api_spring.service.TestTableService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/data")
@RequiredArgsConstructor
@Slf4j
public class TestTableController {

    private final TestTableService service;

    @PostMapping
    public ResponseEntity<TestTableResponse> createRecord(@Valid @RequestBody TestTableRequest request) {
        log.info("POST /data - Creating new record");
        TestTableResponse response = service.createRecord(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<TestTableListResponse> getAllRecords(
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "ASC") String direction) {
        log.info("GET /data - Fetching all records");
        TestTableListResponse response = service.getAllRecords(sort, direction);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TestTableResponse> getRecordById(@PathVariable Long id) {
        log.info("GET /data/{} - Fetching record by ID", id);
        TestTableResponse response = service.getRecordById(id);
        return ResponseEntity.ok(response);
    }
}
