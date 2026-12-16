package com.stockflow.stockflow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class CategoryRequest {
    @Size(max = 100, message = "Category name must be at most 100 characters")
    @NotBlank(message = "Category name is required")
    private String name;
    @Size(max = 255, message = "Category description must be at most 255 characters")
    private String description;
}
