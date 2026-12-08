package com.paymentsplatform.domain.model;

import com.paymentsplatform.domain.enums.Currency;
import com.paymentsplatform.domain.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "payments")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PaymentEntity {

    @Id
    private UUID id;

    @Column(name = "order_id", nullable = false)
    private UUID orderId;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 3)
    private Currency currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PaymentStatus status;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(
            name = "idempotency_key",
            nullable = false,
            unique = true,
            length = 100
    )
    private String idempotencyKey;

    public PaymentEntity(
            UUID orderId,
            BigDecimal amount,
            Currency currency,
            String idempotencyKey
    ) {
        if (orderId == null) {
            throw new IllegalArgumentException("Order ID is required");
        }

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Payment amount must be greater than zero"
            );
        }

        if (currency == null) {
            throw new IllegalArgumentException("Currency is required");
        }

        if (idempotencyKey == null || idempotencyKey.isBlank()
                || idempotencyKey.length() > 100) {
            throw new IllegalArgumentException("Invalid idempotency key");
        }

        this.id = UUID.randomUUID();
        this.orderId = orderId;
        this.amount = amount;
        this.currency = currency;
        this.status = PaymentStatus.CREATED;
        this.idempotencyKey = idempotencyKey;
    }

    private void changeStatus(PaymentStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException(
                    "New payment status is required"
            );
        }

        // Verifica se a mudança de status é válida
        boolean valid = switch (this.status) {
            case CREATED ->
                    newStatus == PaymentStatus.FRAUD_CHECK
                            || newStatus == PaymentStatus.CANCELLED;

            case FRAUD_CHECK ->
                    newStatus == PaymentStatus.PAID
                            || newStatus == PaymentStatus.REJECTED
                            || newStatus == PaymentStatus.CANCELLED;

            case PAID, REJECTED, CANCELLED -> false;
        };

        if (!valid) {
            throw new IllegalStateException(
                    "Invalid payment status transition: "
                            + this.status + " -> " + newStatus
            );
        }

        this.status = newStatus;
    }

    public void startFraudCheck() {
        changeStatus(PaymentStatus.FRAUD_CHECK);
    }

    public void approve() {
        changeStatus(PaymentStatus.PAID);
    }

    public void reject() {
        changeStatus(PaymentStatus.REJECTED);
    }

    public void cancel() {
        changeStatus(PaymentStatus.CANCELLED);
    }
}