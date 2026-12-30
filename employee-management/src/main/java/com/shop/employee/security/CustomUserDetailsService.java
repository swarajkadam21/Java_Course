package com.shop.employee.security;

import com.shop.employee.model.User;
import com.shop.employee.repository.EmployeeRepository;
import com.shop.employee.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository users;
    private final EmployeeRepository employees;

    public CustomUserDetailsService(UserRepository users, EmployeeRepository employees) {
        this.users = users;
        this.employees = employees;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User u = users.findByEmail(email.toLowerCase())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // a deactivated employee can no longer log in or use an old token
        boolean deactivated = employees.findByEmail(u.getEmail())
                .map(e -> !Boolean.TRUE.equals(e.getActive()))
                .orElse(false);

        return org.springframework.security.core.userdetails.User.withUsername(u.getEmail())
                .password(u.getPassword())
                .authorities("ROLE_" + u.getRole().name())
                .disabled(deactivated)
                .build();
    }
}
