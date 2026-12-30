package com.shop.employee.dto;

import com.shop.employee.model.Role;
import com.shop.employee.model.User;

public record UserResponse(Long id, String fullName, String email, Role role) {
    public static UserResponse from(User u) {
        return new UserResponse(u.getId(), u.getFullName(), u.getEmail(), u.getRole());
    }
}
