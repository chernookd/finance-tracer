package com.tracker.financetracker.dto;

public record WalletDto(Long id, String username, Long balance, Long expenses, String name, Long countOfOperation) {
}
