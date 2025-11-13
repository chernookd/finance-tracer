package com.tracker.financetracker.dto.response;

import lombok.Builder;

@Builder
public record ApiErrorResponse(
        String exceptionName,
        String exceptionMessage,
        String code
) {
}