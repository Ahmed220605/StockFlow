package com.stockflow.stockflow.mapper;

import com.stockflow.stockflow.dto.SupplierRequest;
import com.stockflow.stockflow.dto.SupplierResponse;
import com.stockflow.stockflow.entity.Supplier;
import org.springframework.stereotype.Component;

@Component
public class SupplierMapper {

    public Supplier toEntity(SupplierRequest request){
        Supplier supplier = new Supplier();

        supplier.setName(request.getName());
        supplier.setContactPerson((request.getContactPerson()));
        supplier.setEmail(request.getEmail());
        supplier.setPhone(request.getPhone());
        supplier.setAddress(request.getAddress());

        return supplier;
    }

    public SupplierResponse toResponse(Supplier supplier){
        SupplierResponse response = new SupplierResponse();

        response.setId(supplier.getId());
        response.setName((supplier.getName()));
        response.setContactPerson(supplier.getContactPerson());
        response.setEmail(supplier.getEmail());
        response.setPhone(supplier.getPhone());
        response.setAddress(supplier.getAddress());

        return response;
    }

    public void toUpdateEntity(Supplier supplier,SupplierRequest request){
        supplier.setName(request.getName());
        supplier.setContactPerson(request.getContactPerson());
        supplier.setEmail(request.getEmail());
        supplier.setPhone(request.getPhone());
        supplier.setAddress(request.getAddress());
    }
}
