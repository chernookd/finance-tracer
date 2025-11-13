package com.tracker.financetracker.dto;

import com.tracker.financetracker.domain.enums.CategoryType;

public record CategoryDto(CategoryType categoryType, String name) {
}