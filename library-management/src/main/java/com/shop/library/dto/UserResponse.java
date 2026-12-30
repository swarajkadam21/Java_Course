package com.shop.library.dto;

import com.shop.library.model.Role;
import com.shop.library.model.User;

public record UserResponse(Long id, String fullName, String email, Role role) {
    public static UserResponse from(User u) {
        return new UserResponse(u.getId(), u.getFullName(), u.getEmail(), u.getRole());
    }
}
