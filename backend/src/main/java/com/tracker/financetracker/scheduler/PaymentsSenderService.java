package com.tracker.financetracker.scheduler;

import com.tracker.financetracker.dto.ScheduledPaymentDto;
import com.tracker.financetracker.email.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Log4j2
public class PaymentsSenderService {
    private final EmailService emailService;

    public void sendPaymentNotification(String email, List<ScheduledPaymentDto> scheduledPaymentDtoes) {
        String subject = "Напоминание об оплате!";
        StringBuilder text = new StringBuilder("Добрый день, " + scheduledPaymentDtoes.getFirst().username() + "!\n");

        for (var payment : scheduledPaymentDtoes) {
            text.append("По данному кошельку: ").append(payment.walletName()).append("\n");
            text.append("Сегодня необходимо провести оплату по категории: ").append(payment.categoryName()).append("\n");
        }

        text.append("\n");
        text.append("С уважением, команда FinanceTracker");

        emailService.sendEmail(email, subject, text.toString());
    }
}
