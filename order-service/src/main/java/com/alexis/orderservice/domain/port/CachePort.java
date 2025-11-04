package com.alexis.orderservice.domain.port;

import com.alexis.orderservice.domain.model.Order;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface CachePort {

    Mono<Order> getOrder(UUID id);
    Mono<Void> putOrder(Order order);
    Flux<Order> getOrdersByCustomerId(UUID customerId);
}
