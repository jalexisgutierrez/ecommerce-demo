package com.alexis.orderservice.domain.model;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
public class OrderEvent {

    private UUID id;
    private UUID orderId;
    private String type;
    private String payload;
    private Instant ocurredAt;
}
