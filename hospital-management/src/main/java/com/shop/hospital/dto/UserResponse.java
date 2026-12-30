package com.shop.hospital.dto;

import com.shop.hospital.entity.Role;
import com.shop.hospital.entity.User;

public record UserResponse(Long id, String fullName, String email, Role role) {
    public static UserResponse from(User u) {
        return new UserResponse(u.getId(), u.getFullName(), u.getEmail(), u.getRole());
    }
}
