package com.foodtech.product.repository;

import com.foodtech.product.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.List;

public interface ProductRepository extends MongoRepository<Product, String> {
    List<Product> findByCategory(String category);
    List<Product> findByExpiryDateBefore(LocalDate date);
}