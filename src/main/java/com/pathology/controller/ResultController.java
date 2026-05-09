package com.pathology.controller;

import com.pathology.dto.request.ResultEntryRequest;
import com.pathology.dto.response.ResultEntryResponse;
import com.pathology.service.ResultService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/results")
@RequiredArgsConstructor
public class ResultController {

    private final ResultService resultService;

    @PutMapping
    public ResponseEntity<ResultEntryResponse> saveResult(@Valid @RequestBody ResultEntryRequest request) {
        return ResponseEntity.ok(resultService.saveResult(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResultEntryResponse> getResultById(@PathVariable Long id) {
        return ResponseEntity.ok(resultService.getResultById(id));
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<ResultEntryResponse> getResultByOrderId(@PathVariable Long orderId) {
        return ResponseEntity.ok(resultService.getResultByOrderId(orderId));
    }

    @GetMapping("/completed")
    public ResponseEntity<List<ResultEntryResponse>> getCompletedReports() {
        return ResponseEntity.ok(resultService.getCompletedReports());
    }

    @GetMapping("/pending")
    public ResponseEntity<List<ResultEntryResponse>> getPendingReports() {
        return ResponseEntity.ok(resultService.getPendingReports());
    }
}
