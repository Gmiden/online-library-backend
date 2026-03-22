package com.online.library.onlinelibrarykata.order.domain.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record OrderItem(
        @NotBlank(message = "Title is required") String title,
        @NotNull(message = "Price is required") BigDecimal price,
        @NotNull @Min(1) Integer quantity) {}
