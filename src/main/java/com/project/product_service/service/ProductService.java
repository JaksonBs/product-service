package com.project.product_service.service;


import com.project.product_service.model.Product;
import com.project.product_service.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    public Product save(Product product){
        return repository.save(product);
    }

    public Optional<Product> findById(Long id){
        return repository.findById(id);

    }



}
