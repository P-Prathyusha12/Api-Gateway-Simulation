package com.apigateway.repository;

import com.apigateway.entity.RequestLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RequestLogRepository extends JpaRepository<RequestLog, Long> {
    
    List<RequestLog> findByRequestPathContaining(String path);
    
    List<RequestLog> findByMethod(String method);
    
    List<RequestLog> findByStatus(Integer status);
    
    @Query("SELECT l FROM RequestLog l WHERE l.timestamp BETWEEN :startDate AND :endDate")
    List<RequestLog> findLogsBetweenDates(@Param("startDate") LocalDateTime startDate, 
                                          @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT COUNT(l) FROM RequestLog l WHERE l.status = :status")
    Long countByStatus(@Param("status") Integer status);
}