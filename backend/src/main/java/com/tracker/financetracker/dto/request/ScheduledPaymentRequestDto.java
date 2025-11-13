package com.tracker.financetracker.dto.request;

import java.time.OffsetDateTime;

public record ScheduledPaymentRequestDto(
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