package com._RESTful_APIs.dto;

public record ProductResponse(
        Long id,
        String name,
        Double price,
        String description
) {
}
