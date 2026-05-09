package com.pathology.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TestOrderResponse {
    private Long id;
    private String orderNumber;
    private String patientName;
    private String phoneNumber;
    private TestMasterResponse testMaster;
    private LocalDateTime orderDate;
}
