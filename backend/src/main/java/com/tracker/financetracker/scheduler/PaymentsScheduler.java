package com.tracker.financetracker.scheduler;

import com.tracker.financetracker.dto.ScheduledPaymentDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Log4j2
public class PaymentsScheduler {
    private final PaymentsFinderService paymentsFinderService;
    private final PaymentsSenderService paymentsSenderService;

    @Scheduled(fixedDelayString = "#{scheduler.interval()}")
    public void schedule() {
        int currentDay = OffsetDateTime.now(ZoneOffset.UTC).getDayOfMonth();

        Map<String, List<ScheduledPaymentDto>> paymentsToNotify = paymentsFinderService.getUpdates(currentDay);

        for (var paymentEntry : paymentsToNotify.entrySet()) {
            paymentsSenderService.sendPaymentNotification(paymentEntry.getKey(), paymentEntry.getValue());
        }
    }
}
