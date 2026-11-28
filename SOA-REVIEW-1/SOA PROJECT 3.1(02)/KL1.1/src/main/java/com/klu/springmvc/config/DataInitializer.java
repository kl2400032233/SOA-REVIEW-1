
package com.klu.springmvc.config;

import com.klu.springmvc.model.Role;
import com.klu.springmvc.model.User;
import com.klu.springmvc.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            User admin = userRepository
                    .findByEmail("admin@gmail.com")
                    .orElseGet(User::new);

            admin.setName("Admin");
            admin.setEmail("admin@gmail.com");
            admin.setPassword(
                    passwordEncoder.encode("Admin@123")
            );
            admin.setRole(Role.ADMIN);

            userRepository.save(admin);

            System.out.println("Admin password reset successfully!");
        };
    }
}
