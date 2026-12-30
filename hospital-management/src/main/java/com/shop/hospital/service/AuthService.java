package com.shop.hospital.service;

import com.shop.hospital.dto.*;
import com.shop.hospital.exception.ConflictException;
import com.shop.hospital.entity.Role;
import com.shop.hospital.entity.User;
import com.shop.hospital.repository.UserRepository;
import com.shop.hospital.security.JwtService;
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
        u.setRole(Role.PATIENT); // public registration always creates a PATIENT
        return UserResponse.from(users.save(u));
    }

    public AuthResponse login(LoginRequest req) {
        String email = req.email().trim().toLowerCase();
        // throws BadCredentialsException (-> 401) on wrong email/password
        authManager.authenticate(new UsernamePasswordAuthenticationToken(email, req.password()));
        User u = users.findByEmail(email).orElseThrow();
        String token = jwtService.generateToken(u.getEmail(), u.getRole().name());
        return new AuthResponse(token, "Bearer", jwtService.getExpiresInSeconds());
    }
}
