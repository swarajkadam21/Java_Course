package com.shop.employee.dto;

public record AuthResponse(String accessToken, String tokenType, long expiresIn) {
}
