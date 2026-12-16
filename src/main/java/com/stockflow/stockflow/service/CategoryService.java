package com.stockflow.stockflow.service;

import com.stockflow.stockflow.dto.CategoryRequest;
import com.stockflow.stockflow.dto.CategoryResponse;
import com.stockflow.stockflow.entity.Category;
import com.stockflow.stockflow.exception.DuplicateResourceException;
import com.stockflow.stockflow.exception.ResourceNotFoundException;
import com.stockflow.stockflow.mapper.CategoryMapper;
import com.stockflow.stockflow.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryResponse createCategory(CategoryRequest request) {
        if(categoryRepository.existsByName(request.getName())){
            throw new DuplicateResourceException("Category with same name exist");
        }
        Category category = categoryMapper.toEntity(request);
        Category saved = categoryRepository.save(category);
        return categoryMapper.toResponse(saved);
    }
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream().map(categoryMapper::toResponse).toList();
    }
    public Category findCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("category not found"));
    }

    public CategoryResponse getCategoryById(Long id) {
        return categoryMapper.toResponse(findCategoryById(id));
    }
    public CategoryResponse updateCategory(Long id,CategoryRequest request){
        Category update = findCategoryById(id);
        if(categoryRepository.existsByNameAndIdNot(request.getName(),id)){
            throw new DuplicateResourceException("Category with same name exist");
        }
        update.setName(request.getName());
        update.setDescription(request.getDescription());
        Category savedUpdate = categoryRepository.save(update);
        return categoryMapper.toResponse(savedUpdate);
    }
    public void deleteCategory(Long id){
        categoryRepository.delete(findCategoryById(id));
    }
}
