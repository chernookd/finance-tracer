package com.tracker.financetracker.domain.service.interfaces;

import com.tracker.financetracker.dto.OperationDto;
import com.tracker.financetracker.dto.WalletDto;

import java.util.List;

public interface WalletService {

    List<WalletDto> getAllWallets();

    WalletDto getWalletById(Long id);

    List<OperationDto> getWalletOperations(Long id);

    WalletDto createWallet(WalletDto walletDto, Long userId);

    WalletDto updateWallet(Long id, WalletDto walletDto);

    void deleteWallet(Long id);
}
