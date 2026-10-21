package com.example.app.springboot_crud.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.app.springboot_crud.dto.ProductPatchDto;
import com.example.app.springboot_crud.entities.Product;
import com.example.app.springboot_crud.repositories.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repository;

    @Transactional(readOnly = true)
    @Override
    public List<Product> findAll() {
        
        return (List<Product>) repository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Product> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    @Override
    public Product save(Product product) {
        return repository.save(product);
    }

    @Transactional
    @Override
    public Optional<Product> update(Long id, Product product) {

        Optional<Product> productOptional = repository.findById(id); 
        if(productOptional.isPresent()){
            Product productDb = productOptional.orElseThrow();
            
            productDb.setSku(product.getSku());
            productDb.setName(product.getName());
            productDb.setDescription(product.getDescription());
            productDb.setPrice(product.getPrice());
            return Optional.of(repository.save(productDb));
        }
        return productOptional;
    }

    @Transactional
    @Override
    public Optional<Product> delete(Long id) {
        Optional<Product> productOptional = repository.findById(id); 
        productOptional.ifPresent(pro -> {
            repository.delete(pro);
        });
        return productOptional;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsBySku(String sku) {
        return repository.existsBySku(sku);
    }

    @Override
    @Transactional
    public Optional<Product> patch(Long id, ProductPatchDto productPatchDto) {

        Optional<Product> productOptional = repository.findById(id);

        if (productOptional.isPresent()) {

            Product productDb = productOptional.orElseThrow();

            if (productPatchDto.getSku() != null) {
                productDb.setSku(productPatchDto.getSku());
            }

            if (productPatchDto.getName() != null) {
                
                productDb.setName(productPatchDto.getName());
            }

            if (productPatchDto.getPrice() != null) {
                productDb.setPrice(productPatchDto.getPrice());
            }

            if (productPatchDto.getDescription() != null) {
                productDb.setDescription(productPatchDto.getDescription());
            }

            return Optional.of(repository.save(productDb));
        }

        return productOptional;
    }



}
