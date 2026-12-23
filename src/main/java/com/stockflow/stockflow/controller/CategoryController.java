package com.stockflow.stockflow.controller;

import com.stockflow.stockflow.dto.ApiResponse;
import com.stockflow.stockflow.dto.CategoryRequest;
import com.stockflow.stockflow.dto.CategoryResponse;
import com.stockflow.stockflow.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private final CategoryService categoryService;


    @PostMapping
    public ResponseEntity<ApiResponse<CategoryResponse>> createCategory(@Valid @RequestBody CategoryRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true,"Category created",categoryService.createCategory(request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getAllCategories(){
        return ResponseEntity.ok(new ApiResponse<>(true,"Categories found",categoryService.getAllCategories()));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> getCategoryById(@PathVariable Long id){
        return ResponseEntity.ok(new ApiResponse<>(true,"Category found",categoryService.getCategoryById(id)));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> updateCategory(@PathVariable Long id,@Valid @RequestBody CategoryRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"Category updated",categoryService.updateCategory(id, request)));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
