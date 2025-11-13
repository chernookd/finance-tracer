package com.tracker.financetracker.domain.service.impl;

import com.tracker.financetracker.domain.entity.CategoryEntity;
import com.tracker.financetracker.domain.entity.ScheduledPaymentEntity;
import com.tracker.financetracker.domain.entity.UserEntity;
import com.tracker.financetracker.domain.entity.WalletEntity;
import com.tracker.financetracker.domain.repository.CategoryRepository;
import com.tracker.financetracker.domain.repository.ScheduledPaymentRepository;
import com.tracker.financetracker.domain.repository.UserRepository;
import com.tracker.financetracker.domain.repository.WalletRepository;
import com.tracker.financetracker.domain.service.interfaces.ScheduledPaymentService;
import com.tracker.financetracker.dto.ScheduledPaymentDto;
import com.tracker.financetracker.exceptions.NotFoundException;
import com.tracker.financetracker.utils.mappers.EntityToDtoMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ScheduledPaymentServiceImpl implements ScheduledPaymentService {

    private final ScheduledPaymentRepository scheduledPaymentRepository;

    private final UserRepository userRepository;

    private final WalletRepository walletRepository;

    private final CategoryRepository categoryRepository;


    @Override
    public List<ScheduledPaymentDto> getAllScheduledPayments() {
        List<ScheduledPaymentEntity> scheduledPayments = scheduledPaymentRepository.findAll();

        return scheduledPayments.stream()
                .map(EntityToDtoMapper::mapScheduledPaymentEntityToDto)
                .toList();
    }

    @Override
    public ScheduledPaymentDto getScheduledPaymentById(Long id) {
        ScheduledPaymentEntity paymentEntity = scheduledPaymentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Scheduled Payment not found with id: " + id));

        return EntityToDtoMapper.mapScheduledPaymentEntityToDto(paymentEntity);
    }

    @Override
    public ScheduledPaymentDto createScheduledPayment(ScheduledPaymentDto scheduledPaymentDto,
                                                      Long userId,
                                                      Long walletId) {
        String categoryName = scheduledPaymentDto.categoryName();
        ScheduledPaymentEntity paymentEntity = new ScheduledPaymentEntity();

        UserEntity userEntity = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + userId));
        CategoryEntity categoryEntity = categoryRepository.findByName(categoryName)
                .orElseThrow(()-> new NotFoundException("Category not found with name: " + categoryName));
        WalletEntity walletEntity = walletRepository.findById(walletId)
                .orElseThrow(() -> new NotFoundException("Wallet not found with id: " + walletId));



        paymentEntity.setPeriod(scheduledPaymentDto.period());
        paymentEntity.setDayOfFirstPayment(scheduledPaymentDto.dayOfFirstPayment());
        paymentEntity.setUserEntity(userEntity);
        paymentEntity.setCategoryEntity(categoryEntity);
        paymentEntity.setWalletEntity(walletEntity);

        ScheduledPaymentEntity savedPayment = scheduledPaymentRepository.save(paymentEntity);
        return EntityToDtoMapper.mapScheduledPaymentEntityToDto(savedPayment);

    }

    @Override
    public ScheduledPaymentDto updateScheduledPayment(Long id, ScheduledPaymentDto scheduledPaymentDto) {
        ScheduledPaymentEntity existingPayment = scheduledPaymentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Scheduled Payment not found with id: " + id));

        existingPayment.setPeriod(scheduledPaymentDto.period());
        existingPayment.setIsPayed(scheduledPaymentDto.isPayed());
        existingPayment.setDayOfFirstPayment(scheduledPaymentDto.dayOfFirstPayment());
        existingPayment.setCreatedAt(scheduledPaymentDto.createdAt());

        ScheduledPaymentEntity updatedPayment = scheduledPaymentRepository.save(existingPayment);
        return EntityToDtoMapper.mapScheduledPaymentEntityToDto(updatedPayment);
    }

    @Override
    public void deleteScheduledPayment(Long id) {
        if (!scheduledPaymentRepository.existsById(id)) {
            throw new NotFoundException("Scheduled Payment not found with id: " + id);
        }
        scheduledPaymentRepository.deleteById(id);
    }
}
