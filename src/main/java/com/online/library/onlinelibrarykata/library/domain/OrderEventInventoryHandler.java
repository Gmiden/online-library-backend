package com.online.library.onlinelibrarykata.library.domain;

import com.online.library.onlinelibrarykata.common.models.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
class OrderEventInventoryHandler {
    private static final Logger log = LoggerFactory.getLogger(OrderEventInventoryHandler.class);
    private final InventoryService inventoryService;

    OrderEventInventoryHandler(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @ApplicationModuleListener
    public void handle(OrderCreatedEvent event) {
        log.info("[Inventory]: Received order created event: {}", event);
        inventoryService.decreaseStockLevel(event.bookTitle(), event.quantity());
    }
}
