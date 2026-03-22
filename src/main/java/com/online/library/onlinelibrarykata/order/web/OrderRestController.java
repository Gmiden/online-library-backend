package com.online.library.onlinelibrarykata.order.web;
import com.online.library.onlinelibrarykata.library.BookApi;
import com.online.library.onlinelibrarykata.order.*;
import com.online.library.onlinelibrarykata.order.domain.OrderEntity;
import com.online.library.onlinelibrarykata.order.domain.OrderService;
import com.online.library.onlinelibrarykata.order.mappers.OrderMapper;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
class OrderRestController extends OrderWebSupport {
    private static final Logger log = LoggerFactory.getLogger(OrderRestController.class);

    private final OrderService orderService;

    OrderRestController(OrderService orderService, BookApi bookApi) {
        super(bookApi);
        this.orderService = orderService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    CreateOrderResponse createOrder(@Valid @RequestBody CreateOrderRequest request) {
        validate(request);
        OrderEntity newOrder = OrderMapper.convertToEntity(request);
        var savedOrder = orderService.createOrder(newOrder,OrderMapper.convertToItems(request.items()));
        return new CreateOrderResponse(savedOrder.getOrderNumber());
    }


}
