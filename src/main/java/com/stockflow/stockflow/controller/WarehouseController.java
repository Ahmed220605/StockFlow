package com.stockflow.stockflow.controller;

import com.stockflow.stockflow.dto.ApiResponse;
import com.stockflow.stockflow.dto.WarehouseRequest;
import com.stockflow.stockflow.dto.WarehouseResponse;
import com.stockflow.stockflow.service.WarehouseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/warehouses")
public class WarehouseController {
    private final WarehouseService warehouseService;

    @PostMapping
    public ResponseEntity<ApiResponse<WarehouseResponse>> createWarehouse(@Valid @RequestBody WarehouseRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true,"Warehouse created",warehouseService.createWarehouse(request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<WarehouseResponse>>> getAllWarehouses(){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"Warehouses found",warehouseService.getAllWarehouse()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<WarehouseResponse>> getWarehouseById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"Warehouse found",warehouseService.getWarehouseById(id)));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<WarehouseResponse>> updateWarehouse(@PathVariable Long id,@Valid @RequestBody WarehouseRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"Warehouse updated",warehouseService.updateWarehouse(id,request)));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWarehouse(@PathVariable Long id){
        warehouseService.deleteWarehouse(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
