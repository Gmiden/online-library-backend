package com.online.library.onlinelibrarykata.order;

import com.online.library.onlinelibrarykata.order.domain.models.OrderItem;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record CreateOrderRequest(
        @NotEmpty(message = "Username cannot be empty") String username,
        @NotNull(message = "Order items cannot be null") List<@Valid OrderItem> items) {}