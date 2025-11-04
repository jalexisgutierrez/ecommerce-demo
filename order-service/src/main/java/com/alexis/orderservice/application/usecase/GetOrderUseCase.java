package com.alexis.orderservice.application.usecase;

import com.alexis.orderservice.domain.model.Order;
import com.alexis.orderservice.domain.port.CachePort;
import com.alexis.orderservice.domain.port.OrderRepositoryPort;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class GetOrderUseCase {

    private final OrderRepositoryPort repositoryPort;
    private final CachePort cachePort;

    public GetOrderUseCase(OrderRepositoryPort orderRepositoryPort,
                           CachePort cachePort) {
        this.repositoryPort = orderRepositoryPort;
        this.cachePort = cachePort;
    }

    public Mono<Order> execute (UUID orderId) {
        return cachePort.getOrder(orderId)
                .switchIfEmpty(repositoryPort.findById(orderId)
                        .flatMap(o -> cachePort.putOrder(o).thenReturn(o)));
    }
}
