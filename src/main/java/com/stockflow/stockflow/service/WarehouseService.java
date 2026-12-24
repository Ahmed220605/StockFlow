package com.stockflow.stockflow.service;

import com.stockflow.stockflow.dto.WarehouseRequest;
import com.stockflow.stockflow.dto.WarehouseResponse;
import com.stockflow.stockflow.entity.Warehouse;
import com.stockflow.stockflow.exception.DuplicateResourceException;
import com.stockflow.stockflow.exception.ResourceNotFoundException;
import com.stockflow.stockflow.mapper.WarehouseMapper;
import com.stockflow.stockflow.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseService {
    private final WarehouseRepository warehouseRepository;
    private final WarehouseMapper warehouseMapper;

    public WarehouseResponse createWarehouse(WarehouseRequest request){
        if(warehouseRepository.existsByName(request.getName())){
            throw new DuplicateResourceException("Warehouse name already exist");
        }
        Warehouse warehouse = warehouseMapper.toEntity(request);
        return warehouseMapper.toResponse(warehouseRepository.save(warehouse));
    }

    public List<WarehouseResponse> getAllWarehouse(){
        return warehouseRepository.findAll().stream().map(warehouseMapper::toResponse).toList();
    }

    public Warehouse findWarehouseById(Long id){
        return warehouseRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Warehouse not found"));
    }

    public WarehouseResponse getWarehouseById(Long id){
        return warehouseMapper.toResponse(findWarehouseById(id));
    }

    public WarehouseResponse updateWarehouse(Long id,WarehouseRequest request){
        Warehouse warehouse = findWarehouseById(id);
        if(warehouseRepository.existsByNameAndIdNot(request.getName(),id)){
            throw new DuplicateResourceException("Warehouse name already exist");
        }
        warehouseMapper.updateEntity(warehouse,request);
        return warehouseMapper.toResponse(warehouseRepository.save(warehouse));
    }

    public void deleteWarehouse(Long id){
        Warehouse delete = findWarehouseById(id);
        warehouseRepository.delete(delete);
    }
}
