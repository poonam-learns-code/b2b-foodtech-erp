package com.foodtech.order.controller;

import com.foodtech.order.model.Order;
import com.foodtech.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderRepository orderRepository;
    private final WebClient.Builder webClientBuilder;

    @Value("${product.service.url}")
    private String productServiceUrl;

    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody Order order) {
        try {
            // Inter-service call to product-service to reserve stock
            webClientBuilder.build()
                    .post()
                    .uri(productServiceUrl + "/api/products/" + order.getProductId() + "/reserve?quantity=" + order.getQuantity())
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "Could not reserve stock in product-service. Check product ID or quantity."
            ));
        }

        order.setInvoiceNumber("INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        order.setTotalAmount(order.getQuantity() * order.getPricePerUnit());
        order.setStatus("PENDING");
        order.setOrderDate(LocalDateTime.now());

        return ResponseEntity.ok(orderRepository.save(order));
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders(@RequestParam(required = false) String restaurantEmail) {
        if (restaurantEmail != null && !restaurantEmail.isBlank()) {
            return ResponseEntity.ok(orderRepository.findByRestaurantEmail(restaurantEmail));
        }
        return ResponseEntity.ok(orderRepository.findAll());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateOrderStatus(@PathVariable String id, @RequestParam String status) {
        String newStatus = status.toUpperCase();
        return orderRepository.findById(id).map(order -> {
            if ("CANCELLED".equals(newStatus) && !"CANCELLED".equals(order.getStatus())) {
                // Release stock back in product-service
                try {
                    webClientBuilder.build()
                            .post()
                            .uri(productServiceUrl + "/api/products/" + order.getProductId() + "/release?quantity=" + order.getQuantity())
                            .retrieve()
                            .bodyToMono(Map.class)
                            .block();
                } catch (Exception ignored) {
                }
            }
            order.setStatus(newStatus);
            return ResponseEntity.ok(orderRepository.save(order));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/health")
    public ResponseEntity> health() {
        return ResponseEntity.ok(Map.of("service", "order-service", "status", "UP"));
    }
}