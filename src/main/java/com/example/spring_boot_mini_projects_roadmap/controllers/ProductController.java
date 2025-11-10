package com.example.spring_boot_mini_projects_roadmap.controllers;

import com.example.spring_boot_mini_projects_roadmap.DTOs.ProductRequestDTO;
import com.example.spring_boot_mini_projects_roadmap.DTOs.ProductResponseDTO;
import com.example.spring_boot_mini_projects_roadmap.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    ProductService productService;

    /*
     * POST
     */

    @PostMapping("/create")
    public ResponseEntity<ProductResponseDTO> createProduct(@RequestBody ProductRequestDTO productRequested) {
        ProductResponseDTO savedProduct = productService.Create(productRequested);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @PostMapping("/batch")
    public ResponseEntity<List<ProductResponseDTO>> createProductBatch(@RequestBody List<ProductRequestDTO> productRequestDTOS){
        List<ProductResponseDTO> productsSaved = productService.CreateBatch(productRequestDTOS);
        return ResponseEntity.status(HttpStatus.CREATED).body(productsSaved);
    }

    /*
     * GET
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> FindById(@PathVariable String id) {
        ProductResponseDTO product = productService.FindById(id);
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }

}
