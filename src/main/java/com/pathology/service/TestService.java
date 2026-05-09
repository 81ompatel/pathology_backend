package com.pathology.service;

import com.pathology.dto.request.TestMasterRequest;
import com.pathology.dto.response.TestMasterResponse;
import org.springframework.data.domain.Page;

public interface TestService {
    TestMasterResponse createTest(TestMasterRequest request);
    TestMasterResponse getTestById(Long id);
    Page<TestMasterResponse> getAllTests(int page, int size, String search);
    TestMasterResponse updateTest(Long id, TestMasterRequest request);
    void deleteTest(Long id);
}
