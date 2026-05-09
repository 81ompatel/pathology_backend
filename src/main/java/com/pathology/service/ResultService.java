package com.pathology.service;

import com.pathology.dto.request.ResultEntryRequest;
import com.pathology.dto.response.ResultEntryResponse;

import java.util.List;

public interface ResultService {
    ResultEntryResponse saveResult(ResultEntryRequest request);
    ResultEntryResponse getResultById(Long id);
    ResultEntryResponse getResultByOrderId(Long orderId);
    List<ResultEntryResponse> getCompletedReports();
    List<ResultEntryResponse> getPendingReports();
}
