package com.pathology.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TestOrderRequest {

    @NotBlank(message = "Patient name is required")
    private String patientName;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    @NotNull(message = "Test master ID is required")
    private Long testMasterId;
}
