package com.alexis.orderservice.adapter.outbound.persistence.mongo;

import com.alexis.orderservice.domain.model.OrderEvent;
import com.alexis.orderservice.domain.port.OrderEventPublisherPort;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import reactor.core.publisher.Mono;

public class OrderEventRepositoryAdapter implements OrderEventPublisherPort {

    private final ReactiveMongoTemplate mongoTemplate;

    public OrderEventRepositoryAdapter(ReactiveMongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }
    @Override
    public Mono<Void> publishEvent(OrderEvent event) {
        return mongoTemplate.insert(event, "order_events").then();
    }
}
