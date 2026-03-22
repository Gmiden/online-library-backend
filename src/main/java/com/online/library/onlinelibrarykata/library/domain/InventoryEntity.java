package com.online.library.onlinelibrarykata.library.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Entity
@Table(name = "inventory", schema = "library")
public class InventoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "inventory_id_generator")
    @SequenceGenerator(name = "inventory_id_generator", sequenceName = "inventory_id_seq", schema = "library")
    private Long id;

    @Column(name = "book_title", nullable = false, unique = true)
    @NotEmpty(message = "Book title is required")
    private String bookTitle;

    @Column(nullable = false)
    private Long quantity;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public Long getQuantity() {
        return quantity;
    }

    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }

    public InventoryEntity() {
    }

    public InventoryEntity(Long id, String bookTitle, Long quantity) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.quantity = quantity;
    }
}
