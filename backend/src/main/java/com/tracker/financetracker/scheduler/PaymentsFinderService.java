package com.tracker.financetracker.scheduler;

import com.tracker.financetracker.domain.entity.ScheduledPaymentEntity;
import com.tracker.financetracker.domain.repository.ScheduledPaymentRepository;
import com.tracker.financetracker.dto.ScheduledPaymentDto;
import com.tracker.financetracker.utils.mappers.EntityToDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PaymentsFinderService {
    private final ScheduledPaymentRepository scheduledPaymentRepository;

    public Map<String, List<ScheduledPaymentDto>> getUpdates(int dayOfMonth) {
        List<ScheduledPaymentEntity> payments = scheduledPaymentRepository.findScheduledPaymentsDueForNotification(dayOfMonth);

        Map<String, List<ScheduledPaymentDto>> paymentDtoMap = new HashMap<>();

        for (ScheduledPaymentEntity payment : payments) {
            ScheduledPaymentDto dto = EntityToDtoMapper.mapScheduledPaymentEntityToDto(payment);
            String userEmail = payment.getUserEntity().getEmail();

            paymentDtoMap.computeIfAbsent(userEmail, k -> new ArrayList<>()).add(dto);
        }

        return paymentDtoMap;
    }
}
