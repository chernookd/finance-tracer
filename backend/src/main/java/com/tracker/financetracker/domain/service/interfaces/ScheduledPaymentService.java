package com.tracker.financetracker.domain.service.interfaces;

import com.tracker.financetracker.dto.ScheduledPaymentDto;

import java.util.List;

public interface ScheduledPaymentService {

    List<ScheduledPaymentDto> getAllScheduledPayments();

    ScheduledPaymentDto getScheduledPaymentById(Long id);

    ScheduledPaymentDto createScheduledPayment(ScheduledPaymentDto scheduledPaymentDto,
                                               Long userId,
                                               Long walletId);

    ScheduledPaymentDto updateScheduledPayment(Long id, ScheduledPaymentDto scheduledPaymentDto);

    void deleteScheduledPayment(Long id);
}
