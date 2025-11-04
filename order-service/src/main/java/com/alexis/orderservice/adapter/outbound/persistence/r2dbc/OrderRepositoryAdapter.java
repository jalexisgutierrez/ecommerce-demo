package com.alexis.orderservice.adapter.outbound.persistence.r2dbc;

import com.alexis.orderservice.adapter.outbound.persistence.r2dbc.dto.OrderEntity;
import com.alexis.orderservice.domain.model.Order;
import com.alexis.orderservice.domain.port.OrderRepositoryPort;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
public class OrderRepositoryAdapter implements OrderRepositoryPort {

    private final OrderR2dbcRepository repository;

    public OrderRepositoryAdapter(OrderR2dbcRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<Order> save(Order order) {
        return repository.save(OrderEntity.fromDomain(order)).map(OrderEntity::toDomain);
    }

    @Override
    public Mono<Order> findById(UUID id) {
        return repository.findById(id).map(OrderEntity::toDomain);
    }

    @Override
    public Flux<Order> findByCustomerId(UUID customerId) {
        return repository.findByCustomerId(customerId).map(OrderEntity::toDomain);
    }

    @Override
    public Mono<Order> update(Order order) {
        return repository.save(OrderEntity.fromDomain(order)).map(OrderEntity::toDomain);
    }
}
