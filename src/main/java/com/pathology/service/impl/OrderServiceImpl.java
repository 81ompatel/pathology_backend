package com.pathology.service.impl;

import com.pathology.dto.request.TestOrderRequest;
import com.pathology.dto.response.TestOrderResponse;
import com.pathology.entity.ResultEntry;
import com.pathology.entity.TestMaster;
import com.pathology.entity.TestOrder;
import com.pathology.exception.ResourceNotFoundException;
import com.pathology.mapper.EntityMapper;
import com.pathology.repository.OrderRepository;
import com.pathology.repository.ResultRepository;
import com.pathology.repository.TestRepository;
import com.pathology.service.OrderService;
import com.pathology.util.OrderNumberGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final TestRepository testRepository;
    private final ResultRepository resultRepository;
    private final EntityMapper mapper;

    @Override
    @Transactional
    public TestOrderResponse createOrder(TestOrderRequest request) {
        TestMaster testMaster = testRepository.findById(request.getTestMasterId())
                .orElseThrow(() -> new ResourceNotFoundException("Test Master not found with id: " + request.getTestMasterId()));

        TestOrder order = TestOrder.builder()
                .orderNumber(OrderNumberGenerator.generateOrderNumber())
                .patientName(request.getPatientName())
                .phoneNumber(request.getPhoneNumber())
                .testMaster(testMaster)
                .build();

        TestOrder savedOrder = orderRepository.save(order);

        // Auto-create a pending result entry
        ResultEntry resultEntry = ResultEntry.builder()
                .testOrder(savedOrder)
                .status(ResultEntry.ResultStatus.PENDING)
                .build();
        resultRepository.save(resultEntry);

        return mapper.map(savedOrder, TestOrderResponse.class);
    }

    @Override
    public TestOrderResponse getOrderById(Long id) {
        TestOrder order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Test Order not found with id: " + id));
        return mapper.map(order, TestOrderResponse.class);
    }

    @Override
    public List<TestOrderResponse> getTodaysOrders() {
        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1).minusNanos(1);
        
        List<TestOrder> orders = orderRepository.findByOrderDateBetweenOrderByOrderDateDesc(startOfDay, endOfDay);
        return orders.stream()
                .map(order -> mapper.map(order, TestOrderResponse.class))
                .collect(Collectors.toList());
    }
}
