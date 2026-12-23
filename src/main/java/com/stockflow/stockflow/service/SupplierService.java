package com.stockflow.stockflow.service;

import com.stockflow.stockflow.dto.SupplierRequest;
import com.stockflow.stockflow.dto.SupplierResponse;
import com.stockflow.stockflow.entity.Supplier;
import com.stockflow.stockflow.exception.DuplicateResourceException;
import com.stockflow.stockflow.exception.ResourceNotFoundException;
import com.stockflow.stockflow.mapper.SupplierMapper;
import com.stockflow.stockflow.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierService {
    private final SupplierRepository supplierRepository;
    private final SupplierMapper supplierMapper;

    public SupplierResponse createSupplier(SupplierRequest request){
        if(supplierRepository.existsByEmail(request.getEmail())){
            throw new DuplicateResourceException("Supplier email already in use");
        }
        Supplier supplier = supplierMapper.toEntity(request);
        return supplierMapper.toResponse(supplierRepository.save(supplier));
    }
    public List<SupplierResponse> getAllSuppliers(){
        return supplierRepository.findAll().stream().map(supplierMapper::toResponse).toList();
    }
    public Supplier findSupplierById(Long id){
        return supplierRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));
    }
    public SupplierResponse getSupplierById(Long id){
        Supplier supplier = findSupplierById(id);
        return supplierMapper.toResponse(supplier);
    }
    public List<SupplierResponse> searchSuppliers(String name) {
        return supplierRepository.findByNameContainingIgnoreCase(name).stream().map(supplierMapper::toResponse).toList();
    }
    public SupplierResponse updateSupplier(Long id,SupplierRequest request){
        Supplier supplier = findSupplierById(id);

        if(supplierRepository.existsByEmailAndIdNot(request.getEmail(),id)){
            throw new DuplicateResourceException("Supplier email already exists");
        }
        supplierMapper.toUpdateEntity(supplier,request);
        return supplierMapper.toResponse(supplierRepository.save(supplier));
    }
    public void deleteSupplier(Long id){
        Supplier supplier = findSupplierById(id);
        supplierRepository.delete(supplier);
    }
}
