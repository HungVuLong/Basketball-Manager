package com.basketballmanager.payment.controller;

import com.basketballmanager.payment.dto.OutstandingFeesResponse;
import com.basketballmanager.payment.dto.PaymentRequest;
import com.basketballmanager.payment.dto.PaymentResponse;
import com.basketballmanager.payment.service.PaymentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Payment REST API.
 */
@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> create(@Valid @RequestBody PaymentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.create(request));
    }

    @GetMapping
    public ResponseEntity<Page<PaymentResponse>> list(Pageable pageable) {
        return ResponseEntity.ok(paymentService.list(pageable));
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<List<PaymentResponse>> studentHistory(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.studentHistory(id));
    }

    @GetMapping("/outstanding")
    public ResponseEntity<OutstandingFeesResponse> outstanding() {
        return ResponseEntity.ok(paymentService.outstanding());
    }
}
