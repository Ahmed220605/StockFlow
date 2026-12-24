package com.stockflow.stockflow.service;

import com.stockflow.stockflow.dto.InventoryRequest;
import com.stockflow.stockflow.dto.InventoryResponse;
import com.stockflow.stockflow.entity.Inventory;
import com.stockflow.stockflow.entity.Product;
import com.stockflow.stockflow.entity.Warehouse;
import com.stockflow.stockflow.exception.DuplicateResourceException;
import com.stockflow.stockflow.mapper.InventoryMapper;
import com.stockflow.stockflow.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final InventoryRepository inventoryRepository;
    private final InventoryMapper inventoryMapper;
    private final ProductService productService;
    private final WarehouseService warehouseService;

    public InventoryResponse createInventory(InventoryRequest request){
        Product product = productService.findProductById(request.getProductId());
        Warehouse warehouse = warehouseService.findWarehouseById(request.getWarehouseId());

        if(inventoryRepository.existsByProductIdAndWarehouseId(request.getProductId(), request.getWarehouseId())){
            throw new DuplicateResourceException("Product or Warehouse already exist");
        }

        Inventory inventory = inventoryMapper.toEntity(request,product,warehouse);
        return inventoryMapper.toResponse(inventoryRepository.save(inventory));
    }

    public List<InventoryResponse> getStockByProduct(Long productId){
        return inventoryRepository.findByProductId(productId).stream().map(inventoryMapper::toResponse).toList();
    }
}
