package com.tracker.financetracker.dto.response;

import java.time.OffsetDateTime;

public record OperationResponseDto(
        Long amount,
        Boolean isIncome,
        String walletName,
        String categoryName,
        String description,
        OffsetDateTime createdAt
) {}