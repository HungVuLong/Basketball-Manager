package com.basketballmanager.payment.dto;

import java.math.BigDecimal;

/**
 * Outstanding fee aggregate response.
 */
public record OutstandingFeesResponse(BigDecimal totalPending, BigDecimal totalOverdue) {
}
