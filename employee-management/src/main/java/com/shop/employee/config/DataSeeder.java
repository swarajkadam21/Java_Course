package com.shop.employee.config;

import com.shop.employee.model.Role;
import com.shop.employee.model.User;
import com.shop.employee.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Creates a default ADMIN and HR on first start (public registration only creates EMPLOYEE accounts). */
@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedStaff(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            seed(users, encoder, "Company Admin", "admin@company.com", "Admin@123", Role.ADMIN);
            seed(users, encoder, "HR Manager", "hr@company.com", "Hr@12345", Role.HR);
        };
    }

    private void seed(UserRepository users, PasswordEncoder encoder,
                      String name, String email, String password, Role role) {
        if (!users.existsByEmail(email)) {
            User u = new User();
            u.setFullName(name);
            u.setEmail(email);
            u.setPassword(encoder.encode(password));
            u.setRole(role);
            users.save(u);
            System.out.println(">>> Default " + role + " created: " + email + " / " + password);
        }
    }
}
