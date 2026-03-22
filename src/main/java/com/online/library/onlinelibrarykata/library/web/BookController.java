package com.online.library.onlinelibrarykata.library.web;

import com.online.library.onlinelibrarykata.common.models.ApiResponse;
import com.online.library.onlinelibrarykata.common.models.PagedResult;
import com.online.library.onlinelibrarykata.library.BookDTO;
import com.online.library.onlinelibrarykata.library.domain.BookNotFoundException;
import com.online.library.onlinelibrarykata.library.domain.BookService;
import com.online.library.onlinelibrarykata.library.mappers.BookMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:5000")
@RestController
@RequestMapping("/api/library/books")
 class BookController {
    private final BookService service;
    private final BookMapper mapper;

    public BookController(BookService service,BookMapper mapper) {
        this.service = service;
        this.mapper=mapper;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResult<BookDTO>>> getBooks(@RequestParam(defaultValue = "1") int page) {
        try {
            var pagedResult = service.getBooks(page); // Fetch paginated results
            var dtoResult = PagedResult.of(pagedResult, mapper::mapToDto); // Convert to DTO

            ApiResponse<PagedResult<BookDTO>> response = new ApiResponse<>(200, "OK", dtoResult);
            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            // Handles bad request scenarios (invalid page numbers, etc.)
            ApiResponse<PagedResult<BookDTO>> errorResponse = new ApiResponse<>(400, "Invalid request: " + e.getMessage(), null);
            return ResponseEntity.badRequest().body(errorResponse);

        } catch (Exception e) {
            // Handles unexpected errors
            ApiResponse<PagedResult<BookDTO>> errorResponse = new ApiResponse<>(500, "Internal Server Error: " + e.getMessage(), null);
            return ResponseEntity.status(500).body(errorResponse);
        }
    }


    @GetMapping("/{title}")
    public ResponseEntity<BookDTO> getBookBytitle(@PathVariable String title) {
        return service.getByTitle(title)
                .map(mapper::mapToDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

}
