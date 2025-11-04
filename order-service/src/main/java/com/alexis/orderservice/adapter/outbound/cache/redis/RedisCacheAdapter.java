package com.alexis.orderservice.adapter.outbound.cache.redis;

import com.alexis.orderservice.domain.model.Order;
import com.alexis.orderservice.domain.port.CachePort;
import org.springframework.data.redis.core.ReactiveRedisOperations;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
public class RedisCacheAdapter implements CachePort {

    private final ReactiveRedisOperations<String, Order> orderOps;
    private final ReactiveRedisOperations<String, String> stringOps;

    public RedisCacheAdapter(
            ReactiveRedisOperations<String, Order> orderOps,
            ReactiveRedisOperations<String, String> stringOps
    ) {
        this.orderOps = orderOps;
        this.stringOps = stringOps;
    }

    @Override
    public Mono<Order> getOrder(UUID id) {
        return orderOps.opsForValue().get("order:" + id);
    }

    @Override
    public Mono<Void> putOrder(Order order) {
        String orderKey = "order:" + order.getId();
        String customerSetKey = "customer:" + order.getCustomerId() + ":orders";

        return orderOps.opsForValue().set(orderKey, order)
                .then(stringOps.opsForSet().add(customerSetKey, order.getId().toString()))
                .then();
    }

    @Override
    public Flux<Order> getOrdersByCustomerId(UUID customerId) {
        String customerSetKey = "customer:" + customerId + ":orders";

        return stringOps.opsForSet()
                .members(customerSetKey)
                .flatMap(id -> orderOps.opsForValue().get("order:" + id));
    }
}
