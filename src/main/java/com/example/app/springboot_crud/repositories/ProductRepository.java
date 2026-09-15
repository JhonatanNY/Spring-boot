package com.example.app.springboot_crud.repositories;

import org.springframework.data.repository.CrudRepository;

import com.example.app.springboot_crud.entities.Product;

public interface ProductRepository extends CrudRepository<Product, Long>{
    boolean existsBySku(String sku);
    boolean existsBySkuAndIdNot(String sku, Long id);
}
