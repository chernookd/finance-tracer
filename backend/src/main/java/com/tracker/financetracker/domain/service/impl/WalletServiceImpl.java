package com.tracker.financetracker.domain.service.impl;

import com.tracker.financetracker.domain.entity.UserEntity;
import com.tracker.financetracker.domain.entity.WalletEntity;
import com.tracker.financetracker.domain.repository.UserRepository;
import com.tracker.financetracker.domain.repository.WalletRepository;
import com.tracker.financetracker.domain.service.interfaces.WalletService;
import com.tracker.financetracker.dto.OperationDto;
import com.tracker.financetracker.dto.WalletDto;
import com.tracker.financetracker.exceptions.NotFoundException;
import com.tracker.financetracker.utils.mappers.EntityToDtoMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {
    private final WalletRepository walletRepository;
    private final UserRepository userRepository;

    @Override
    public List<WalletDto> getAllWallets() {
        List<WalletEntity> wallets = walletRepository.findAll();
        return wallets.stream()
                .map(EntityToDtoMapper::mapWalletEntityToDto)
                .toList();
    }

    @Override
    public WalletDto getWalletById(Long id) {
        WalletEntity walletEntity = walletRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Wallet not found with id: " + id));
        return EntityToDtoMapper.mapWalletEntityToDto(walletEntity);
    }

    @Override
    public List<OperationDto> getWalletOperations(Long id) {
        WalletEntity walletEntity = walletRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Wallet not found with id: " + id));

        return walletEntity.getOperationEntities().stream()
                .map(EntityToDtoMapper::mapOperationEntityToDto)
                .toList();

    }

    @Override
    public WalletDto createWallet(WalletDto walletDto, Long userId) {
        WalletEntity walletEntity = new WalletEntity();
        UserEntity userEntity = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not fount with id: " + userId));

        walletEntity.setName(walletDto.name());
        walletEntity.setBalance(walletDto.balance());
        walletEntity.setCountOfOperation(walletDto.countOfOperation());
        walletEntity.setExpenses(walletDto.expenses());
        walletEntity.setUserEntity(userEntity);

        WalletEntity savedWallet = walletRepository.save(walletEntity);

        return EntityToDtoMapper.mapWalletEntityToDto(savedWallet);
    }

    @Override
    @Transactional
    public WalletDto updateWallet(Long id, WalletDto walletDto) {
        WalletEntity existingWallet = walletRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Wallet not found with id: " + id));

        existingWallet.setName(walletDto.name());
        existingWallet.setBalance(walletDto.balance());
        existingWallet.setCountOfOperation(walletDto.countOfOperation());
        existingWallet.setExpenses(walletDto.expenses());

        WalletEntity updatedWallet = walletRepository.save(existingWallet);
        return EntityToDtoMapper.mapWalletEntityToDto(updatedWallet);
    }

    @Override
    public void deleteWallet(Long id) {
        if (!walletRepository.existsById(id)) {
            throw new NotFoundException("Wallet not found with id: " + id);
        }
        walletRepository.deleteById(id);
    }

   /* @Override
    public List<OperationDto> getWalletOperations(Long walletId) {
        WalletEntity walletEntity = walletRepository.findById(walletId)
                .orElseThrow(() -> new NotFoundException("Wallet not found"));

        return walletEntity.getOperationEntities().stream()
                .map(EntityToDtoMapper::mapOperationEntityToDto)
                .toList();
    }*/
}

