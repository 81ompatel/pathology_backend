package com.pathology.service;

import com.pathology.dto.request.TestOrderRequest;
import com.pathology.dto.response.TestOrderResponse;

import java.util.List;

public interface OrderService {
    TestOrderResponse createOrder(TestOrderRequest request);
    TestOrderResponse getOrderById(Long id);
    List<TestOrderResponse> getTodaysOrders();
}
