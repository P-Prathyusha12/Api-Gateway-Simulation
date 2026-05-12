package com.apigateway.controller;

import com.apigateway.dto.OrderResponse;
import com.apigateway.dto.ProductResponse;
import com.apigateway.dto.UserResponse;
import com.apigateway.service.OrderService;
import com.apigateway.service.ProductService;
import com.apigateway.service.UserService;
import com.apigateway.service.LogService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api")
public class GatewayController {
    
    private static final Logger log = LoggerFactory.getLogger(GatewayController.class);
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private ProductService productService;
    
    @Autowired
    private LogService logService;
    
    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getUsers(HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String path = request.getRequestURI();
        String method = request.getMethod();
        
        log.info("Request received - URL: {}, Method: {}, Time: {}", path, method, LocalDateTime.now());
        
        List<UserResponse> users = userService.getAllUsers();
        
        long responseTime = System.currentTimeMillis() - startTime;
        logService.saveLog(path, method, HttpStatus.OK.value(), responseTime);
        log.info("Response sent - Status: {}, ResponseTime: {}ms", HttpStatus.OK.value(), responseTime);
        
        return ResponseEntity.ok(users);
    }
    
    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id, HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String path = request.getRequestURI();
        String method = request.getMethod();
        
        log.info("Request received - URL: {}, Method: {}, Time: {}", path, method, LocalDateTime.now());
        
        UserResponse user = userService.getUserById(id);
        
        long responseTime = System.currentTimeMillis() - startTime;
        logService.saveLog(path, method, HttpStatus.OK.value(), responseTime);
        log.info("Response sent - Status: {}, ResponseTime: {}ms", HttpStatus.OK.value(), responseTime);
        
        return ResponseEntity.ok(user);
    }
    
    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponse>> getOrders(HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String path = request.getRequestURI();
        String method = request.getMethod();
        
        log.info("Request received - URL: {}, Method: {}, Time: {}", path, method, LocalDateTime.now());
        
        List<OrderResponse> orders = orderService.getAllOrders();
        
        long responseTime = System.currentTimeMillis() - startTime;
        logService.saveLog(path, method, HttpStatus.OK.value(), responseTime);
        log.info("Response sent - Status: {}, ResponseTime: {}ms", HttpStatus.OK.value(), responseTime);
        
        return ResponseEntity.ok(orders);
    }
    
    @GetMapping("/orders/{id}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable Long id, HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String path = request.getRequestURI();
        String method = request.getMethod();
        
        log.info("Request received - URL: {}, Method: {}, Time: {}", path, method, LocalDateTime.now());
        
        OrderResponse order = orderService.getOrderById(id);
        
        long responseTime = System.currentTimeMillis() - startTime;
        logService.saveLog(path, method, HttpStatus.OK.value(), responseTime);
        log.info("Response sent - Status: {}, ResponseTime: {}ms", HttpStatus.OK.value(), responseTime);
        
        return ResponseEntity.ok(order);
    }
    
    @GetMapping("/products")
    public ResponseEntity<List<ProductResponse>> getProducts(HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String path = request.getRequestURI();
        String method = request.getMethod();
        
        log.info("Request received - URL: {}, Method: {}, Time: {}", path, method, LocalDateTime.now());
        
        List<ProductResponse> products = productService.getAllProducts();
        
        long responseTime = System.currentTimeMillis() - startTime;
        logService.saveLog(path, method, HttpStatus.OK.value(), responseTime);
        log.info("Response sent - Status: {}, ResponseTime: {}ms", HttpStatus.OK.value(), responseTime);
        
        return ResponseEntity.ok(products);
    }
    
    @GetMapping("/products/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id, HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String path = request.getRequestURI();
        String method = request.getMethod();
        
        log.info("Request received - URL: {}, Method: {}, Time: {}", path, method, LocalDateTime.now());
        
        ProductResponse product = productService.getProductById(id);
        
        long responseTime = System.currentTimeMillis() - startTime;
        logService.saveLog(path, method, HttpStatus.OK.value(), responseTime);
        log.info("Response sent - Status: {}, ResponseTime: {}ms", HttpStatus.OK.value(), responseTime);
        
        return ResponseEntity.ok(product);
    }
}