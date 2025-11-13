package com.tracker.financetracker.security.services;

import com.tracker.financetracker.domain.entity.UserEntity;
import com.tracker.financetracker.domain.repository.RoleRepository;
import com.tracker.financetracker.domain.repository.UserRepository;
import com.tracker.financetracker.dto.auth.AuthRequest;
import com.tracker.financetracker.dto.auth.AuthResponse;
import com.tracker.financetracker.exceptions.DuplicateDataException;
import com.tracker.financetracker.security.services.jwt.JwtIssuer;
import com.tracker.financetracker.security.userPrincipal.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final JwtIssuer jwtIssuer;
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    private static final String ROLE_USER = "ROLE_User";

    public AuthResponse register(AuthRequest authRequest) {
        String username = authRequest.getUsername();
        String password = authRequest.getPassword();
        String email = authRequest.getEmail();

        if (userRepository.findByUsername(username).isPresent()) {
            throw new DuplicateDataException("Same username");
        }

        if (userRepository.findByEmail(email).isPresent()) {
            throw new DuplicateDataException("Same email");
        }

        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(username);
        userEntity.setPassword(passwordEncoder.encode(password));
        userEntity.setEmail(email);
        userEntity.setRoleEntities(List.of(roleRepository.findByName(ROLE_USER).orElseThrow()));

        userRepository.save(userEntity);

        Authentication authentication = authenticateUser(username, password);

        return getAuthResponse(authentication);
    }

    public AuthResponse login(AuthRequest authRequest) {
        Authentication authentication = authenticateUser(authRequest.getUsername(), authRequest.getPassword());
        return getAuthResponse(authentication);
    }

    private Authentication authenticateUser(String username, String password) {
        return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
    }

    private AuthResponse getAuthResponse(Authentication authentication) {
        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();

        List<String> roles = userPrincipal.getAuthorities().stream()
                .map(Object::toString)
                .toList();

        Long userId = userPrincipal.getUserId();
        String username = userPrincipal.getUsername();
        String email = userPrincipal.getEmail();

        String token = jwtIssuer.generateToken(userId, username, email, roles);

        return new AuthResponse(token);
    }
}
