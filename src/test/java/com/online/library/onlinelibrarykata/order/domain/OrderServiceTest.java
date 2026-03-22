package com.online.library.onlinelibrarykata.order.domain;

import com.online.library.onlinelibrarykata.common.models.OrderCreatedEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    @InjectMocks
    private OrderService orderService;

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OrderItemRepository orderItemRepository;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createOrder_ShouldSaveOrderAndPublishEvents() {
        OrderEntity order = new OrderEntity();
        order.setOrderNumber("ORDER123");
        order.setCustomer("John Doe");

        OrderItemEntity item1 = new OrderItemEntity();
        item1.setTitle("Book A");
        item1.setQuantity(2);

        OrderItemEntity item2 = new OrderItemEntity();
        item2.setTitle("Book B");
        item2.setQuantity(1);

        List<OrderItemEntity> items = List.of(item1, item2);

        when(orderRepository.save(order)).thenReturn(order); // Mock order save

        OrderEntity result = orderService.createOrder(order, items);

        assertNotNull(result);
        assertEquals("ORDER123", result.getOrderNumber());
        verify(orderRepository, times(1)).save(order); // Verify order save
        verify(orderItemRepository, times(1)).saveAll(items); // Verify items save
        verify(eventPublisher, times(2)).publishEvent(any(OrderCreatedEvent.class)); // Verify events published
    }
    @Test
    void createOrder_ShouldThrowExceptionOnFailure() {
        OrderEntity order = new OrderEntity();
        order.setOrderNumber("ORDER123");
        order.setCustomer("John Doe");

        List<OrderItemEntity> items = List.of();

        when(orderRepository.save(order)).thenThrow(new RuntimeException("Database error"));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> orderService.createOrder(order, items));
        assertEquals("Database error", exception.getMessage());
        verify(orderRepository, times(1)).save(order);
        verify(orderItemRepository, never()).saveAll(anyList());
        verify(eventPublisher, never()).publishEvent(any(OrderCreatedEvent.class));
    }

    @Test
    void findOrder_ShouldReturnOrder_WhenOrderExists() {
        String orderNumber = "ORDER123";
        OrderEntity order = new OrderEntity();
        order.setOrderNumber(orderNumber);

        when(orderRepository.findByOrderNumber(orderNumber)).thenReturn(Optional.of(order));

        Optional<OrderEntity> result = orderService.findOrder(orderNumber);

        assertTrue(result.isPresent());
        assertEquals(orderNumber, result.get().getOrderNumber());
        verify(orderRepository, times(1)).findByOrderNumber(orderNumber);
    }

    @Test
    void findOrder_ShouldReturnEmpty_WhenOrderDoesNotExist() {

        String orderNumber = "NON_EXISTENT_ORDER";

        when(orderRepository.findByOrderNumber(orderNumber)).thenReturn(Optional.empty());
        Optional<OrderEntity> result = orderService.findOrder(orderNumber);
        assertTrue(result.isEmpty());
        verify(orderRepository, times(1)).findByOrderNumber(orderNumber);
    }
}

