package com.rental.rentalbackend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.rental.rentalbackend.entity.User;
import com.rental.rentalbackend.enums.AccountStatus;
import com.rental.rentalbackend.enums.Role;
import com.rental.rentalbackend.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class AdminSeeder implements CommandLineRunner {

    private final AppProperties appProperties;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        appProperties.getAdmins().forEach(admin -> {
            if (userRepository.existsByEmail(admin.getEmail())) {
                log.debug("Admin {} already exists, skipping", admin.getEmail());
                return;
            }
            User user = User.builder()
                    .name(admin.getName())
                    .email(admin.getEmail())
                    .password(passwordEncoder.encode(admin.getPassword()))
                    .role(Role.ADMIN)
                    .accountStatus(AccountStatus.APPROVED)
                    .build();
            userRepository.save(user);
            log.info("Seeded admin account: {}", admin.getEmail());
        });
    }
}