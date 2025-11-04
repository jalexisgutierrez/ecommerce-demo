package com.alexis.orderservice.domain.port;

import com.alexis.orderservice.domain.model.Order;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface OrderRepositoryPort {

    Mono<Order> save(Order order);
    Mono<Order> findById(UUID id);
    Flux<Order> findByCustomerId(UUID customerId);
    Mono<Order> update(Order order);
}
