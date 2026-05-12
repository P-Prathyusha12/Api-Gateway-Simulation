package com.apigateway.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "request_logs")
public class RequestLog {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "request_path", nullable = false)
    private String requestPath;
    
    @Column(name = "method", nullable = false)
    private String method;
    
    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;
    
    @Column(name = "status", nullable = false)
    private Integer status;
    
    @Column(name = "response_time_ms")
    private Long responseTimeMs;
    
    // Constructors
    public RequestLog() {}
    
    public RequestLog(String requestPath, String method, LocalDateTime timestamp, Integer status, Long responseTimeMs) {
        this.requestPath = requestPath;
        this.method = method;
        this.timestamp = timestamp;
        this.status = status;
        this.responseTimeMs = responseTimeMs;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getRequestPath() { return requestPath; }
    public void setRequestPath(String requestPath) { this.requestPath = requestPath; }
    
    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }
    
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    
    public Long getResponseTimeMs() { return responseTimeMs; }
    public void setResponseTimeMs(Long responseTimeMs) { this.responseTimeMs = responseTimeMs; }
}