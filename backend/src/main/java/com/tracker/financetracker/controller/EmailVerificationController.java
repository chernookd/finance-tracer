package com.tracker.financetracker.controller;

import com.tracker.financetracker.email.EmailVerificationService;
import com.tracker.financetracker.security.userPrincipal.UserPrincipal;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
@Log4j2
public class EmailVerificationController {
    private final EmailVerificationService emailVerificationService;

    @PostMapping("/send/code")
    public void sendCode(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        log.info("send code to " + userPrincipal.getUsername());
        emailVerificationService.sendCode(userPrincipal.getUserId());
    }

    @PostMapping("/compare/code")
    public boolean compareCode(@AuthenticationPrincipal UserPrincipal userPrincipal, @RequestParam("code") String code) {
        log.info("compare code to " + userPrincipal.getUsername());
        return emailVerificationService.compareCode(userPrincipal.getUserId(), code);
    }
}
