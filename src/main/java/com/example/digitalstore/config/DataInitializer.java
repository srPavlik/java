package com.example.digitalstore.config;

import com.example.digitalstore.entity.Role;
import com.example.digitalstore.entity.User;
import com.example.digitalstore.enums.RoleName;
import com.example.digitalstore.repository.RoleRepository;
import com.example.digitalstore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        Role userRole = roleRepository.findByName(RoleName.ROLE_USER)
                .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.ROLE_USER).build()));

        Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN)
                .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.ROLE_ADMIN).build()));

        if (!userRepository.existsByEmail("admin@digital.store")) {
            userRepository.save(User.builder()
                    .username("admin")
                    .email("admin@digital.store")
                    .password(passwordEncoder.encode("admin123"))
                    .role(adminRole)
                    .build());
        }
    }
}
