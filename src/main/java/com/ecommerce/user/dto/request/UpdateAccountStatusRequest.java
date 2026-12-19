package com.ecommerce.user.dto.request;

import jakarta.validation.constraints.NotNull;

public record UpdateAccountStatusRequest(
        @NotNull(message = "Active status is required")
        Boolean active
) {
}
