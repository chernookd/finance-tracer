package com.tracker.financetracker.service;

import com.tracker.financetracker.domain.entity.CategoryEntity;
import com.tracker.financetracker.domain.entity.ScheduledPaymentEntity;
import com.tracker.financetracker.domain.entity.UserEntity;
import com.tracker.financetracker.domain.entity.WalletEntity;
import com.tracker.financetracker.domain.repository.CategoryRepository;
import com.tracker.financetracker.domain.repository.ScheduledPaymentRepository;
import com.tracker.financetracker.domain.repository.UserRepository;
import com.tracker.financetracker.domain.repository.WalletRepository;
import com.tracker.financetracker.domain.service.impl.ScheduledPaymentServiceImpl;
import com.tracker.financetracker.dto.ScheduledPaymentDto;
import com.tracker.financetracker.exceptions.NotFoundException;
import com.tracker.financetracker.utils.mappers.EntityToDtoMapper;
import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ScheduledPaymentServiceImplTest {

    private ScheduledPaymentRepository scheduledPaymentRepository;
    private UserRepository userRepository;
    private WalletRepository walletRepository;
    private CategoryRepository categoryRepository;
    private ScheduledPaymentServiceImpl scheduledPaymentService;
    private MockedStatic<EntityToDtoMapper> mockedStatic;

    @BeforeEach
    void setUp() {
        scheduledPaymentRepository = mock(ScheduledPaymentRepository.class);
        userRepository = mock(UserRepository.class);
        walletRepository = mock(WalletRepository.class);
        categoryRepository = mock(CategoryRepository.class);
        scheduledPaymentService = new ScheduledPaymentServiceImpl(scheduledPaymentRepository, userRepository, walletRepository, categoryRepository);
        mockedStatic = mockStatic(EntityToDtoMapper.class);
    }

    @AfterEach
    void tearDown() {
        mockedStatic.close();
    }

    @Test
    void getAllScheduledPayments_ShouldReturnListOfScheduledPaymentDtos() {
        var scheduledPaymentEntity = new ScheduledPaymentEntity();
        when(scheduledPaymentRepository.findAll()).thenReturn(List.of(scheduledPaymentEntity));
        var scheduledPaymentDto = new ScheduledPaymentDto(1L, "User", "Wallet", "Category", (short) 1, (short) 30, false, OffsetDateTime.now());
        mockedStatic.when(() -> EntityToDtoMapper.mapScheduledPaymentEntityToDto(scheduledPaymentEntity)).thenReturn(scheduledPaymentDto);
        var result = scheduledPaymentService.getAllScheduledPayments();
        assertEquals(1, result.size());
        assertEquals(scheduledPaymentDto, result.get(0));
    }

    @Test
    void getScheduledPaymentById_ShouldReturnScheduledPaymentDto() {
        var scheduledPaymentEntity = new ScheduledPaymentEntity();
        when(scheduledPaymentRepository.findById(1L)).thenReturn(Optional.of(scheduledPaymentEntity));
        var scheduledPaymentDto = new ScheduledPaymentDto(1L, "User", "Wallet", "Category", (short) 1, (short) 30, false, OffsetDateTime.now());
        mockedStatic.when(() -> EntityToDtoMapper.mapScheduledPaymentEntityToDto(scheduledPaymentEntity)).thenReturn(scheduledPaymentDto);
        var result = scheduledPaymentService.getScheduledPaymentById(1L);
        assertEquals(scheduledPaymentDto, result);
    }

    @Test
    void getScheduledPaymentById_ShouldThrowException_WhenNotFound() {
        when(scheduledPaymentRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> scheduledPaymentService.getScheduledPaymentById(1L));
    }

    @Test
    void createScheduledPayment_ShouldSaveAndReturnScheduledPaymentDto() {
        var userEntity = new UserEntity();
        var walletEntity = new WalletEntity();
        var categoryEntity = new CategoryEntity();
        var scheduledPaymentEntity = new ScheduledPaymentEntity();
        var savedScheduledPaymentEntity = new ScheduledPaymentEntity();
        var scheduledPaymentDto = new ScheduledPaymentDto(1L, "User", "Wallet", "Category", (short) 1, (short) 30, false, OffsetDateTime.now());
        when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));
        when(walletRepository.findById(1L)).thenReturn(Optional.of(walletEntity));
        when(categoryRepository.findByName("Category")).thenReturn(Optional.of(categoryEntity));
        when(scheduledPaymentRepository.save(any(ScheduledPaymentEntity.class))).thenReturn(savedScheduledPaymentEntity);
        mockedStatic.when(() -> EntityToDtoMapper.mapScheduledPaymentEntityToDto(savedScheduledPaymentEntity)).thenReturn(scheduledPaymentDto);
        var result = scheduledPaymentService.createScheduledPayment(scheduledPaymentDto, 1L, 1L);
        assertEquals(scheduledPaymentDto, result);
    }

    @Test
    void createScheduledPayment_ShouldThrowException_WhenUserNotFound() {
        var scheduledPaymentDto = new ScheduledPaymentDto(1L, "User", "Wallet", "Category", (short) 1, (short) 30, false, OffsetDateTime.now());
        when(userRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> scheduledPaymentService.createScheduledPayment(scheduledPaymentDto, 1L, 1L));
    }

    @Test
    void createScheduledPayment_ShouldThrowException_WhenWalletNotFound() {
        var scheduledPaymentDto = new ScheduledPaymentDto(1L, "User", "Wallet", "Category", (short) 1, (short) 30, false, OffsetDateTime.now());
        var userEntity = new UserEntity();
        when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));
        when(walletRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> scheduledPaymentService.createScheduledPayment(scheduledPaymentDto, 1L, 1L));
    }

    @Test
    void updateScheduledPayment_ShouldUpdateAndReturnScheduledPaymentDto() {
        var scheduledPaymentEntity = new ScheduledPaymentEntity();
        var updatedScheduledPaymentEntity = new ScheduledPaymentEntity();
        var scheduledPaymentDto = new ScheduledPaymentDto(1L, "User", "Wallet", "Category", (short) 1, (short) 30, true, OffsetDateTime.now());
        when(scheduledPaymentRepository.findById(1L)).thenReturn(Optional.of(scheduledPaymentEntity));
        when(scheduledPaymentRepository.save(scheduledPaymentEntity)).thenReturn(updatedScheduledPaymentEntity);
        mockedStatic.when(() -> EntityToDtoMapper.mapScheduledPaymentEntityToDto(updatedScheduledPaymentEntity)).thenReturn(scheduledPaymentDto);
        var result = scheduledPaymentService.updateScheduledPayment(1L, scheduledPaymentDto);
        assertEquals(scheduledPaymentDto, result);
    }

    @Test
    void deleteScheduledPayment_ShouldDeletePayment() {
        when(scheduledPaymentRepository.existsById(1L)).thenReturn(true);
        scheduledPaymentService.deleteScheduledPayment(1L);
        verify(scheduledPaymentRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteScheduledPayment_ShouldThrowException_WhenNotFound() {
        when(scheduledPaymentRepository.existsById(1L)).thenReturn(false);
        assertThrows(NotFoundException.class, () -> scheduledPaymentService.deleteScheduledPayment(1L));
    }
}
