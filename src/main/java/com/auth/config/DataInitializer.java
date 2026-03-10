package com.auth.config;

import com.auth.domain.entity.Role;
import com.auth.domain.entity.User;
import com.auth.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    @Bean
    CommandLineRunner initializeData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                User admin = User.builder()
                        .firstName("Admin")
                        .lastName("User")
                        .email("admin@example.com")
                        .password(passwordEncoder.encode("Admin@1234"))
                        .role(Role.ADMIN)
                        .build();

                User manager = User.builder()
                        .firstName("Manager")
                        .lastName("User")
                        .email("manager@example.com")
                        .password(passwordEncoder.encode("Manager@1234"))
                        .role(Role.MANAGER)
                        .build();

                User regularUser = User.builder()
                        .firstName("Regular")
                        .lastName("User")
                        .email("user@example.com")
                        .password(passwordEncoder.encode("User@1234"))
                        .role(Role.USER)
                        .build();

                userRepository.save(admin);
                userRepository.save(manager);
                userRepository.save(regularUser);

                log.info("Seeded default users: admin@example.com, manager@example.com, user@example.com");
            }
        };
    }
}
