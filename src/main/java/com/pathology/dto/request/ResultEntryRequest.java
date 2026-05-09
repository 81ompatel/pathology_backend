package com.pathology.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ResultEntryRequest {

    @NotNull(message = "Test order ID is required")
    private Long testOrderId;

    private String resultValue;
    
    private String technicianNotes;
    
    private String status; // PENDING or COMPLETED
}
