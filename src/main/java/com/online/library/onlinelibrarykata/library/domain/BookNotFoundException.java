package com.online.library.onlinelibrarykata.library.domain;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(String message) {
        super(message);
    }

    public static BookNotFoundException forTitle(String title) {
        return new BookNotFoundException("Book with title " + title + " not found");
    }
}
