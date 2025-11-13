package com.tracker.financetracker.security.services;

import com.tracker.financetracker.domain.entity.RoleEntity;
import com.tracker.financetracker.domain.entity.UserEntity;
import com.tracker.financetracker.domain.repository.RoleRepository;
import com.tracker.financetracker.domain.repository.UserRepository;
import com.tracker.financetracker.dto.auth.AuthRequest;
import com.tracker.financetracker.exceptions.DuplicateDataException;
import com.tracker.financetracker.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleManagementService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    private static final String ROLE_ADMIN = "ROLE_Admin";
    private static final String ROLE_USER = "ROLE_User";

    private static final String USER_EXIST_MESSAGE = "This user is registered, try another one username and email";
    private static final String SAME_ROLES_MESSAGE = "This user have this role!";
    private static final String ADD_ROLE_RESPONSE = "To %s was added role %s";
    private static final String CREATE_USER_RESPONSE = "%s was created with role %s. "
            + "P.S. If you created him with ROLE_Admin, that's mean, that he also have ROLE_User";

    @Transactional
    public String addRoleToUser(String username, String roleName) {
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("Not found user with username: " + username));

        RoleEntity role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new NotFoundException("This role does not exists: " + roleName));

        if (user.getRoleEntities().contains(role)) {
            return SAME_ROLES_MESSAGE;
        }

        user.getRoleEntities().add(role);

        return ADD_ROLE_RESPONSE.formatted(username, roleName);
    }

    @Transactional
    public String createUserWithRole(AuthRequest authRequest, String roleName) {
        String username = authRequest.getUsername();

        if (userRepository.findByUsername(username).isPresent()) {
            throw new DuplicateDataException(USER_EXIST_MESSAGE);
        }

        if (userRepository.findByEmail(authRequest.getEmail()).isPresent()) {
            throw new DuplicateDataException(USER_EXIST_MESSAGE);
        }

        RoleEntity role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new NotFoundException("This role does not exists: " + roleName));

        UserEntity user = new UserEntity();
        user.setUsername(username);
        user.setEmail(authRequest.getEmail());
        user.setPassword(passwordEncoder.encode(authRequest.getPassword()));

        if (roleName.equals(ROLE_ADMIN)) {
            RoleEntity roleUser = roleRepository.findByName(ROLE_USER)
                    .orElseThrow(() -> new NotFoundException("This role does not exists: " + roleName));
            user.setRoleEntities(List.of(role, roleUser));
        } else {
            user.setRoleEntities(List.of(role));
        }

        userRepository.save(user);

        return CREATE_USER_RESPONSE.formatted(username, roleName);
    }
}