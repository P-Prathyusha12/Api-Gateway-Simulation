package com.apigateway.service;

import com.apigateway.entity.RequestLog;
import com.apigateway.repository.RequestLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LogService {
    
    @Autowired
    private RequestLogRepository logRepository;
    
    public void saveLog(String requestPath, String method, Integer status, Long responseTimeMs) {
        RequestLog requestLog = new RequestLog();
        requestLog.setRequestPath(requestPath);
        requestLog.setMethod(method);
        requestLog.setTimestamp(LocalDateTime.now());
        requestLog.setStatus(status);
        requestLog.setResponseTimeMs(responseTimeMs);
        
        logRepository.save(requestLog);
    }
    
    public List<RequestLog> getAllLogs() {
        return logRepository.findAll();
    }
    
    public List<RequestLog> getLogsByPath(String path) {
        return logRepository.findByRequestPathContaining(path);
    }
    
    public List<RequestLog> getLogsByMethod(String method) {
        return logRepository.findByMethod(method);
    }
    
    public List<RequestLog> getLogsByStatus(Integer status) {
        return logRepository.findByStatus(status);
    }
    
    public Long getLogCountByStatus(Integer status) {
        return logRepository.countByStatus(status);
    }
    
    public void deleteAllLogs() {
        logRepository.deleteAll();
    }
}