package com.stockflow.stockflow.controller;

import com.stockflow.stockflow.dto.ApiResponse;
import com.stockflow.stockflow.dto.InventoryRequest;
import com.stockflow.stockflow.dto.InventoryResponse;
import com.stockflow.stockflow.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    @PostMapping
    public ResponseEntity<ApiResponse<InventoryResponse>> createInventory(@Valid @RequestBody InventoryRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true,"Inventory record created",inventoryService.createInventory(request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<InventoryResponse>>> getStockByProductId(@RequestParam Long productId){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"Stock found",inventoryService.getStockByProduct(productId)));
    }
}
