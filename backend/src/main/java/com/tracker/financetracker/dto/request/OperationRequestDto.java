package com.tracker.financetracker.dto.request;

import java.time.OffsetDateTime;

public record OperationRequestDto(
        Long amount,
        Boolean isIncome,
        String walletName,
        String categoryName,
        String description,
        OffsetDateTime createdAt
) {}