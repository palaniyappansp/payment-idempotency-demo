package com.example.duplicatePayment.service;

import com.example.duplicatePayment.entity.DuplicatePayment;
import com.example.duplicatePayment.repository.DuplicatePaymentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class DuplicatePaymentService {

    private final DuplicatePaymentRepository duplicatePaymentRepository;

    @Transactional
    public DuplicatePayment processPayment (String idempotencyKey, BigDecimal amount) {
        log.info("Processing payment with idempotencyKey={}", idempotencyKey);

        Optional<DuplicatePayment> existingPayment = duplicatePaymentRepository.findByIdempotencyKey(idempotencyKey);

        if (existingPayment.isPresent()) {
            log.warn("Duplicate payment attempt detected for key={}", idempotencyKey);
            return existingPayment.get();
        }

        DuplicatePayment payment = DuplicatePayment.builder()
                .amount(amount)
                .status("SUCCESS")
                .idempotencyKey(idempotencyKey)
                .createdAt(LocalDateTime.now())
                .build();

        DuplicatePayment saved = duplicatePaymentRepository.save(payment);
        log.info("Payment saved with id={}", idempotencyKey);

        return saved;
    }

}
