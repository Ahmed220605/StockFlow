package com.stockflow.stockflow.controller;

import com.stockflow.stockflow.dto.ApiResponse;
import com.stockflow.stockflow.dto.ProductRequest;
import com.stockflow.stockflow.dto.ProductResponse;
import com.stockflow.stockflow.dto.SupplierResponse;
import com.stockflow.stockflow.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(@Valid @RequestBody ProductRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true,"Product created",productService.createProduct(request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getAllProducts(){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"Products found",productService.getAllProducts()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> findProductById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"Product found",productService.getProductById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProduct(@PathVariable Long id,@Valid @RequestBody ProductRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"Product updated",productService.updateProduct(id,request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping("/{productId}/suppliers/{supplierId}")
    public ResponseEntity<ApiResponse<List<SupplierResponse>>> addSupplier(@PathVariable Long productId,@PathVariable Long supplierId){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"Supplier added to product",productService.addSupplier(productId,supplierId)));
    }
    @GetMapping("/{productId}/suppliers")
    public ResponseEntity<ApiResponse<List<SupplierResponse>>> getProductSuppliers(@PathVariable Long productId){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"Suppliers found",productService.getSuppliers(productId)));
    }
}
