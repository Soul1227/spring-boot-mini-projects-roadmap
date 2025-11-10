package com.example.spring_boot_mini_projects_roadmap.DTOs;

import com.example.spring_boot_mini_projects_roadmap.models.Product;

import java.math.BigDecimal;
import java.util.Date;
import java.util.UUID;

public class ProductResponseDTO {
    private UUID id;
    private Date creationDate;
    private String name;
    private BigDecimal price;
    private String description;
    private Integer stockQuantity;
    private String supplier;
    private String categoryName;
    private UUID categoryId;
    private boolean active;

    public ProductResponseDTO() {
    }

    public ProductResponseDTO(UUID id, Date creationDate, String name, BigDecimal price, String description, Integer stockQuantity, String supplier, String categoryname, UUID categoryId, boolean active) {
        this.id = id;
        this.creationDate = creationDate;
        this.name = name;
        this.price = price;
        this.description = description;
        this.stockQuantity = stockQuantity;
        this.supplier = supplier;
        this.categoryName = categoryname;
        this.categoryId = categoryId;
        this.active = active;
    }

    /**
     * Método estático para convertir una Entidad Producto a este DTO.
     * @param product
     * @return
     */
    public static ProductResponseDTO formResponse(Product product) {
        UUID categoryId = product.getCategory() != null? product.getCategory().getId():null;
        String categoryName = product.getCategory() !=null? product.getCategory().getName(): "Sin categoría";
        return new ProductResponseDTO(
                product.getId(),
                product.getCreationDate(),
                product.getName(),
                product.getPrice(),
                product.getDescription(),
                product.getStockQuantity(),
                product.getSupplier(),
                categoryName,
                categoryId,
                product.isActive());
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public UUID getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(UUID categoryId) {
        this.categoryId = categoryId;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}
