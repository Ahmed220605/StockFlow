package com.stockflow.stockflow.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@NoArgsConstructor
@Getter
@Setter
public class ProductRequest {
    @Size(max = 150, message = "Product name must be at most 150 characters")
    @NotBlank(message = "Product name is required")
    private String name;
    @Size(max = 50, message = "Product sku must be at most 50 characters")
    @NotBlank(message = "Product sku is required")
    private String sku;
    @Size(max = 255, message = "Product description must be at most 255 characters")
    private String description;
    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than 0")
    @Digits(integer = 8, fraction = 2, message = "Price can have at most 8 digits and 2 decimal places")
    private BigDecimal price;

    @NotNull(message = "Category id is required")
    @Positive(message = "Category id must be positive")
    private Long categoryId;
}
