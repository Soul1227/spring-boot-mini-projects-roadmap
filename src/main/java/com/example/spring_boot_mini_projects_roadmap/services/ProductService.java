package com.example.spring_boot_mini_projects_roadmap.services;

import com.example.spring_boot_mini_projects_roadmap.DTOs.ProductRequestDTO;
import com.example.spring_boot_mini_projects_roadmap.DTOs.ProductResponseDTO;
import com.example.spring_boot_mini_projects_roadmap.models.Category;
import com.example.spring_boot_mini_projects_roadmap.models.Product;
import com.example.spring_boot_mini_projects_roadmap.repositories.CategoryRepository;
import com.example.spring_boot_mini_projects_roadmap.repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.example.spring_boot_mini_projects_roadmap.utils.ServiceUtils.CastToUUID;

@Service
public class ProductService {
    @Autowired
    ProductoRepository productoRepository;
    @Autowired
    CategoryRepository categoryRepository;

    public ProductResponseDTO FindById(String id) {

        return ProductResponseDTO.formResponse(productoRepository.findById(CastToUUID(id)).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)));
    }

    /**
     * Crea un solo producto
     *
     * @param productRequested
     * @return
     */
    public ProductResponseDTO Create(ProductRequestDTO productRequested) {
        String categoryId = productRequested.getCategoryId();
        Category category = categoryRepository.findById(CastToUUID(categoryId)).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "La Categoría con ID " + categoryId + "no existe."));

        Product newProduct = new Product();
        newProduct.setName(productRequested.getName());
        newProduct.setPrice(productRequested.getPrice());
        newProduct.setDescription(productRequested.getDescription());
        newProduct.setStockQuantity(productRequested.getStockQuantity());
        newProduct.setSupplier(productRequested.getSupplier());
        newProduct.setActive(productRequested.isActive());
        newProduct.setCategory(category);

        Product savedProduct = productoRepository.save(newProduct);
        return ProductResponseDTO.formResponse(savedProduct);
    }

    /**
     * Crea una serie de productos
     *
     * @param productRequestDTOS
     * @return
     */
    public List<ProductResponseDTO> CreateBatch(List<ProductRequestDTO> productRequestDTOS) {
        // 1. Extraer y Validar TODOS los IDs de Categoría Únicos (Usando ServiceUtils)
        // Se usa un 'try-catch' o se delega la excepción, asumiendo que ServiceUtils::toUUID lanza 400 BAD_REQUEST
        Set<UUID> uniqueCategoryIds = productRequestDTOS.stream()
                .map(dto -> CastToUUID(dto.getCategoryId()))
                .collect(Collectors.toSet());

        // 2. Consulta Eficiente en Lote (ONE SELECT IN)
        List<Category> foundCategories = categoryRepository.findAllById(uniqueCategoryIds);

        // 3. Crear el Mapa de Categorías (UUID -> Category Entity)
        Map<UUID, Category> categoryMap = foundCategories.stream()
                .collect(Collectors.toMap(Category::getId, Function.identity()));

        // 4. Validación Crucial: ¿Falta alguna categoría referenciada?
        if (categoryMap.size() != uniqueCategoryIds.size()) {
            // Lógica de error (404) si no se encontró alguna categoría que debería existir
            Set<UUID> missingIds = uniqueCategoryIds.stream()
                    .filter(id -> !categoryMap.containsKey(id))
                    .collect(Collectors.toSet());

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Una o más Categorías requeridas no existen. IDs: " + missingIds
            );
        }

        // Casteo los dto a entities
        List<Product> products = productRequestDTOS.stream().map(pro -> {
            Product product = new Product();
            product.setName(pro.getName());
            product.setActive(pro.isActive());
            product.setDescription(pro.getDescription());
            product.setSupplier(pro.getSupplier());
            product.setStockQuantity(pro.getStockQuantity());
            product.setPrice(pro.getPrice());
            product.setCategory(categoryMap.get(CastToUUID(pro.getCategoryId())));
            return product;
        }).toList();

        productoRepository.saveAll(products);

        return products.stream()
                .map(ProductResponseDTO::formResponse)
                .collect(Collectors.toList());
    }
}
