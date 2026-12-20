package com.foodtech.order.repository;

import com.foodtech.order.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OrderRepository extends MongoRepository<Order, String> {
    List<Order> findByRestaurantEmail(String restaurantEmail);
    List<Order> findByStatus(String status);
}