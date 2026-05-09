package com.pathology.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResultEntryResponse {
    private Long id;
    private TestOrderResponse testOrder;
    private String resultValue;
    private String technicianNotes;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
