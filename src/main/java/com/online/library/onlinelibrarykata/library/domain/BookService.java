package com.online.library.onlinelibrarykata.library.domain;

import com.online.library.onlinelibrarykata.common.models.PagedResult;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class BookService {
    private static final int BOOK_PAGE_SIZE = 10;
    private final BookRepository repo;

    BookService(BookRepository repo) {
        this.repo = repo;
    }

    public PagedResult<BookEntity> getBooks(int pageNo) {
        Sort sort = Sort.by("title").ascending();
        int page = pageNo <= 1 ? 0 : pageNo - 1;
        Pageable pageable = PageRequest.of(page, BOOK_PAGE_SIZE, sort);
        Page<BookEntity> booksPage = repo.findAll(pageable);
        return new PagedResult<>(booksPage);
    }

    public Optional<BookEntity> getByTitle(String title) {
        return repo.findByTitle(title);
    }
}
