package com.pathology.service.impl;

import com.pathology.dto.request.ResultEntryRequest;
import com.pathology.dto.response.ResultEntryResponse;
import com.pathology.entity.ResultEntry;
import com.pathology.entity.TestOrder;
import com.pathology.exception.ResourceNotFoundException;
import com.pathology.mapper.EntityMapper;
import com.pathology.repository.OrderRepository;
import com.pathology.repository.ResultRepository;
import com.pathology.service.ResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResultServiceImpl implements ResultService {

    private final ResultRepository resultRepository;
    private final OrderRepository orderRepository;
    private final EntityMapper mapper;

    @Override
    @Transactional
    public ResultEntryResponse saveResult(ResultEntryRequest request) {
        TestOrder order = orderRepository.findById(request.getTestOrderId())
                .orElseThrow(() -> new ResourceNotFoundException("Test Order not found with id: " + request.getTestOrderId()));

        ResultEntry resultEntry = resultRepository.findByTestOrderId(order.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Result Entry not found for order id: " + order.getId()));

        resultEntry.setResultValue(request.getResultValue());
        resultEntry.setTechnicianNotes(request.getTechnicianNotes());
        
        if (request.getStatus() != null) {
            try {
                resultEntry.setStatus(ResultEntry.ResultStatus.valueOf(request.getStatus().toUpperCase()));
            } catch (IllegalArgumentException e) {
                // Keep existing status if invalid
            }
        }

        ResultEntry saved = resultRepository.save(resultEntry);
        return mapper.map(saved, ResultEntryResponse.class);
    }

    @Override
    public ResultEntryResponse getResultById(Long id) {
        ResultEntry entity = resultRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Result not found with id: " + id));
        return mapper.map(entity, ResultEntryResponse.class);
    }

    @Override
    public ResultEntryResponse getResultByOrderId(Long orderId) {
        ResultEntry entity = resultRepository.findByTestOrderId(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Result not found for order id: " + orderId));
        return mapper.map(entity, ResultEntryResponse.class);
    }

    @Override
    public List<ResultEntryResponse> getCompletedReports() {
        return resultRepository.findByStatusOrderByUpdatedAtDesc(ResultEntry.ResultStatus.COMPLETED)
                .stream()
                .map(entity -> mapper.map(entity, ResultEntryResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ResultEntryResponse> getPendingReports() {
        return resultRepository.findByStatusOrderByUpdatedAtDesc(ResultEntry.ResultStatus.PENDING)
                .stream()
                .map(entity -> mapper.map(entity, ResultEntryResponse.class))
                .collect(Collectors.toList());
    }
}
