package com.example.duplicatePayment.controller;

import com.example.duplicatePayment.entity.DuplicatePayment;
import com.example.duplicatePayment.service.DuplicatePaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@Slf4j
public class DuplicatePaymentController {

    private final DuplicatePaymentService duplicatePaymentService;

    @PostMapping
    public ResponseEntity<DuplicatePayment> makePayment (@RequestHeader("Idempotency-Key") String idempotencyKey, @RequestParam BigDecimal amount) {
        log.info("Received payment request");

        DuplicatePayment payment = duplicatePaymentService.processPayment(idempotencyKey,amount);
        return ResponseEntity.ok(payment);
    }
}
