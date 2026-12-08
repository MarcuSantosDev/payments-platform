package com.paymentsplatform.domain.model;

import com.paymentsplatform.domain.enums.PaymentStatus;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "payment_attempts")
public class PaymentAttemptsEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "payment_id", nullable = false)
    private PaymentEntity payment;

    @Column(name = "attempt_number", nullable = false)
    private int attemptNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PaymentStatus status;

    @Column(length = 100)
    private String provider;

    @Column(name = "failure_code", length = 100)
    private String failureCode;

    protected PaymentAttemptsEntity() {
    }

    public PaymentAttemptsEntity(
            PaymentEntity payment,
            int attemptNumber,
            PaymentStatus status,
            String provider,
            String failureCode
    ) {
        this.id = UUID.randomUUID();
        this.payment = payment;
        this.attemptNumber = attemptNumber;
        this.status = status;
        this.provider = provider;
        this.failureCode = failureCode;
    }
}