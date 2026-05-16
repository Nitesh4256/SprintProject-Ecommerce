package com.ecommerce.config;

import com.ecommerce.model.User;
import com.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public ApplicationRunner seedData() {
        return args -> {
            if (userRepository.count() == 0) {
                User admin = new User();
                admin.setName("Admin");
                admin.setEmail("admin@shop.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(User.Role.ADMIN);
                userRepository.save(admin);

                User verifier = new User();
                verifier.setName("Verifier");
                verifier.setEmail("verifier@shop.com");
                verifier.setPassword(passwordEncoder.encode("verify123"));
                verifier.setRole(User.Role.THIRD_PARTY_VERIFIER);
                userRepository.save(verifier);

                User customer = new User();
                customer.setName("Customer");
                customer.setEmail("customer@shop.com");
                customer.setPassword(passwordEncoder.encode("cust123"));
                customer.setRole(User.Role.CUSTOMER);
                customer.setWalletBalance(new BigDecimal("5000.00"));
                userRepository.save(customer);
            }
        };
    }
}
