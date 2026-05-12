package com.apigateway.dto;

import java.time.LocalDateTime;

public class ErrorResponse {
    private String error;
    private String message;
    private Integer status;
    private String path;
    private LocalDateTime timestamp;
    
    public ErrorResponse() {}
    
    public ErrorResponse(String error, String message, Integer status, String path, LocalDateTime timestamp) {
        this.error = error;
        this.message = message;
        this.status = status;
        this.path = path;
        this.timestamp = timestamp;
    }
    
    // Getters and Setters
    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}