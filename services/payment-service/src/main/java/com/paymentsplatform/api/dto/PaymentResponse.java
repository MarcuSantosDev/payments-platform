package com.paymentsplatform.api.dto;

import com.paymentsplatform.domain.enums.Currency;
import com.paymentsplatform.domain.enums.PaymentStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record PaymentResponse(
        UUID id,
        UUID orderId,
        BigDecimal amount,
        PaymentStatus status,
        Currency currency,
        Instant createdAt
) {
}