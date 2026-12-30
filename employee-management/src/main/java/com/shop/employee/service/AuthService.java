package com.shop.employee.service;

import com.shop.employee.dto.*;
import com.shop.employee.exception.ConflictException;
import com.shop.employee.model.Role;
import com.shop.employee.model.User;
import com.shop.employee.repository.UserRepository;
import com.shop.employee.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    public AuthService(UserRepository users, PasswordEncoder encoder,
                       AuthenticationManager authManager, JwtService jwtService) {
        this.users = users;
        this.encoder = encoder;
        this.authManager = authManager;
        this.jwtService = jwtService;
    }

    public UserResponse register(RegisterRequest req) {
        String email = req.email().trim().toLowerCase();
        if (users.existsByEmail(email)) {
            throw new ConflictException("Email is already registered");
        }
        User u = new User();
        u.setFullName(req.fullName().trim());
        u.setEmail(email);
        u.setPassword(encoder.encode(req.password()));
        u.setRole(Role.EMPLOYEE); // public registration always creates an EMPLOYEE account
        return UserResponse.from(users.save(u));
    }

    public AuthResponse login(LoginRequest req) {
        String email = req.email().trim().toLowerCase();
        // throws BadCredentialsException / DisabledException (-> 401) on failure
        authManager.authenticate(new UsernamePasswordAuthenticationToken(email, req.password()));
        User u = users.findByEmail(email).orElseThrow();
        String token = jwtService.generateToken(u.getEmail(), u.getRole().name());
        return new AuthResponse(token, "Bearer", jwtService.getExpiresInSeconds());
    }
}
