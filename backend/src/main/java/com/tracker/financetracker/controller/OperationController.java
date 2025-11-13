package com.tracker.financetracker.controller;

import com.tracker.financetracker.controller.advice.ControllerAdviceAnnotation;
import com.tracker.financetracker.domain.service.interfaces.OperationService;
import com.tracker.financetracker.dto.OperationDto;
import com.tracker.financetracker.dto.request.OperationRequestDto;
import com.tracker.financetracker.utils.mappers.RequestDtoToDtoMapper;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@SecurityRequirement(name = "bearerAuth")
@RequestMapping("/operations")
@RequiredArgsConstructor
@Log4j2
@ControllerAdviceAnnotation
public class OperationController {
    private final OperationService operationService;

    @GetMapping("/all")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<List<OperationDto>> getAllOperations() {
        log.info("get all operations");
        List<OperationDto> operations = operationService.getAllOperations();
        return ResponseEntity.ok(operations);
    }

    @GetMapping("/find/{id}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<OperationDto> getOperationById(@PathVariable Long id) {
        log.info("get operations: {}", id);
        OperationDto operation = operationService.getOperationById(id);
        return ResponseEntity.ok(operation);
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<OperationDto> createOperation(@RequestBody OperationDto operationDto,
                                                        @RequestParam("wallet_id") Long walletId) {

        log.info("create operation on wallet: {}", operationDto.walletName());

        OperationDto createdOperation = operationService.createOperation(operationDto, walletId);

        return ResponseEntity.ok(createdOperation);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<OperationDto> updateOperation(@PathVariable Long id,
                                                        @RequestBody OperationRequestDto operationRequestDto) {
        log.info("update operation: {}", id);
        OperationDto updatedOperation = operationService.updateOperation(id, RequestDtoToDtoMapper.mapOperationRequestDtoToDto(operationRequestDto));
        return ResponseEntity.ok(updatedOperation);
    }

    @DeleteMapping("/remove/{id}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<Void> deleteOperation(@PathVariable Long id) {
        log.info("remove operation: {}", id);
        operationService.deleteOperation(id);
        return ResponseEntity.noContent().build();
    }
}

