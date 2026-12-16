package com.stockflow.stockflow.service;

import com.stockflow.stockflow.dto.ProductRequest;
import com.stockflow.stockflow.dto.ProductResponse;
import com.stockflow.stockflow.entity.Category;
import com.stockflow.stockflow.entity.Product;
import com.stockflow.stockflow.exception.DuplicateResourceException;
import com.stockflow.stockflow.exception.ResourceNotFoundException;
import com.stockflow.stockflow.mapper.ProductMapper;
import com.stockflow.stockflow.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryService categoryService;
    private final ProductMapper productMapper;

    public ProductResponse createProduct(ProductRequest request){
        if(productRepository.existsBySku(request.getSku())){
            throw new DuplicateResourceException("Product already exist by this Sku");
        }
        Long categoryId = request.getCategoryId();
        Product product = productMapper.toEntity(request,categoryService.findCategoryById(categoryId));
        return productMapper.toResponse(productRepository.save(product));
    }

    public List<ProductResponse> getAllProducts(){
        return productRepository.findAll().stream().map(productMapper::toResponse).toList();
    }

    public Product findProductById(Long id){
        return productRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Product not found"));
    }
    public ProductResponse getProductById(Long id){
        return productMapper.toResponse(findProductById(id));
    }

    public ProductResponse updateProduct(Long id,ProductRequest request){
        Product update = findProductById(id);
        if(productRepository.existsBySkuAndIdNot(request.getSku(), id)) {
            throw new DuplicateResourceException("Product already exist by this Sku");
        }
            Long categoryId = request.getCategoryId();
            Category category = categoryService.findCategoryById(categoryId);

            update.setName(request.getName());
            update.setSku(request.getSku());
            update.setDescription(request.getDescription());
            update.setPrice(request.getPrice());
            update.setCategory(category);

        return productMapper.toResponse(productRepository.save(update));
    }

    public void deleteProduct(Long id){
        Product delete = findProductById(id);
        productRepository.delete(delete);
    }
}
