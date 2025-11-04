package com.alexis.orderservice.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Builder(toBuilder = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    private UUID id;
    private UUID customerId;
    private BigDecimal total;
    private OrderStatus status;
    private Instant createdAt;
    private Instant updatedAt;
}
