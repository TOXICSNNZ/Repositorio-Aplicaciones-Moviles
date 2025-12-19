package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Products", description = "HuertoHogar Product Management")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    @Operation(summary = "Listar todos los productos")
    public List<Product> getAllProducts() {
        return productService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un producto por Id")
    public Product getProductById(@PathVariable Long id) {
        return productService.getById(id);
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo producto")
    public Product createProduct(@RequestBody Product product) {
        return productService.save(product);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un producto existente")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Product existing = productService.getById(id);
        if (existing != null) {
            existing.setCode(product.getCode());
            existing.setName(product.getName());
            existing.setPrice(product.getPrice());
            existing.setStock(product.getStock());
            existing.setUnit(product.getUnit());
            existing.setDescription(product.getDescription());
            existing.setCategory(product.getCategory());
            return productService.save(existing);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un producto")
    public void deleteProduct(@PathVariable Long id) {
        productService.delete(id);
    }
}
