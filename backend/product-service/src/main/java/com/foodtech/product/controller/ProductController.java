package com.foodtech.product.controller;

import com.foodtech.product.model.Product;
import com.foodtech.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductRepository productRepository;

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productRepository.save(product));
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(@RequestParam(required = false) String category) {
        if (category != null && !category.isBlank()) {
            return ResponseEntity.ok(productRepository.findByCategory(category.toUpperCase()));
        }
        return ResponseEntity.ok(productRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable String id) {
        return productRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/alerts/low-stock")
    public ResponseEntity<List<Product>> getLowStockAlerts() {
        List<Product> lowStock = productRepository.findAll().stream()
                .filter(p -> p.getStockQuantity() <= p.getLowStockThreshold())
                .toList();
        return ResponseEntity.ok(lowStock);
    }

    @GetMapping("/alerts/expiring-soon")
    public ResponseEntity<List<Product>> getExpiringSoon(@RequestParam(defaultValue = "7") int days) {
        LocalDate threshold = LocalDate.now().plusDays(days);
        return ResponseEntity.ok(productRepository.findByExpiryDateBefore(threshold));
    }

    // Called by order-service when an order is placed
    @PostMapping("/{id}/reserve")
    public ResponseEntity<?> reserveStock(@PathVariable String id, @RequestParam int quantity) {
        return productRepository.findById(id).map(product -> {
            if (product.getStockQuantity() < quantity) {
                return ResponseEntity.badRequest().body(Map.of("error", "Insufficient stock"));
            }
            product.setStockQuantity(product.getStockQuantity() - quantity);
            productRepository.save(product);
            return ResponseEntity.ok(Map.of(
                    "message", "Stock reserved",
                    "productId", id,
                    "remainingStock", product.getStockQuantity()
            ));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Called by order-service if an order is cancelled
    @PostMapping("/{id}/release")
    public ResponseEntity<?> releaseStock(@PathVariable String id, @RequestParam int quantity) {
        return productRepository.findById(id).map(product -> {
            product.setStockQuantity(product.getStockQuantity() + quantity);
            productRepository.save(product);
            return ResponseEntity.ok(Map.of(
                    "message", "Stock released",
                    "productId", id,
                    "updatedStock", product.getStockQuantity()
            ));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/health")
    public ResponseEntity> health() {
        return ResponseEntity.ok(Map.of("service", "product-service", "status", "UP"));
    }
}