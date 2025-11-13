package com.tracker.financetracker.dto.response;


public record WalletResponseDto(Long id, String username, Long balance, Long expenses, String name, Long countOfOperation) {
}