package com.tracker.financetracker.controller;

import com.tracker.financetracker.controller.advice.ControllerAdviceAnnotation;
import com.tracker.financetracker.domain.service.interfaces.ScheduledPaymentService;
import com.tracker.financetracker.dto.ScheduledPaymentDto;
import com.tracker.financetracker.dto.request.ScheduledPaymentRequestDto;
import com.tracker.financetracker.security.userPrincipal.UserPrincipal;
import com.tracker.financetracker.utils.mappers.RequestDtoToDtoMapper;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@SecurityRequirement(name = "bearerAuth")
@RequestMapping("/scheduled")
@RequiredArgsConstructor
@Log4j2
@ControllerAdviceAnnotation
public class ScheduledPaymentController {
    private final ScheduledPaymentService scheduledPaymentService;

    @GetMapping("/all")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<List<ScheduledPaymentDto>> getAllScheduledPayments() {
        log.info("get all scheduled payments");
        List<ScheduledPaymentDto> scheduledPayments = scheduledPaymentService.getAllScheduledPayments();
        return ResponseEntity.ok(scheduledPayments);
    }

    @GetMapping("/find/{id}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<ScheduledPaymentDto> getScheduledPaymentById(@PathVariable Long id) {
        log.info("get scheduled payment: {}", id);
        ScheduledPaymentDto scheduledPayment = scheduledPaymentService.getScheduledPaymentById(id);
        return ResponseEntity.ok(scheduledPayment);
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<ScheduledPaymentDto> createScheduledPayment(@RequestBody ScheduledPaymentRequestDto scheduledPaymentRequestDto,
                                                                      @AuthenticationPrincipal UserPrincipal userPrincipal,
                                                                      @RequestParam("wallet_id") Long walletId) {
        log.info("create scheduled payment: {}", scheduledPaymentRequestDto.username());
        ScheduledPaymentDto createdScheduledPayment = scheduledPaymentService
                .createScheduledPayment(RequestDtoToDtoMapper.mapScheduledPaymentRequestDtoToDto(scheduledPaymentRequestDto),
                        userPrincipal.getUserId(),
                        walletId);

        return ResponseEntity.ok(createdScheduledPayment);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<ScheduledPaymentDto> updateScheduledPayment(@PathVariable Long id, @RequestBody ScheduledPaymentRequestDto scheduledPaymentRequestDto) {
        log.info("update scheduled payment: {}", scheduledPaymentRequestDto.username());
        ScheduledPaymentDto updatedScheduledPayment = scheduledPaymentService
                .updateScheduledPayment(id, RequestDtoToDtoMapper.mapScheduledPaymentRequestDtoToDto(scheduledPaymentRequestDto));

        return ResponseEntity.ok(updatedScheduledPayment);
    }

    @DeleteMapping("/remove/{id}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<Void> deleteScheduledPayment(@PathVariable Long id) {
        log.info("delete scheduled payment: {}", id);
        scheduledPaymentService.deleteScheduledPayment(id);
        return ResponseEntity.noContent().build();
    }
}



