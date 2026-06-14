package com.basketballmanager.payment.dto;

import com.basketballmanager.payment.domain.PaymentStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Payment create payload.
 */
public record PaymentRequest(
        @NotNull Long studentId,
        @NotNull @DecimalMin("0.01") BigDecimal amount,
        @NotNull LocalDate paymentDate,
        @NotNull PaymentStatus status
) {
}
