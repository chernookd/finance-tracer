package com.tracker.financetracker.controller;

import com.tracker.financetracker.controller.advice.ControllerAdviceAnnotation;
import com.tracker.financetracker.domain.service.interfaces.UserService;
import com.tracker.financetracker.dto.UserDto;
import com.tracker.financetracker.dto.UserForAdminDto;
import com.tracker.financetracker.dto.auth.AuthRequest;
import com.tracker.financetracker.security.services.RoleManagementService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@SecurityRequirement(name = "bearerAuth")
@RequestMapping("/admin")
@RequiredArgsConstructor
@Log4j2
@ControllerAdviceAnnotation
@PreAuthorize("hasRole('ROLE_Admin')")
public class AdminController {
    private final RoleManagementService roleManagementService;
    private final UserService userService;

    @GetMapping("/users/all")
    public ResponseEntity<List<UserForAdminDto>> getAllUsers() {
        log.info("get all users");
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/users/find/username")
    public ResponseEntity<UserForAdminDto> getUserByUsername(@RequestParam("username") String username) {
        log.info("get user: {}", username);
        return ResponseEntity.ok(userService.getByUsername(username));
    }

    @GetMapping("/users/find/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        log.info("get user: {}", id);
        UserDto user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/add-role")
    public String addRoleToUser(@RequestParam String username, @RequestParam String roleName) {
        return roleManagementService.addRoleToUser(username, roleName);
    }

    @PostMapping("/create-user-with-role")
    public String createUserWithRole(@RequestBody AuthRequest authRequest, @RequestParam String roleName) {
        return roleManagementService.createUserWithRole(authRequest, roleName);
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        log.info("delete user: {}", id);
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
