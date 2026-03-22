package com.online.library.onlinelibrarykata.library;

import com.online.library.onlinelibrarykata.library.domain.BookService;
import com.online.library.onlinelibrarykata.library.mappers.BookMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component

public class BookApi {
    private final BookService service;
    private final BookMapper mapper;

    public BookApi(BookService service, BookMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    public Optional<BookDTO> getByTitle(String code) {
        return service.getByTitle(code).map(mapper::mapToDto);
    }
}
