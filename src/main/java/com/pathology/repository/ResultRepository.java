package com.pathology.repository;

import com.pathology.entity.ResultEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResultRepository extends JpaRepository<ResultEntry, Long> {
    List<ResultEntry> findByStatusOrderByUpdatedAtDesc(ResultEntry.ResultStatus status);
    Optional<ResultEntry> findByTestOrderId(Long orderId);
}
