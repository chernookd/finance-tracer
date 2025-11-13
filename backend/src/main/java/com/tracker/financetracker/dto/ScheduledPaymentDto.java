package com.tracker.financetracker.dto;

import java.time.OffsetDateTime;

public record ScheduledPaymentDto(
        Long id,
        String username,
        String walletName,
        String categoryName,
        Short dayOfFirstPayment,
        Short period,
        Boolean isPayed,
        OffsetDateTime createdAt
) {
}