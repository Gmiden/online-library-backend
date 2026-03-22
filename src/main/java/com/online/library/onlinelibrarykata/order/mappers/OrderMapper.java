package com.online.library.onlinelibrarykata.order.mappers;

import com.online.library.onlinelibrarykata.order.CreateOrderRequest;
import com.online.library.onlinelibrarykata.order.domain.OrderEntity;
import com.online.library.onlinelibrarykata.order.domain.OrderItemEntity;
import com.online.library.onlinelibrarykata.order.domain.models.OrderItem;
import java.util.List;
import java.util.UUID;

public final class OrderMapper {
    private OrderMapper() {}

    public static OrderEntity convertToEntity(CreateOrderRequest request) {
        OrderEntity entity = new OrderEntity();
        entity.setOrderNumber(UUID.randomUUID().toString());
        entity.setCustomer(request.username());
        return entity;
    }

    public static List<OrderItemEntity> convertToItems(List<OrderItem> items) {
        return items.stream().map(item ->{
            return new OrderItemEntity(item.title(),item.price(),item.quantity());
        }).toList();
    }



}
