package com.ecommerce.category.dto.response;

import java.time.LocalDateTime;

public record CategoryResponse(
        Long id,
        String name,
        String slug,
        String description,
        String imageUrl,
        Long parentId,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
