package com.shop.hospital.config;

import com.shop.hospital.entity.Role;
import com.shop.hospital.entity.User;
import com.shop.hospital.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Creates a default ADMIN on first start (public registration only creates PATIENTs). */
@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedAdmin(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (!users.existsByEmail("admin@hospital.com")) {
                User admin = new User();
                admin.setFullName("Hospital Admin");
                admin.setEmail("admin@hospital.com");
                admin.setPassword(encoder.encode("Admin@123"));
                admin.setRole(Role.ADMIN);
                users.save(admin);
                System.out.println(">>> Default admin created: admin@hospital.com / Admin@123");
            }
        };
    }
}
