package com.example.duplicatePayment.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table (name = "payments", uniqueConstraints = @UniqueConstraint(columnNames = "idempotencyKeys"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DuplicatePayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String idempotencyKey;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}
