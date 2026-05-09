package com.pathology.controller;

import com.pathology.dto.request.TestOrderRequest;
import com.pathology.dto.response.TestOrderResponse;
import com.pathology.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<TestOrderResponse> createOrder(@Valid @RequestBody TestOrderRequest request) {
        return new ResponseEntity<>(orderService.createOrder(request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TestOrderResponse> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @GetMapping("/today")
    public ResponseEntity<List<TestOrderResponse>> getTodaysOrders() {
        return ResponseEntity.ok(orderService.getTodaysOrders());
    }
}
