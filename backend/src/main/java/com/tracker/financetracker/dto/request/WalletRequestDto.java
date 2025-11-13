package com.tracker.financetracker.dto.request;


public record WalletRequestDto(Long id, String username, Long balance, Long expenses, String name, Long countOfOperation) {
}

