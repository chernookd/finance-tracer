package com.tracker.financetracker.service;

import com.tracker.financetracker.domain.entity.CategoryEntity;
import com.tracker.financetracker.domain.entity.OperationEntity;
import com.tracker.financetracker.domain.entity.UserEntity;
import com.tracker.financetracker.domain.entity.WalletEntity;
import com.tracker.financetracker.domain.repository.UserRepository;
import com.tracker.financetracker.domain.repository.WalletRepository;
import com.tracker.financetracker.domain.service.impl.WalletServiceImpl;
import com.tracker.financetracker.dto.OperationDto;
import com.tracker.financetracker.dto.WalletDto;
import com.tracker.financetracker.exceptions.NotFoundException;
import com.tracker.financetracker.utils.mappers.EntityToDtoMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WalletServiceImplTest {

    @Mock
    private WalletRepository walletRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private WalletServiceImpl walletService;

    @Mock
    private MockedStatic<EntityToDtoMapper> mockedStatic;

    private WalletEntity walletEntity;
    private WalletDto walletDto;
    private UserEntity userEntity;

    @BeforeEach
    void setUp() {
        userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("JohnDoe");

        walletEntity = new WalletEntity();
        walletEntity.setId(1L);
        walletEntity.setName("WalletName");
        walletEntity.setBalance(1000L);
        walletEntity.setExpenses(500L);
        walletEntity.setCountOfOperation(10L);
        walletEntity.setUserEntity(userEntity);

        walletDto = new WalletDto(1L, "JohnDoe", 1000L, 500L, "WalletName", 10L);
    }

    @AfterEach
    void tearDown() {
        mockedStatic.close();
    }

@Test
void getAllWallets_ShouldReturnListOfWalletDtos() {
    when(walletRepository.findAll()).thenReturn(List.of(walletEntity));
    mockedStatic.when(() -> EntityToDtoMapper.mapWalletEntityToDto(walletEntity)).thenReturn(walletDto);

    var result = walletService.getAllWallets();

    assertEquals(1, result.size());
    assertEquals(walletDto, result.get(0));
    verify(walletRepository, times(1)).findAll();
}

@Test
void getWalletById_ShouldReturnWalletDto() {
    when(walletRepository.findById(1L)).thenReturn(Optional.of(walletEntity));
    mockedStatic.when(() -> EntityToDtoMapper.mapWalletEntityToDto(walletEntity)).thenReturn(walletDto);

    var result = walletService.getWalletById(1L);

    assertEquals(walletDto, result);
    verify(walletRepository, times(1)).findById(1L);
}

@Test
void getWalletById_WhenNotFound_ShouldThrowNotFoundException() {
    when(walletRepository.findById(1L)).thenReturn(Optional.empty());

    assertThrows(NotFoundException.class, () -> walletService.getWalletById(1L));
    verify(walletRepository, times(1)).findById(1L);
}

    @Test
    void getWalletOperations_ShouldReturnListOfOperationDtos() {
        var operationDto = new OperationDto(
                200L,
                true,
                "WalletName",
                "CategoryName",
                "Test Operation",
                OffsetDateTime.now()
        );

        var categoryEntity = new CategoryEntity();
        categoryEntity.setName("CategoryName");
        var operationEntity = new OperationEntity(
                1L,
                200L,
                true,
                walletEntity,
                categoryEntity,
                "Test Operation",
                OffsetDateTime.now()
        );

        walletEntity.setOperationEntities(List.of(operationEntity));

        when(walletRepository.findById(1L)).thenReturn(Optional.of(walletEntity));
        mockedStatic.when(() -> EntityToDtoMapper.mapOperationEntityToDto(operationEntity)).thenReturn(operationDto);

        var result = walletService.getWalletOperations(1L);

        assertEquals(operationDto, result.get(0));
        verify(walletRepository, times(1)).findById(1L);
    }


@Test
void getWalletOperations_WhenWalletNotFound_ShouldThrowNotFoundException() {
    when(walletRepository.findById(1L)).thenReturn(Optional.empty());

    assertThrows(NotFoundException.class, () -> walletService.getWalletOperations(1L));
    verify(walletRepository, times(1)).findById(1L);
}

@Test
void createWallet_ShouldReturnSavedWalletDto() {
    when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));
    when(walletRepository.save(any(WalletEntity.class))).thenReturn(walletEntity);
    mockedStatic.when(() -> EntityToDtoMapper.mapWalletEntityToDto(walletEntity)).thenReturn(walletDto);

    var result = walletService.createWallet(walletDto, 1L);

    assertEquals(walletDto, result);
    verify(userRepository, times(1)).findById(1L);
    verify(walletRepository, times(1)).save(any(WalletEntity.class));
}

@Test
void createWallet_WhenUserNotFound_ShouldThrowNotFoundException() {
    when(userRepository.findById(1L)).thenReturn(Optional.empty());

    assertThrows(NotFoundException.class, () -> walletService.createWallet(walletDto, 1L));
    verify(userRepository, times(1)).findById(1L);
    verify(walletRepository, never()).save(any(WalletEntity.class));
}

@Test
void updateWallet_ShouldReturnUpdatedWalletDto() {
    when(walletRepository.findById(1L)).thenReturn(Optional.of(walletEntity));
    when(walletRepository.save(walletEntity)).thenReturn(walletEntity);
    mockedStatic.when(() -> EntityToDtoMapper.mapWalletEntityToDto(walletEntity)).thenReturn(walletDto);

    var result = walletService.updateWallet(1L, walletDto);

    assertEquals(walletDto, result);
    verify(walletRepository, times(1)).findById(1L);
    verify(walletRepository, times(1)).save(walletEntity);
}

@Test
void updateWallet_WhenWalletNotFound_ShouldThrowNotFoundException() {
    when(walletRepository.findById(1L)).thenReturn(Optional.empty());

    assertThrows(NotFoundException.class, () -> walletService.updateWallet(1L, walletDto));
    verify(walletRepository, times(1)).findById(1L);
    verify(walletRepository, never()).save(any(WalletEntity.class));
}

@Test
void deleteWallet_ShouldCallDelete() {
    when(walletRepository.existsById(1L)).thenReturn(true);

    walletService.deleteWallet(1L);

    verify(walletRepository, times(1)).existsById(1L);
    verify(walletRepository, times(1)).deleteById(1L);
}

@Test
void deleteWallet_WhenWalletNotFound_ShouldThrowNotFoundException() {
    when(walletRepository.existsById(1L)).thenReturn(false);

    assertThrows(NotFoundException.class, () -> walletService.deleteWallet(1L));
    verify(walletRepository, times(1)).existsById(1L);
    verify(walletRepository, never()).deleteById(anyLong());
}
}
