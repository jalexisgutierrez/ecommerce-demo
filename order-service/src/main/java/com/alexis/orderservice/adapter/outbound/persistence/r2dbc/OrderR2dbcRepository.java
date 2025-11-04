package com.alexis.orderservice.adapter.outbound.persistence.r2dbc;

import com.alexis.orderservice.adapter.outbound.persistence.r2dbc.dto.OrderEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface OrderR2dbcRepository extends R2dbcRepository<OrderEntity, UUID> {

    Flux<OrderEntity> findByCustomerId(UUID customerId);
}
