package com.pathology.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TestMasterResponse {
    private Long id;
    private String testName;
    private String testCode;
    private String sampleType;
    private String normalRange;
    private BigDecimal price;
}
