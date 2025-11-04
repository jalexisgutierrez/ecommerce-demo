package com.alexis.orderservice.adapter.outbound.messaging.kafka;

import com.alexis.orderservice.domain.model.OrderEvent;
import com.alexis.orderservice.domain.port.OrderEventPublisherPort;
import org.springframework.kafka.core.reactive.ReactiveKafkaProducerTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class KafkaOrderEventPublisherAdapter implements OrderEventPublisherPort {

    private final ReactiveKafkaProducerTemplate<String, OrderEvent> producerTemplate;

    public KafkaOrderEventPublisherAdapter(ReactiveKafkaProducerTemplate<String, OrderEvent> producerTemplate) {
        this.producerTemplate = producerTemplate;
    }

    @Override
    public Mono<Void> publishEvent(OrderEvent event) {
        return producerTemplate.send("orders-events", event.getOrderId().toString(), event)
                .then();
    }
}
