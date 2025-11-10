package com.example.spring_boot_mini_projects_roadmap.DTOs;

import java.math.BigDecimal;

public class ProductRequestDTO {
    private String name;
    private BigDecimal price;
    private String description;
    private Integer stockQuantity;
    private String supplier;
    private boolean active;
    private String categoryId;

    public ProductRequestDTO() {
    }

    public ProductRequestDTO(String name, BigDecimal price, String description, Integer stockQuantity, String supplier, boolean active, String categoryId) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.stockQuantity = stockQuantity;
        this.supplier = supplier;
        this.active = active;
        this.categoryId = categoryId;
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

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }
}
