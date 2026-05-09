package com.pathology.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "test_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String testName;

    @Column(nullable = false, unique = true)
    private String testCode;

    @Column(nullable = false)
    private String sampleType;

    private String normalRange;

    @Column(nullable = false)
    private BigDecimal price;
}
