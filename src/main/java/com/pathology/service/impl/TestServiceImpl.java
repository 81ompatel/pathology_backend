package com.pathology.service.impl;

import com.pathology.dto.request.TestMasterRequest;
import com.pathology.dto.response.TestMasterResponse;
import com.pathology.entity.TestMaster;
import com.pathology.exception.BadRequestException;
import com.pathology.exception.ResourceNotFoundException;
import com.pathology.mapper.EntityMapper;
import com.pathology.repository.TestRepository;
import com.pathology.service.TestService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TestServiceImpl implements TestService {

    private final TestRepository testRepository;
    private final EntityMapper mapper;

    @Override
    public TestMasterResponse createTest(TestMasterRequest request) {
        Optional<TestMaster> existing = testRepository.findByTestCode(request.getTestCode());
        if (existing.isPresent()) {
            throw new BadRequestException("Test with code " + request.getTestCode() + " already exists.");
        }

        TestMaster entity = mapper.map(request, TestMaster.class);
        TestMaster saved = testRepository.save(entity);
        return mapper.map(saved, TestMasterResponse.class);
    }

    @Override
    public TestMasterResponse getTestById(Long id) {
        TestMaster entity = testRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Test not found with id: " + id));
        return mapper.map(entity, TestMasterResponse.class);
    }

    @Override
    public Page<TestMasterResponse> getAllTests(int page, int size, String search) {
        Pageable pageable = PageRequest.of(page, size);
        Page<TestMaster> testPage;
        
        if (search != null && !search.trim().isEmpty()) {
            testPage = testRepository.findByTestNameContainingIgnoreCase(search, pageable);
        } else {
            testPage = testRepository.findAll(pageable);
        }
        
        return testPage.map(entity -> mapper.map(entity, TestMasterResponse.class));
    }

    @Override
    public TestMasterResponse updateTest(Long id, TestMasterRequest request) {
        TestMaster entity = testRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Test not found with id: " + id));

        if (!entity.getTestCode().equals(request.getTestCode())) {
            if (testRepository.findByTestCode(request.getTestCode()).isPresent()) {
                throw new BadRequestException("Test code " + request.getTestCode() + " is already in use.");
            }
        }

        entity.setTestName(request.getTestName());
        entity.setTestCode(request.getTestCode());
        entity.setSampleType(request.getSampleType());
        entity.setNormalRange(request.getNormalRange());
        entity.setPrice(request.getPrice());

        TestMaster updated = testRepository.save(entity);
        return mapper.map(updated, TestMasterResponse.class);
    }

    @Override
    public void deleteTest(Long id) {
        if (!testRepository.existsById(id)) {
            throw new ResourceNotFoundException("Test not found with id: " + id);
        }
        testRepository.deleteById(id);
    }
}
