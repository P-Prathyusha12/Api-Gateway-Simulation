package com.apigateway.dto;

import java.math.BigDecimal;

public class OrderResponse {
    private Long orderId;
    private String productName;
    private Integer quantity;
    private BigDecimal totalAmount;
    private String status;
    
    public OrderResponse() {}
    
    public OrderResponse(Long orderId, String productName, Integer quantity, BigDecimal totalAmount, String status) {
        this.orderId = orderId;
        this.productName = productName;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.status = status;
    }
    
    // Getters and Setters
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}