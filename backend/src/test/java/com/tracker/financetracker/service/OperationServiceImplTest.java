package com.tracker.financetracker.service;

import com.tracker.financetracker.domain.entity.CategoryEntity;
import com.tracker.financetracker.domain.entity.OperationEntity;
import com.tracker.financetracker.domain.entity.WalletEntity;
import com.tracker.financetracker.domain.repository.CategoryRepository;
import com.tracker.financetracker.domain.repository.OperationRepository;
import com.tracker.financetracker.domain.repository.WalletRepository;
import com.tracker.financetracker.domain.service.impl.OperationServiceImpl;
import com.tracker.financetracker.dto.OperationDto;
import com.tracker.financetracker.exceptions.NotFoundException;
import com.tracker.financetracker.utils.mappers.EntityToDtoMapper;
import org.junit.jupiter.api.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.MockitoAnnotations;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OperationServiceImplTest {

    @Mock
    private OperationRepository operationRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private WalletRepository walletRepository;

    @InjectMocks
    private OperationServiceImpl operationService;

    private MockedStatic<EntityToDtoMapper> mockedStatic;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockedStatic = mockStatic(EntityToDtoMapper.class);
    }

    @AfterEach
    void tearDown() {
        mockedStatic.close();
    }

    @Test
    void getAllOperations_ShouldReturnListOfOperationDtos() {
        var operationEntity = new OperationEntity();
        when(operationRepository.findAll()).thenReturn(List.of(operationEntity));
        var operationDto = new OperationDto(100L, true, "Wallet", "Category", "Test", OffsetDateTime.now());
        mockedStatic.when(() -> EntityToDtoMapper.mapOperationEntityToDto(operationEntity)).thenReturn(operationDto);
        var result = operationService.getAllOperations();
        assertEquals(1, result.size());
        assertEquals(operationDto, result.get(0));
    }

    @Test
    void getOperationById_ShouldReturnOperationDto() {
        var operationEntity = new OperationEntity();
        when(operationRepository.findById(1L)).thenReturn(Optional.of(operationEntity));
        var operationDto = new OperationDto(100L, true, "Wallet", "Category", "Test", OffsetDateTime.now());
        mockedStatic.when(() -> EntityToDtoMapper.mapOperationEntityToDto(operationEntity)).thenReturn(operationDto);
        var result = operationService.getOperationById(1L);
        assertEquals(operationDto, result);
    }

    @Test
    void getOperationById_ShouldThrowException_WhenNotFound() {
        when(operationRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> operationService.getOperationById(1L));
    }

    @Test
    void createOperation_ShouldSaveAndReturnOperationDto() {
        var walletEntity = new WalletEntity();
        var categoryEntity = new CategoryEntity();
        var operationEntity = new OperationEntity();
        var savedOperationEntity = new OperationEntity();
        var operationDto = new OperationDto(100L, true, "Wallet", "Category", "Test", OffsetDateTime.now());
        when(walletRepository.findById(1L)).thenReturn(Optional.of(walletEntity));
        when(categoryRepository.findByName("Category")).thenReturn(Optional.of(categoryEntity));
        when(operationRepository.save(any(OperationEntity.class))).thenReturn(savedOperationEntity);
        mockedStatic.when(() -> EntityToDtoMapper.mapOperationEntityToDto(savedOperationEntity)).thenReturn(operationDto);
        var result = operationService.createOperation(operationDto, 1L);
        assertEquals(operationDto, result);
    }

    @Test
    void createOperation_ShouldThrowException_WhenWalletNotFound() {
        var operationDto = new OperationDto(100L, true, "Wallet", "Category", "Test", OffsetDateTime.now());
        when(walletRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> operationService.createOperation(operationDto, 1L));
    }

    @Test
    void createOperation_ShouldThrowException_WhenCategoryNotFound() {
        var walletEntity = new WalletEntity();
        var operationDto = new OperationDto(100L, true, "Wallet", "Category", "Test", OffsetDateTime.now());
        when(walletRepository.findById(1L)).thenReturn(Optional.of(walletEntity));
        when(categoryRepository.findByName("Category")).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> operationService.createOperation(operationDto, 1L));
    }

    @Test
    void updateOperation_ShouldUpdateAndReturnOperationDto() {
        var operationEntity = new OperationEntity();
        var updatedOperationEntity = new OperationEntity();
        var operationDto = new OperationDto(200L, false, "Wallet", "Category", "Updated Test", OffsetDateTime.now());
        when(operationRepository.findById(1L)).thenReturn(Optional.of(operationEntity));
        when(operationRepository.save(operationEntity)).thenReturn(updatedOperationEntity);
        mockedStatic.when(() -> EntityToDtoMapper.mapOperationEntityToDto(updatedOperationEntity)).thenReturn(operationDto);
        var result = operationService.updateOperation(1L, operationDto);
        assertEquals(operationDto, result);
    }

    @Test
    void updateOperation_ShouldThrowException_WhenNotFound() {
        var operationDto = new OperationDto(200L, false, "Wallet", "Category", "Updated Test", OffsetDateTime.now());
        when(operationRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> operationService.updateOperation(1L, operationDto));
    }

    @Test
    void deleteOperation_ShouldDeleteOperation() {
        when(operationRepository.existsById(1L)).thenReturn(true);
        operationService.deleteOperation(1L);
        verify(operationRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteOperation_ShouldThrowException_WhenNotFound() {
        when(operationRepository.existsById(1L)).thenReturn(false);
        assertThrows(NotFoundException.class, () -> operationService.deleteOperation(1L));
    }
}
