package com.pathology.repository;

import com.pathology.entity.TestOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<TestOrder, Long> {
    List<TestOrder> findByOrderDateBetweenOrderByOrderDateDesc(LocalDateTime start, LocalDateTime end);
    
    @Query("SELECT COUNT(o) FROM TestOrder o WHERE o.orderDate >= :startOfDay")
    long countOrdersToday(LocalDateTime startOfDay);
}
