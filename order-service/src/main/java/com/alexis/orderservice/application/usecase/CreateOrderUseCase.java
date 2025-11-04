package com.alexis.orderservice.application.usecase;

import com.alexis.orderservice.domain.model.Order;
import com.alexis.orderservice.domain.model.OrderEvent;
import com.alexis.orderservice.domain.model.OrderStatus;
import com.alexis.orderservice.domain.port.CachePort;
import com.alexis.orderservice.domain.port.OrderEventPublisherPort;
import com.alexis.orderservice.domain.port.OrderRepositoryPort;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.UUID;

public class CreateOrderUseCase {

    private final OrderRepositoryPort orderRepositoryPort;
    private final CachePort cachePort;
    private final OrderEventPublisherPort orderEventPublisherPort;

    public CreateOrderUseCase(OrderRepositoryPort orderRepositoryPort,
                              CachePort cachePort,
                              OrderEventPublisherPort eventPublisherPort){
        this.orderRepositoryPort = orderRepositoryPort;
        this.cachePort = cachePort;
        this.orderEventPublisherPort = eventPublisherPort;
    }

    public Mono<Order> execute(Order order) {

        Order newOrder = order.toBuilder()
                .id(UUID.randomUUID())
                .status(OrderStatus.CREATED)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();

        OrderEvent event = OrderEvent.builder()
                .id(UUID.randomUUID())
                .orderId(newOrder.getId())
                .type("CREATED")
                .payload(newOrder.toString())
                .ocurredAt(Instant.now())
                .build();

        return orderRepositoryPort.save(newOrder)
                .flatMap(o -> cachePort.putOrder(o).thenReturn(o))
                .flatMap(o -> orderEventPublisherPort.publishEvent(event).thenReturn(o));
    }
}
