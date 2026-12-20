package com.foodtech.order.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "orders")
public class Order {
    @Id
    private String id;

    private String invoiceNumber;
    private String restaurantEmail;
    private String productId;
    private String productName;
    private int quantity;
    private double pricePerUnit;
    private double totalAmount;

    // Lifecycle: PENDING -> APPROVED -> DISPATCHED -> DELIVERED (or CANCELLED)
    private String status = "PENDING";
    private LocalDateTime orderDate = LocalDateTime.now();
}