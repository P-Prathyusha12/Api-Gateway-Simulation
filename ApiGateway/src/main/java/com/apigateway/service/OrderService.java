package com.apigateway.service;

import com.apigateway.dto.OrderResponse;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Service
public class OrderService {
    
    public List<OrderResponse> getAllOrders() {
        return Arrays.asList(
            new OrderResponse(1001L, "Laptop", 1, new BigDecimal("999.99"), "DELIVERED"),
            new OrderResponse(1002L, "Mouse", 2, new BigDecimal("49.98"), "SHIPPED"),
            new OrderResponse(1003L, "Keyboard", 1, new BigDecimal("89.99"), "PENDING"),
            new OrderResponse(1004L, "Monitor", 1, new BigDecimal("299.99"), "PROCESSING")
        );
    }
    
    public OrderResponse getOrderById(Long id) {
        return new OrderResponse(id, "Order Product " + id, 1, new BigDecimal("100.00"), "PENDING");
    }
}