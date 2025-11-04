package com.alexis.orderservice.domain.port;

import com.alexis.orderservice.domain.model.OrderEvent;
import reactor.core.publisher.Mono;

public interface OrderEventPublisherPort {

    Mono<Void> publishEvent(OrderEvent event);
}
