package com.tracker.financetracker.domain.service.impl;

import com.tracker.financetracker.domain.entity.CategoryEntity;
import com.tracker.financetracker.domain.entity.OperationEntity;
import com.tracker.financetracker.domain.entity.WalletEntity;
import com.tracker.financetracker.domain.repository.CategoryRepository;
import com.tracker.financetracker.domain.repository.OperationRepository;
import com.tracker.financetracker.domain.repository.WalletRepository;
import com.tracker.financetracker.domain.service.interfaces.OperationService;
import com.tracker.financetracker.dto.OperationDto;
import com.tracker.financetracker.exceptions.NotFoundException;
import com.tracker.financetracker.utils.mappers.EntityToDtoMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OperationServiceImpl implements OperationService {
    private final OperationRepository operationRepository;

    private final CategoryRepository categoryRepository;

    private final WalletRepository walletRepository;

    @Override
    public List<OperationDto> getAllOperations() {
        List<OperationEntity> operationEntities = operationRepository.findAll();

        return operationEntities.stream()
                .map(EntityToDtoMapper::mapOperationEntityToDto)
                .toList();
    }

    @Override
    public OperationDto getOperationById(Long id) {
        OperationEntity operationEntity = operationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Operation not found with id: " + id));

        return EntityToDtoMapper.mapOperationEntityToDto(operationEntity);
    }

    @Override
    public OperationDto createOperation(OperationDto operationDto, Long walletId) {
        OperationEntity operationEntity = new OperationEntity();
        String categoryName = operationDto.categoryName();

        WalletEntity walletEntity = walletRepository.findById(walletId)
                .orElseThrow(() -> new NotFoundException("Wallet not found with id: " + walletId));

        CategoryEntity categoryEntity = categoryRepository.findByName(categoryName)
                .orElseThrow(() -> new NotFoundException("Category not found with name: " + categoryName));


        operationEntity.setCreatedAt(operationDto.createdAt());
        operationEntity.setAmount(operationDto.amount());
        operationEntity.setIsIncome(operationDto.isIncome());
        operationEntity.setDescription(operationDto.description());
        operationEntity.setCategoryEntity(categoryEntity);
        operationEntity.setWalletEntity(walletEntity);

        OperationEntity savedOperation = operationRepository.save(operationEntity);
        return EntityToDtoMapper.mapOperationEntityToDto(savedOperation);
    }

    @Override
    public OperationDto updateOperation(Long id, OperationDto operationDto) {
        OperationEntity existingOperation = operationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Operation not found with id: " + id));

        existingOperation.setAmount(operationDto.amount());
        existingOperation.setIsIncome(operationDto.isIncome());
        existingOperation.setDescription(operationDto.description());
        existingOperation.setCreatedAt(operationDto.createdAt());

        OperationEntity updatedOperation = operationRepository.save(existingOperation);
        return EntityToDtoMapper.mapOperationEntityToDto(updatedOperation);
    }

    @Override
    public void deleteOperation(Long id) {
        if (!operationRepository.existsById(id)) {
            throw new NotFoundException("Operation not found with id: " + id);
        }
        operationRepository.deleteById(id);
    }
}
