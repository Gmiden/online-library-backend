package com.online.library.onlinelibrarykata.library.mappers;

import com.online.library.onlinelibrarykata.library.BookDTO;
import com.online.library.onlinelibrarykata.library.domain.BookEntity;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    public BookDTO mapToDto(BookEntity entity) {
        return new BookDTO(
                entity.getTitle(), entity.getAuthor(), entity.getPrice());
    }
}
