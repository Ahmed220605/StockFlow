package com.stockflow.stockflow.mapper;

import com.stockflow.stockflow.dto.InventoryRequest;
import com.stockflow.stockflow.dto.InventoryResponse;
import com.stockflow.stockflow.entity.Inventory;
import com.stockflow.stockflow.entity.Product;
import com.stockflow.stockflow.entity.Warehouse;
import org.springframework.stereotype.Component;

@Component
public class InventoryMapper {
    public Inventory toEntity(InventoryRequest request, Product product, Warehouse warehouse){
        Inventory inventory = new Inventory();

        inventory.setProduct(product);
        inventory.setWarehouse(warehouse);
        inventory.setQuantity(request.getQuantity());

        return inventory;
    }

    public InventoryResponse toResponse(Inventory inventory){
        InventoryResponse response = new InventoryResponse();

        response.setId(inventory.getId());
        response.setProductId(inventory.getProduct().getId());
        response.setProductName(inventory.getProduct().getName());
        response.setWarehouseId(inventory.getWarehouse().getId());
        response.setWarehouseName(inventory.getWarehouse().getName());
        response.setQuantity(inventory.getQuantity());

        return response;
    }
}
