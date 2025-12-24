package com.example.duplicatePayment.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class DuplicatePaymentResponse {
    private Long id;
    private BigDecimal amount;
    private String status;
    private LocalDateTime createdAt;
}
