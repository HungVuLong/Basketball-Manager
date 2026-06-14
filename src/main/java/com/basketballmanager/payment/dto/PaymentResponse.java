package com.basketballmanager.payment.dto;

import com.basketballmanager.payment.domain.PaymentStatus;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Payment API response.
 */
public record PaymentResponse(
        Long id,
        Long studentId,
        String studentName,
        BigDecimal amount,
        LocalDate paymentDate,
        PaymentStatus status
) {
}
