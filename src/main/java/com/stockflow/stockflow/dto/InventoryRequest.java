package com.stockflow.stockflow.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class InventoryRequest {
    @NotNull(message = "Product id is required")
    @Positive(message = "Product id should be positive")
    private Long productId;
    @NotNull(message = "Warehouse id is required")
    @Positive(message = "Warehouse id should be positive")
    private Long warehouseId;
    @NotNull(message = "Quantity is required")
    @PositiveOrZero(message = "Quantity should be positive or zero")
    private Integer quantity;
}
