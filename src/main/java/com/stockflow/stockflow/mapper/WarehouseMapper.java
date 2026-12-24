package com.stockflow.stockflow.mapper;

import com.stockflow.stockflow.dto.WarehouseRequest;
import com.stockflow.stockflow.dto.WarehouseResponse;
import com.stockflow.stockflow.entity.Warehouse;
import org.springframework.stereotype.Component;

@Component
public class WarehouseMapper {
    public Warehouse toEntity(WarehouseRequest request){
        Warehouse warehouse = new Warehouse();

        warehouse.setName(request.getName());
        warehouse.setLocation(request.getLocation());

        return warehouse;
    }
    public WarehouseResponse toResponse(Warehouse warehouse){
        WarehouseResponse response = new WarehouseResponse();

        response.setId(warehouse.getId());
        response.setName(warehouse.getName());
        response.setLocation(warehouse.getLocation());

        return response;
    }
    public void updateEntity(Warehouse warehouse,WarehouseRequest request){
        warehouse.setName(request.getName());
        warehouse.setLocation(request.getLocation());
    }
}
