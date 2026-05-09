package com.pathology.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TestMasterRequest {

    @NotBlank(message = "Test name is required")
    private String testName;

    @NotBlank(message = "Test code is required")
    private String testCode;

    @NotBlank(message = "Sample type is required")
    private String sampleType;

    private String normalRange;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private BigDecimal price;
}
