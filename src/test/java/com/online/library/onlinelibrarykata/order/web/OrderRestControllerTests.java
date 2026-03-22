package com.online.library.onlinelibrarykata.order.web;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.BDDMockito.given;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.util.Optional;

import com.online.library.onlinelibrarykata.common.models.OrderCreatedEvent;
import com.online.library.onlinelibrarykata.library.BookApi;
import com.online.library.onlinelibrarykata.library.BookDTO;
import com.online.library.onlinelibrarykata.order.domain.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;

import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class OrderRestControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private OrderService orderService;

    @Mock
    private BookApi bookApi;

    @BeforeEach
    void setUp() {
        BookDTO gameOfThrones = new BookDTO("A Game of Thrones", "George R.R. Martin", new BigDecimal("32.0"));

        given(bookApi.getByTitle("A Game of Thrones")).willReturn(Optional.of(gameOfThrones));
        given(orderService.findOrder("non-existing-order-id")).willReturn(Optional.empty());
    }

    @WithMockUser(username = "testUser", roles = {"USER"})
    @Test
    void shouldCreateOrderSuccessfully() throws Exception {
        mockMvc.perform(
                        post("/api/orders")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                {
                                    "username": "Gmiden2",
                                    "items": [
                                        {"title": "A Game of Thrones", "price": 32, "quantity": 800}
                                    ]
                                }
                                """))
                .andDo(System.out::println)
                .andExpect(status().isCreated());
    }

    @WithMockUser(username = "testUser", roles = {"USER"})
    @Test
    void shouldReturnNotFoundWhenOrderIdNotExist() throws Exception {
        mockMvc.perform(get("/api/orders/{orderNumber}", "non-existing-order-id"))
                .andExpect(status().isNotFound());
    }
}

