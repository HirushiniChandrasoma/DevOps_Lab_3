package com.sliit.product_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sliit.product_service.repository.ProductRepository;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductRepository repository;

    @PostMapping // Create 
    public Product createProduct(@RequestBody Product product) {
        return repository.save(product);
    }

    @GetMapping // Get All [cite: 19]
    public List<Product> getAllProducts() {
        return repository.findAll();
    }
    @GetMapping("/{id}") // Get by ID [cite: 19]
    public Product getProductById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}") // Delete [cite: 19]
    public void deleteProduct(@PathVariable Long id) {
        repository.deleteById(id);
    }
    
}
