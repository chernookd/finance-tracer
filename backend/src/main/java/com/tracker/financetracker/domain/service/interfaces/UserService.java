package com.tracker.financetracker.domain.service.interfaces;

import com.tracker.financetracker.dto.UserDto;
import com.tracker.financetracker.dto.UserForAdminDto;
import com.tracker.financetracker.dto.WalletDto;

import java.util.List;


public interface UserService {
    List<UserForAdminDto> getAllUsers();

    UserForAdminDto getByUsername(String username);

    UserDto getUserById(Long id);

    UserDto createUser(UserDto userDto, String password);

    UserDto updateUser(Long id, UserDto userDto);

    void deleteUser(Long id);

    List<WalletDto> getUserWallets(Long id);
}
