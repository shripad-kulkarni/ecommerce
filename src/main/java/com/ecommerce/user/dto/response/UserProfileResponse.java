package com.ecommerce.user.dto.response;

public record UserProfileResponse(
        Long id,
        String fullName,
        String email,
        String role,
        boolean active
) {
}
