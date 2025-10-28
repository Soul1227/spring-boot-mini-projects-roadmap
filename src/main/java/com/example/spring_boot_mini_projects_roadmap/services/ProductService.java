package com.example.spring_boot_mini_projects_roadmap.services;

import com.example.spring_boot_mini_projects_roadmap.models.Product;
import com.example.spring_boot_mini_projects_roadmap.repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductService {
    @Autowired
    ProductoRepository productoRepository;

    public Product FindById(String id){
        return productoRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Product Create(Product product){
        return productoRepository.save(product);
    }
}
