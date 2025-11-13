package com.tracker.financetracker.controller;


import com.tracker.financetracker.controller.advice.ControllerAdviceAnnotation;
import com.tracker.financetracker.domain.service.interfaces.WalletService;
import com.tracker.financetracker.dto.OperationDto;
import com.tracker.financetracker.dto.WalletDto;
import com.tracker.financetracker.dto.request.WalletRequestDto;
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
@RequestMapping("/wallets")
@RequiredArgsConstructor
@Log4j2
@ControllerAdviceAnnotation
public class WalletController {
    private final WalletService walletService;

    @GetMapping("/all")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<List<WalletDto>> getAllWallets() {
        log.info("get all users");
        List<WalletDto> wallets = walletService.getAllWallets();
        return ResponseEntity.ok(wallets);
    }

    @GetMapping("/find/{id}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<WalletDto> getWalletById(@PathVariable Long id) {
        log.info("get wallet: {}", id);
        WalletDto wallet = walletService.getWalletById(id);
        return ResponseEntity.ok(wallet);
    }

    @GetMapping("/find/{id}/operations")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<List<OperationDto>> getWalletOperations(@PathVariable Long id) {
        log.info("get wallet: {} operations", id);
        return ResponseEntity.ok(walletService.getWalletOperations(id));
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<WalletDto> createWallet(@RequestBody WalletRequestDto walletRequestDto,
                                                  @RequestParam("user_id") Long userId) {
        log.info("create wallet: {}", walletRequestDto.name());
        WalletDto createdWallet = walletService.createWallet(RequestDtoToDtoMapper
                .mapWalletRequestDtoToDto(walletRequestDto), userId);

        return ResponseEntity.ok(createdWallet);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<WalletDto> updateWallet(@PathVariable Long id, @RequestBody WalletRequestDto walletRequestDto) {
        log.info("update wallet: {}", id);
        WalletDto updatedWallet = walletService.updateWallet(id, RequestDtoToDtoMapper.mapWalletRequestDtoToDto(walletRequestDto));
        return ResponseEntity.ok(updatedWallet);
    }

    @DeleteMapping("/remove/{id}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<Void> deleteWallet(@PathVariable Long id) {
        log.info("delete wallet: {}", id);
        walletService.deleteWallet(id);
        return ResponseEntity.noContent().build();
    }
}
