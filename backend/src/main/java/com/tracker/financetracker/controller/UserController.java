package com.tracker.financetracker.controller;


import com.tracker.financetracker.controller.advice.ControllerAdviceAnnotation;
import com.tracker.financetracker.domain.service.interfaces.UserService;
import com.tracker.financetracker.dto.UserDto;
import com.tracker.financetracker.dto.WalletDto;
import com.tracker.financetracker.dto.request.UserRequestDto;
import com.tracker.financetracker.security.userPrincipal.UserPrincipal;
import com.tracker.financetracker.utils.mappers.RequestDtoToDtoMapper;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@SecurityRequirement(name = "bearerAuth")
@RequestMapping("/users")
@RequiredArgsConstructor
@Log4j2
@ControllerAdviceAnnotation
public class UserController {
    private final UserService userService;

    @GetMapping("/find")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<UserDto> getUserById(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        log.info("get user: {}", userPrincipal.getUserId());
        UserDto user = userService.getUserById(userPrincipal.getUserId());
        return ResponseEntity.ok(user);
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<UserDto> createUser(@RequestBody UserRequestDto userRequestDto,
                                              @RequestParam("password") String password) {
        log.info("create user: {}", userRequestDto.username());
        UserDto createdUser = userService.createUser(RequestDtoToDtoMapper.mapUserRequestDtoToDto(userRequestDto), password);
        return ResponseEntity.ok(createdUser);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody UserRequestDto userRequestDto) {
        log.info("update user: {}", userRequestDto.username());
        UserDto updatedUser = userService.updateUser(id, (RequestDtoToDtoMapper.mapUserRequestDtoToDto(userRequestDto)));
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/remove")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<Void> deleteUser(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        log.info("delete user: {}", userPrincipal.getUserId());
        userService.deleteUser(userPrincipal.getUserId());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/find/wallets")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<List<WalletDto>> getUserWallets(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        return ResponseEntity.ok(userService.getUserWallets(userPrincipal.getUserId()));
    }
}
