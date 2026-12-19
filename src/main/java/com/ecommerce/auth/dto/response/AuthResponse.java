package com.ecommerce.auth.dto.response;

public record AuthResponse(String token, UserResponse user) {
}
