package com.shop.hospital.exception;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) { super(message); }
}
