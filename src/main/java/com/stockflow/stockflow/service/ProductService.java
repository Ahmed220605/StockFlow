package com.stockflow.stockflow.service;

import com.stockflow.stockflow.entity.Category;
import com.stockflow.stockflow.entity.Product;
import com.stockflow.stockflow.exception.ResourceNotFoundException;
import com.stockflow.stockflow.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public Product createProduct(Product product){
        Long categoryId = product.getCategory().getId();
        Category category = categoryService.findCategoryById(categoryId);
        product.setCategory(category);
        return productRepository.save(product);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product findProductById(Long id){
        return productRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Product not found"));
    }

    public Product updateProduct(Long id,Product product){
        Product update = findProductById(id);

        Long categoryId = product.getCategory().getId();
        Category category = categoryService.findCategoryById(categoryId);

        update.setName(product.getName());
        update.setSku(product.getSku());
        update.setDescription(product.getDescription());
        update.setPrice(product.getPrice());
        update.setCategory(category);

        return productRepository.save(update);
    }

    public void deleteProduct(Long id){
        Product delete = findProductById(id);
        productRepository.delete(delete);
    }
}
