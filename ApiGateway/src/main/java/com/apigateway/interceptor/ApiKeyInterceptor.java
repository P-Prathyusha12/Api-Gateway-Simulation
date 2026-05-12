package com.apigateway.interceptor;

import com.apigateway.exception.MissingApiKeyException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class ApiKeyInterceptor implements HandlerInterceptor {
    
    @Value("${api.key.header.name:X-API-KEY}")
    private String apiKeyHeaderName;
    
    @Value("${api.key.expected.value:gateway-secret-key-2024}")
    private String expectedApiKey;
    
    @Override
    public boolean preHandle(HttpServletRequest request, 
                            HttpServletResponse response, 
                            Object handler) throws Exception {
        
        // Skip API key validation for logs endpoint, H2 console, and OPTIONS requests
        String path = request.getRequestURI();
        String method = request.getMethod();
        
        if (path.startsWith("/api/logs") || 
            path.startsWith("/h2-console") || 
            method.equals("OPTIONS")) {
            return true;
        }
        
        String apiKey = request.getHeader(apiKeyHeaderName);
        
        if (apiKey == null || apiKey.isEmpty()) {
            throw new MissingApiKeyException(
                String.format("Missing required header: %s. Please provide valid API key.", 
                apiKeyHeaderName)
            );
        }
        
        if (!expectedApiKey.equals(apiKey)) {
            throw new MissingApiKeyException("Invalid API Key. Access denied.");
        }
        
        return true;
    }
}