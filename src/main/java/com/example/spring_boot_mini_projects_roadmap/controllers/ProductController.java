package com.example.spring_boot_mini_projects_roadmap.controllers;

import com.example.spring_boot_mini_projects_roadmap.models.Product;
import com.example.spring_boot_mini_projects_roadmap.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    ProductService productService;

    @PostMapping("/create")
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product savedProduct = productService.Create(product);
        // Devuelve un código 201 y el producto creado
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> FindById(@PathVariable String id) {
        Product product = productService.FindById(id);
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }

}
