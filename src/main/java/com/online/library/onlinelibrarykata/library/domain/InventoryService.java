package com.online.library.onlinelibrarykata.library.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
class InventoryService {
    private static final Logger log = LoggerFactory.getLogger(InventoryService.class);
    private final InventoryRepository inventoryRepository;

    InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public void decreaseStockLevel(String bookTitle, int quantity) {
        log.info("Decrease stock level for Book title {} and quantity {}", bookTitle, quantity);
        var inventory = inventoryRepository.findByBookTitle(bookTitle).orElse(null);
        if (inventory != null) {
            long newQuantity = inventory.getQuantity() - quantity;
            inventory.setQuantity(newQuantity);
            inventoryRepository.save(inventory);
            log.info("Updated stock level for  Book title {} to : {}", bookTitle, newQuantity);
        } else {
            log.warn("Invalid  Book title {}", bookTitle);
        }
    }
}
