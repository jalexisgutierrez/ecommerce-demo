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

public class CancelOrderUseCase {

    private final OrderRepositoryPort repositoryPort;
    private final CachePort cachePort;
    private final OrderEventPublisherPort eventPublisherPort;

    public CancelOrderUseCase(OrderRepositoryPort repositoryPort,
                              CachePort cachePort,
                              OrderEventPublisherPort eventPublisherPort) {
        this.repositoryPort = repositoryPort;
        this.cachePort = cachePort;
        this.eventPublisherPort = eventPublisherPort;
    }

    public Mono<Order> execute(UUID orderId) {
        return cachePort.getOrder(orderId)
                .switchIfEmpty(repositoryPort.findById(orderId))
                .flatMap(order -> {

                    Order cancelled = order.toBuilder()
                            .status(OrderStatus.CANCELLED)
                            .updatedAt(Instant.now())
                            .build();

                    OrderEvent event = OrderEvent.builder()
                            .id(UUID.randomUUID())
                            .orderId(orderId)
                            .type("CANCELLED")
                            .payload(cancelled.toString())
                            .ocurredAt(Instant.now())
                            .build();

                    return repositoryPort.update(cancelled)
                            .flatMap(o -> cachePort.putOrder(o).thenReturn(o))
                            .flatMap(o -> eventPublisherPort.publishEvent(event).thenReturn(o));

                });
    }
}
