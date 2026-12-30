package com.shop.library.config;

import com.shop.library.model.Role;
import com.shop.library.model.User;
import com.shop.library.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Creates a default ADMIN on first start (public registration only creates MEMBERs). */
@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedAdmin(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (!users.existsByEmail("admin@library.com")) {
                User admin = new User();
                admin.setFullName("Library Admin");
                admin.setEmail("admin@library.com");
                admin.setPassword(encoder.encode("Admin@123"));
                admin.setRole(Role.ADMIN);
                users.save(admin);
                System.out.println(">>> Default admin created: admin@library.com / Admin@123");
            }
        };
    }
}
