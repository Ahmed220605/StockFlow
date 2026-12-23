package com.stockflow.stockflow.repository;

import com.stockflow.stockflow.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SupplierRepository extends JpaRepository<Supplier,Long> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
    List<Supplier> findByNameContainingIgnoreCase(String name);
}
