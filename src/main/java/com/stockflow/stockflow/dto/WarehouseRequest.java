package com.stockflow.stockflow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class WarehouseRequest {
    @Size(max = 100,message = "Warehouse name must be at most 100 characters")
    @NotBlank(message = "Warehouse name is required")
    private String name;
    @Size(max = 255,message = "Warehouse location must be at most 255 characters")
    @NotBlank(message = "Warehouse location is required")
    private String location;
}
