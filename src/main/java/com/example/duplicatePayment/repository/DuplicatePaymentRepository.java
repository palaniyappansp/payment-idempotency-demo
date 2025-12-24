package com.example.duplicatePayment.repository;

import com.example.duplicatePayment.entity.DuplicatePayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DuplicatePaymentRepository extends JpaRepository<DuplicatePayment, Long> {
    Optional<DuplicatePayment> findByIdempotencyKey(String idempotencyKey);
}
