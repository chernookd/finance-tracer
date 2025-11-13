package com.tracker.financetracker.controller;

import com.tracker.financetracker.controller.advice.ControllerAdviceAnnotation;
import com.tracker.financetracker.dto.auth.AuthRequest;
import com.tracker.financetracker.dto.auth.AuthResponse;
import com.tracker.financetracker.security.services.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@ControllerAdviceAnnotation
@Slf4j
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@Validated @RequestBody AuthRequest authRequest) {
        log.info("auth register + {}", authRequest.toString());

        return authService.register(authRequest);
    }

    @PostMapping("/login")
    @Transactional
    public AuthResponse login(@Validated @RequestBody AuthRequest authRequest) {
        log.info("auth login + {}", authRequest.toString());

        return authService.login(authRequest);
    }
}
