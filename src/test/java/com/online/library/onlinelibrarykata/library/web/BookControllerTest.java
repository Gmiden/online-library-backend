package com.online.library.onlinelibrarykata.library.web;

import com.online.library.onlinelibrarykata.common.models.PagedResult;
import com.online.library.onlinelibrarykata.library.BookDTO;
import com.online.library.onlinelibrarykata.library.domain.BookEntity;
import com.online.library.onlinelibrarykata.library.domain.BookNotFoundException;
import com.online.library.onlinelibrarykata.library.domain.BookService;
import com.online.library.onlinelibrarykata.library.mappers.BookMapper;
import com.online.library.onlinelibrarykata.library.web.BookController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.mockito.BDDMockito.given;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class BookControllerTest {

    private MockMvc mockMvc;

    @Mock
    private BookService bookService;

    @Mock
    private BookMapper bookMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        BookController bookController = new BookController(bookService, bookMapper);
        mockMvc = MockMvcBuilders.standaloneSetup(bookController).build();

        BookEntity sampleBook = new BookEntity(1l,"A Game of Thrones", "George R.R. Martin", new BigDecimal("32.0"));
        BookDTO sampleBookDTO = new BookDTO("A Game of Thrones", "George R.R. Martin", new BigDecimal("32.0"));
        PagedResult<BookEntity> pagedBooks = new PagedResult<>(
                List.of(sampleBook), 1L, 1, 1, true, true, false, false);

        // Mock service and mapper responses
        given(bookService.getBooks(1)).willReturn(pagedBooks);
        given(bookService.getByTitle("A Game of Thrones")).willReturn(Optional.of(sampleBook));
        given(bookService.getByTitle("Non-Existing Book")).willReturn(Optional.empty());
        given(bookMapper.mapToDto(any())).willReturn(sampleBookDTO);
    }

    @Test
    void getBooks_ShouldReturnPagedBooks() throws Exception {
        mockMvc.perform(get("/api/library/books?page=1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.data[0].title").value("A Game of Thrones"))
                .andExpect(jsonPath("$.data.data[0].author").value("George R.R. Martin"))
                .andExpect(jsonPath("$.data.data[0].price").value(32.0));
    }

    @Test
    void getBookByTitle_ShouldReturnBook_WhenBookExists() throws Exception {
        mockMvc.perform(get("/api/library/books/{title}", "A Game of Thrones"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("A Game of Thrones"))
                .andExpect(jsonPath("$.author").value("George R.R. Martin"))
                .andExpect(jsonPath("$.price").value(32.0));
    }

    @Test
    void getBookByTitle_ShouldReturnNotFound_WhenBookDoesNotExist() throws Exception {
        mockMvc.perform(get("/api/library/books/{title}","Non-Existing Book"))
                .andExpect(status().isNotFound());
    }
}
