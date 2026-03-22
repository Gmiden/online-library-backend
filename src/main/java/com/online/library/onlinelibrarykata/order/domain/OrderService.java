package com.online.library.onlinelibrarykata.order.domain;

import java.util.List;
import java.util.Optional;

import com.online.library.onlinelibrarykata.common.models.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;
    private final ApplicationEventPublisher eventPublisher;

    private final OrderItemRepository orderItemRepository;

    OrderService(OrderRepository orderRepository,OrderItemRepository orderItemRepository, ApplicationEventPublisher publisher) {
        this.orderRepository = orderRepository;
        this.eventPublisher = publisher;
        this.orderItemRepository=orderItemRepository;
    }

    @Transactional
    public OrderEntity createOrder(OrderEntity orderEntity,List<OrderItemEntity> items) {
        try {
            OrderEntity savedOrder = orderRepository.save(orderEntity);
            log.info("Created Order with orderNumber={}", savedOrder.getOrderNumber());
            items.forEach(item -> item.setOrder(savedOrder));
            orderItemRepository.saveAll(items);

            items.forEach(item -> {
                OrderCreatedEvent event = new OrderCreatedEvent(
                        savedOrder.getOrderNumber(),
                        item.getTitle(),
                        item.getQuantity(),
                        savedOrder.getCustomer()
                );
                eventPublisher.publishEvent(event);
            });
            return savedOrder;
        }catch (Exception e) {
                log.error("Failed to create order: {}", e.getMessage(), e);
                throw e;
            }
    }

    public Optional<OrderEntity> findOrder(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber);
    }
}
