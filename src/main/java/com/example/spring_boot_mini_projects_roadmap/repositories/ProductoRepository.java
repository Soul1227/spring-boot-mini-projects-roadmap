package com.example.spring_boot_mini_projects_roadmap.repositories;

import com.example.spring_boot_mini_projects_roadmap.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Product, String> {
}
