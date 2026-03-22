package com.online.library.onlinelibrarykata.common.models;

import org.springframework.modulith.events.Externalized;

@Externalized("BookStoreExchange::orders.new")
public record OrderCreatedEvent(String orderNumber, String bookTitle, int quantity, String customer) {}
