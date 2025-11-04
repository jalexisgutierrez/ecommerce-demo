package com.alexis.orderservice.application.usecase;

import com.alexis.orderservice.domain.model.Order;
import com.alexis.orderservice.domain.port.CachePort;
import com.alexis.orderservice.domain.port.OrderRepositoryPort;
import reactor.core.publisher.Flux;

import java.util.UUID;

public class ListOrderUseCase {

    private final OrderRepositoryPort repositoryPort;
    private final CachePort cachePort;

    public ListOrderUseCase(OrderRepositoryPort repositoryPort,
                            CachePort cachePort) {
        this.repositoryPort = repositoryPort;
        this.cachePort = cachePort;
    }

    public Flux<Order> execute(UUID customerId) {
        return cachePort.getOrdersByCustomerId(customerId)
                .switchIfEmpty(repositoryPort.findByCustomerId(customerId))
                .flatMap(o -> cachePort.putOrder(o).thenReturn(o));
    }
}
