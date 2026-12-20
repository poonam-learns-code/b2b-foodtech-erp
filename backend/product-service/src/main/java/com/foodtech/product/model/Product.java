package com.foodtech.product.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@Document(collection = "products")
public class Product {
    @Id
    private String id;

    private String name;            // e.g., Fresh Paneer, Takeaway Box 500ml
    private String category;        // DAIRY, GROCERY, PACKAGING
    private String vendorEmail;
    private double pricePerUnit;
    private String unit;            // kg, liter, pack
    private int stockQuantity;
    private int lowStockThreshold = 10;
    private String batchNumber;
    private LocalDate expiryDate;
}