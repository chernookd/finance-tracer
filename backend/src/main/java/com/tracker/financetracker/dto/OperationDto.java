package com.tracker.financetracker.dto;

import java.time.OffsetDateTime;

public record OperationDto(
        Long amount,
        Boolean isIncome,
        String walletName,
        String categoryName,
        String description,
        OffsetDateTime createdAt
) {}
