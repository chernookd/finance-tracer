package com.tracker.financetracker.domain.service.impl;

import com.tracker.financetracker.domain.entity.UserEntity;
import com.tracker.financetracker.domain.repository.UserRepository;
import com.tracker.financetracker.domain.service.interfaces.UserService;
import com.tracker.financetracker.dto.UserDto;
import com.tracker.financetracker.dto.UserForAdminDto;
import com.tracker.financetracker.dto.WalletDto;
import com.tracker.financetracker.exceptions.NotFoundException;
import com.tracker.financetracker.utils.mappers.EntityToDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public List<UserForAdminDto> getAllUsers() {
        List<UserEntity> users = userRepository.findAll();
        return users.stream()
                .map(EntityToDtoMapper::mapUserEntityToForAdminDto)
                .toList();
    }

    @Override
    public UserForAdminDto getByUsername(String username) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User with this username not found"));

        return EntityToDtoMapper.mapUserEntityToForAdminDto(user);
    }

    @Override
    public UserDto getUserById(Long id) {
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
        return EntityToDtoMapper.mapUserEntityToDto(userEntity);
    }

    @Override
    public UserDto createUser(UserDto userDto, String password) {
        UserEntity userEntity = new UserEntity();

        userEntity.setUsername(userDto.username());
        userEntity.setEmail(userDto.email());
        userEntity.setCreatedAt(OffsetDateTime.now());
        userEntity.setPassword(password);

        UserEntity savedUser = userRepository.save(userEntity);
        return EntityToDtoMapper.mapUserEntityToDto(savedUser);
    }

    @Override
    public UserDto updateUser(Long id, UserDto userDto) {
        UserEntity existingUser = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));

        existingUser.setUsername(userDto.username());
        existingUser.setEmail(userDto.email());

        UserEntity updatedUser = userRepository.save(existingUser);
        return EntityToDtoMapper.mapUserEntityToDto(updatedUser);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new NotFoundException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public List<WalletDto> getUserWallets(Long id) {
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));

        return userEntity.getWalletEntities()
                .stream()
                .map(EntityToDtoMapper::mapWalletEntityToDto)
                .toList();
    }
}
