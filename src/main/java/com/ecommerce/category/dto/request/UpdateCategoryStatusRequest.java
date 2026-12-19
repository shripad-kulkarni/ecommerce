package com.ecommerce.category.dto.request;

import jakarta.validation.constraints.NotNull;

public record UpdateCategoryStatusRequest(
        @NotNull(message = "Active status is required")
        Boolean active
) {
}
