package com.tracker.financetracker.domain.service.interfaces;

import com.tracker.financetracker.dto.OperationDto;

import java.util.List;

public interface OperationService {

    List<OperationDto> getAllOperations();

    OperationDto getOperationById(Long id);

    OperationDto createOperation(OperationDto operationDto, Long walletId);

    OperationDto updateOperation(Long id, OperationDto operationDto);

    void deleteOperation(Long id);
}

