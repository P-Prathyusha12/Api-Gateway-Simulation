package com.apigateway.service;

import com.apigateway.dto.ProductResponse;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {
    
    public List<ProductResponse> getAllProducts() {
        return Arrays.asList(
            new ProductResponse(5001L, "Gaming Laptop", "High-performance gaming laptop", new BigDecimal("1299.99"), 10),
            new ProductResponse(5002L, "Wireless Mouse", "Ergonomic wireless mouse", new BigDecimal("29.99"), 50),
            new ProductResponse(5003L, "Mechanical Keyboard", "RGB mechanical keyboard", new BigDecimal("79.99"), 30),
            new ProductResponse(5004L, "4K Monitor", "27-inch 4K UHD monitor", new BigDecimal("399.99"), 15)
        );
    }
    
    public ProductResponse getProductById(Long id) {
        return new ProductResponse(id, "Product " + id, "Product description", new BigDecimal("50.00"), 100);
    }
}