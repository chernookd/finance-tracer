package com.tracker.financetracker.dto.request;

import com.tracker.financetracker.domain.enums.CategoryType;

public record CategoryRequestDto(String name, CategoryType categoryType) {
}
