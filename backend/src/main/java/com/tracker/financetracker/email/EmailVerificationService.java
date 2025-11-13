package com.tracker.financetracker.email;

import com.tracker.financetracker.domain.entity.CodeEntity;
import com.tracker.financetracker.domain.entity.UserEntity;
import com.tracker.financetracker.domain.repository.CodeEntityRepository;
import com.tracker.financetracker.domain.repository.UserRepository;
import com.tracker.financetracker.exceptions.NotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.IntStream;

@Service
@RequiredArgsConstructor
public class EmailVerificationService {
    private final EmailService emailService;
    private final CodeEntityRepository codeEntityRepository;
    private final UserRepository userRepository;

    @Transactional
    public boolean compareCode(Long userId, String code) {
        var user = userRepository.findById(userId).get();

        return user.getCodeEntities().stream()
                .map(CodeEntity::getCode)
                .map(String::valueOf)
                .anyMatch(codeInDb -> codeInDb.equals(code));
    }

    @Transactional
    public void sendCode(Long userId) {
        int code = generateCode();
        var user = userRepository.findById(userId).get();
        saveInDb(code, user);
        try {
            emailService.sendEmail(user.getEmail(),
                    "Finance Tracker. Подтвердите регистрацию!",
                    "Код подтверждения почты: " + code);
        } catch (Exception e) {
            throw new NotFoundException("Неверная почта");
        }
    }

    private void saveInDb(int code, UserEntity userEntity) {
        var codeEntity = new CodeEntity();
        codeEntity.setCode(code);
        codeEntity.setUserEntity(userEntity);
        codeEntityRepository.save(codeEntity);
    }

    private int generateCode() {
        StringBuilder code = new StringBuilder();

        IntStream.range(0, 6).forEach(i -> code.append(ThreadLocalRandom.current().nextInt(1, 10)));

        return Integer.parseInt(code.toString());
    }
}
