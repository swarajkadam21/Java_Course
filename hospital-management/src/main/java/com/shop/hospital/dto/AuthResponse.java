package com.shop.hospital.dto;

public record AuthResponse(String accessToken, String tokenType, long expiresIn) {
}
