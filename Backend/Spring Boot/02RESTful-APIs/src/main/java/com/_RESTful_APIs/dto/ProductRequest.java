package com._RESTful_APIs.dto;

import com._RESTful_APIs.validation.NoTestWord;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProductRequest(
        @NotBlank(message = "Product name is required")
        @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
        @NoTestWord //custom validation annotation
        String name,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be greater than zero")
        Double price,

        @Size(max = 200, message = "Description cannot exceed 200 characters")
        String description
) {
}
