package com.tracker.financetracker.service;

import com.tracker.financetracker.domain.entity.UserEntity;
import com.tracker.financetracker.domain.entity.WalletEntity;
import com.tracker.financetracker.domain.repository.UserRepository;
import com.tracker.financetracker.domain.service.impl.UserServiceImpl;
import com.tracker.financetracker.dto.UserDto;
import com.tracker.financetracker.dto.WalletDto;
import com.tracker.financetracker.exceptions.NotFoundException;
import com.tracker.financetracker.utils.mappers.EntityToDtoMapper;
import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    private UserRepository userRepository;
    private UserServiceImpl userService;
    private MockedStatic<EntityToDtoMapper> mockedStatic;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        userService = new UserServiceImpl(userRepository);
        mockedStatic = mockStatic(EntityToDtoMapper.class);
    }

    @AfterEach
    void tearDown() {
        mockedStatic.close();
    }

    @Test
    void getUserById_ShouldReturnUserDto() {
        var userEntity = new UserEntity();
        var userDto = new UserDto("JohnDoe", "john.doe@example.com");
        when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));
        mockedStatic.when(() -> EntityToDtoMapper.mapUserEntityToDto(userEntity)).thenReturn(userDto);

        var result = userService.getUserById(1L);

        assertEquals(userDto, result);
    }

    @Test
    void getUserById_ShouldThrowException_WhenNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.getUserById(1L));
    }

    @Test
    void createUser_ShouldSaveAndReturnUserDto() {
        var userDto = new UserDto("JohnDoe", "john.doe@example.com");
        var userEntity = new UserEntity();
        var savedUserEntity = new UserEntity();
        savedUserEntity.setUsername("JohnDoe");
        savedUserEntity.setEmail("john.doe@example.com");
        savedUserEntity.setCreatedAt(OffsetDateTime.now());
        var createdUserDto = new UserDto("JohnDoe", "john.doe@example.com");

        when(userRepository.save(any(UserEntity.class))).thenReturn(savedUserEntity);
        mockedStatic.when(() -> EntityToDtoMapper.mapUserEntityToDto(savedUserEntity)).thenReturn(createdUserDto);

        var result = userService.createUser(userDto, "password123");

        assertEquals(createdUserDto, result);
    }

    @Test
    void updateUser_ShouldUpdateAndReturnUserDto() {
        var userDto = new UserDto("UpdatedName", "updated.email@example.com");
        var userEntity = new UserEntity();
        var updatedUserEntity = new UserEntity();
        updatedUserEntity.setUsername("UpdatedName");
        updatedUserEntity.setEmail("updated.email@example.com");
        var updatedUserDto = new UserDto("UpdatedName", "updated.email@example.com");

        when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));
        when(userRepository.save(userEntity)).thenReturn(updatedUserEntity);
        mockedStatic.when(() -> EntityToDtoMapper.mapUserEntityToDto(updatedUserEntity)).thenReturn(updatedUserDto);

        var result = userService.updateUser(1L, userDto);

        assertEquals(updatedUserDto, result);
    }

    @Test
    void updateUser_ShouldThrowException_WhenUserNotFound() {
        var userDto = new UserDto("UpdatedName", "updated.email@example.com");
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.updateUser(1L, userDto));
    }

    @Test
    void deleteUser_ShouldDeleteUser() {
        when(userRepository.existsById(1L)).thenReturn(true);

        userService.deleteUser(1L);

        verify(userRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteUser_ShouldThrowException_WhenUserNotFound() {
        when(userRepository.existsById(1L)).thenReturn(false);

        assertThrows(NotFoundException.class, () -> userService.deleteUser(1L));
    }

    @Test
    void getUserWallets_ShouldReturnListOfWalletDtos() {
        var userEntity = new UserEntity();
        var walletEntity = new WalletEntity();
        var walletDto = new WalletDto(1L, "JohnDoe", 1000L, 500L, "WalletName", 10L); // Указываем все аргументы
        userEntity.setWalletEntities(List.of(walletEntity));

        when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));
        mockedStatic.when(() -> EntityToDtoMapper.mapWalletEntityToDto(walletEntity)).thenReturn(walletDto);

        var result = userService.getUserWallets(1L);

        assertEquals(1, result.size());
        assertEquals(walletDto, result.get(0));
    }


    @Test
    void getUserWallets_ShouldThrowException_WhenUserNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.getUserWallets(1L));
    }
}
