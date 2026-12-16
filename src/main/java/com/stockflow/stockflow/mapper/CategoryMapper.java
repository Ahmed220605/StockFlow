package com.stockflow.stockflow.mapper;

import com.stockflow.stockflow.dto.CategoryRequest;
import com.stockflow.stockflow.dto.CategoryResponse;
import com.stockflow.stockflow.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequest request){
        Category category = new Category();

        category.setName(request.getName());
        category.setDescription(request.getDescription());

        return category;
    }

    public CategoryResponse toResponse(Category category){
        CategoryResponse response = new CategoryResponse();

        response.setId(category.getId());
        response.setName(category.getName());
        response.setDescription(category.getDescription());

        return response;
    }
}
