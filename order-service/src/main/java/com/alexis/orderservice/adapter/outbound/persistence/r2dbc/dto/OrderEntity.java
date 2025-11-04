package com.alexis.orderservice.adapter.outbound.persistence.r2dbc.dto;

import com.alexis.orderservice.domain.model.Order;
import com.alexis.orderservice.domain.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table("orders")
public class OrderEntity {

    @Id
    private UUID id;
    private UUID customerId;
    private BigDecimal total;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;

    public Order toDomain() {
        return Order.builder()
                .id(id)
                .customerId(customerId)
                .total(total)
                .status(OrderStatus.valueOf(status))
                .createdAt(createdAt)
                .updatedAt(updatedAt)
                .build();
    }

    public static OrderEntity fromDomain(Order order) {
        return OrderEntity.builder()
                .id(order.getId())
                .customerId(order.getCustomerId())
                .total(order.getTotal())
                .status(order.getStatus().name())
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .build();
    }
}
