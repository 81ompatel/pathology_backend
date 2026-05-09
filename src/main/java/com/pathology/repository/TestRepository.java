package com.pathology.repository;

import com.pathology.entity.TestMaster;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TestRepository extends JpaRepository<TestMaster, Long> {
    Page<TestMaster> findByTestNameContainingIgnoreCase(String testName, Pageable pageable);
    Optional<TestMaster> findByTestCode(String testCode);
}
