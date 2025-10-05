package dev.alesixdev.example_api_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestTableListResponse {

    private List<TestTableResponse> data;
    private Long total;
}
