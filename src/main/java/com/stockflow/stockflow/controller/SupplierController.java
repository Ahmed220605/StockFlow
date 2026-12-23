package com.stockflow.stockflow.controller;

import com.stockflow.stockflow.dto.ApiResponse;
import com.stockflow.stockflow.dto.SupplierRequest;
import com.stockflow.stockflow.dto.SupplierResponse;
import com.stockflow.stockflow.service.SupplierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {
    private final SupplierService supplierService;

    @PostMapping
    public ResponseEntity<ApiResponse<SupplierResponse>> createSupplier(@Valid @RequestBody SupplierRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(
                true,
                "Supplier created",
                supplierService.createSupplier(request)
        ));
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<SupplierResponse>>> getAllSuppliers(){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(
                true,
                "Suppliers found",
                supplierService.getAllSuppliers()
        ));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SupplierResponse>> getSupplierById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(
                true,
                "Supplier found",
                supplierService.getSupplierById(id)
        ));
    }
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<SupplierResponse>>> searchSuppliers(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(
                true,
                "Suppliers found",
                supplierService.searchSuppliers(name)
        ));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SupplierResponse>> updateSupplier(@PathVariable Long id,@Valid @RequestBody SupplierRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(
                true,
                "Supplier updated",
                supplierService.updateSupplier(id,request)
        ));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSupplier(@PathVariable Long id){
        supplierService.deleteSupplier(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
