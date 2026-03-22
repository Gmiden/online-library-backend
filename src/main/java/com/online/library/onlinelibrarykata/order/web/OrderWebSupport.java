package com.online.library.onlinelibrarykata.order.web;

import com.online.library.onlinelibrarykata.library.BookApi;
import com.online.library.onlinelibrarykata.order.CreateOrderRequest;
import com.online.library.onlinelibrarykata.order.InvalidOrderException;
import com.online.library.onlinelibrarykata.order.domain.models.OrderItem;

class OrderWebSupport {

    private final BookApi bookApi;

    protected OrderWebSupport(BookApi bookApi) {
        this.bookApi = bookApi;
    }

    protected void validate(CreateOrderRequest request) {
        for (OrderItem item : request.items()) {
            String title = item.title();
            var book = bookApi
                    .getByTitle(title)
                    .orElseThrow(() -> new InvalidOrderException("Book not found with title: " + title));

            if (book.price().compareTo(item.price()) != 0) {
                throw new InvalidOrderException("Book price mismatch for title: " + title);
            }
        }
    }
}
