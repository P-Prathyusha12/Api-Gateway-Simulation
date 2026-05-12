package com.apigateway.controller;

import com.apigateway.entity.RequestLog;
import com.apigateway.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/logs")
public class LogController {
    
    @Autowired
    private LogService logService;
    
    @GetMapping
    public ResponseEntity<List<RequestLog>> getAllLogs() {
        return ResponseEntity.ok(logService.getAllLogs());
    }
    
    @GetMapping("/path")
    public ResponseEntity<List<RequestLog>> getLogsByPath(@RequestParam String path) {
        return ResponseEntity.ok(logService.getLogsByPath(path));
    }
    
    @GetMapping("/method")
    public ResponseEntity<List<RequestLog>> getLogsByMethod(@RequestParam String method) {
        return ResponseEntity.ok(logService.getLogsByMethod(method));
    }
    
    @GetMapping("/status")
    public ResponseEntity<List<RequestLog>> getLogsByStatus(@RequestParam Integer status) {
        return ResponseEntity.ok(logService.getLogsByStatus(status));
    }
    
    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Long>> getStatistics() {
        Map<String, Long> stats = Map.of(
            "totalLogs", (long) logService.getAllLogs().size(),
            "successCount", logService.getLogCountByStatus(200),
            "errorCount", logService.getLogCountByStatus(500),
            "unauthorizedCount", logService.getLogCountByStatus(401)
        );
        return ResponseEntity.ok(stats);
    }
    
    @DeleteMapping
    public ResponseEntity<String> deleteAllLogs() {
        logService.deleteAllLogs();
        return ResponseEntity.ok("All logs have been deleted successfully");
    }
}