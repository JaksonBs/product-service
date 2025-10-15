package com.project.product_service.controller;

import com.project.product_service.model.Product;
import com.project.product_service.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/product")

public class ProductController {

    private final ProductService service;

    public ProductController (ProductService service){

        this.service = service;
    }

    public ResponseEntity<Product> create(@RequestBody Product p){

        Product created = service.save(p);

        return ResponseEntity.created(URI.create("/produtos/" + created.getId())).body(created);

    }




}
