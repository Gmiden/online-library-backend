package com.online.library.onlinelibrarykata.library.domain;

import com.online.library.onlinelibrarykata.common.models.PagedResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class BookServiceTest {

    private BookService bookService;

    @Mock
    private BookRepository bookRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        bookService = new BookService(bookRepository);
    }

    @Test
    void getBooks_ShouldReturnPagedResult() {
        // Arrange
        BookEntity book1 = new BookEntity(1l,"A Game of Thrones", "George R.R. Martin", new BigDecimal(50.50));
        BookEntity book2 = new BookEntity(2l,"The Hobbit", "J.R.R. Tolkien", new BigDecimal(50.50));
        Page<BookEntity> booksPage = new PageImpl<>(List.of(book1, book2));

        when(bookRepository.findAll(any(Pageable.class))).thenReturn(booksPage);

        PagedResult<BookEntity> result = bookService.getBooks(1);

        assertEquals(2, result.data().size());
        assertEquals("A Game of Thrones", result.data().get(0).getTitle());
        assertEquals("The Hobbit", result.data().get(1).getTitle());
        assertEquals(1, result.pageNumber());
        assertEquals(1, result.totalPages());
    }

    @Test
    void getBooks_ShouldHandleEmptyResult() {
        Page<BookEntity> booksPage = new PageImpl<>(List.of());
        when(bookRepository.findAll(any(Pageable.class))).thenReturn(booksPage);

        PagedResult<BookEntity> result = bookService.getBooks(1);

        assertTrue(result.data().isEmpty());
        assertEquals(1, result.pageNumber());
        assertEquals(0, result.totalElements());
    }

    @Test
    void getByTitle_ShouldReturnBook_WhenBookExists() {
        BookEntity book = new BookEntity(3l,"A Game of Thrones", "George R.R. Martin", new BigDecimal(50.50));
        when(bookRepository.findByTitle("A Game of Thrones")).thenReturn(Optional.of(book));

        Optional<BookEntity> result = bookService.getByTitle("A Game of Thrones");

        assertTrue(result.isPresent());
        assertEquals("A Game of Thrones", result.get().getTitle());
        assertEquals("George R.R. Martin", result.get().getAuthor());
    }

    @Test
    void getByTitle_ShouldReturnEmpty_WhenBookDoesNotExist() {
        when(bookRepository.findByTitle("Non-Existing Book")).thenReturn(Optional.empty());

        Optional<BookEntity> result = bookService.getByTitle("Non-Existing Book");

        assertTrue(result.isEmpty());
    }
}

