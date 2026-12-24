package com.stockflow.stockflow.repository;

import com.stockflow.stockflow.entity.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WarehouseRepository extends JpaRepository<Warehouse,Long> {
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name,Long id);
}
