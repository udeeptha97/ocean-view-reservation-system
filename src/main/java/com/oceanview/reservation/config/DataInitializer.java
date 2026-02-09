package com.oceanview.reservation.config;

import com.oceanview.reservation.entity.User;
import com.oceanview.reservation.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Creates a default admin user so you can log in immediately.
 * Default credentials:
 *   username: admin
 *   password: admin123
 */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdminUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            userRepository.findByUsername("admin").orElseGet(() -> {
                String hash = passwordEncoder.encode("admin123");
                return userRepository.save(new User("admin", hash, "ADMIN"));
            });
        };
    }
}
