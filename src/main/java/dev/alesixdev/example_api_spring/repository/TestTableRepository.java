package dev.alesixdev.example_api_spring.repository;

import dev.alesixdev.example_api_spring.entity.TestTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestTableRepository extends JpaRepository<TestTable, Long> {
}
