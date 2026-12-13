package com.stockflow.stockflow.service;

import com.stockflow.stockflow.entity.Category;
import com.stockflow.stockflow.exception.ResourceNotFoundException;
import com.stockflow.stockflow.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
    public Category findCategoryById(Long id) {
        return categoryRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("category not found"));
    }
    public Category updateCategory(Long id,Category category){
        Category update = findCategoryById(id);
        update.setName(category.getName());
        update.setDescription(category.getDescription());
        return categoryRepository.save(update);
    }
    public void deleteCategory(Long id){
        categoryRepository.delete(findCategoryById(id));
    }
}
