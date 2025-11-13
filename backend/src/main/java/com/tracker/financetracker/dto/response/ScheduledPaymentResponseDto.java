package com.tracker.financetracker.dto.response;

import java.time.OffsetDateTime;

public record ScheduledPaymentResponseDto(
        String username,
        String walletName,
        String categoryName,
        Short dayOfFirstPayment,
        Short period,
        Boolean isPayed,
        OffsetDateTime createdAt
) {

    public ScheduledPaymentResponseDto(String username, String walletName, String categoryName, Short dayOfFirstPayment, Short period, OffsetDateTime createdAt) {
        this(username, walletName, categoryName, dayOfFirstPayment, period, false, createdAt);
    }
}