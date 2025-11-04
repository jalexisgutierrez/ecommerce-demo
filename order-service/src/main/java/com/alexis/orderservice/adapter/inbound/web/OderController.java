package com.alexis.orderservice.adapter.inbound.web;

import com.alexis.orderservice.application.usecase.CancelOrderUseCase;
import com.alexis.orderservice.application.usecase.CreateOrderUseCase;
import com.alexis.orderservice.application.usecase.GetOrderUseCase;
import com.alexis.orderservice.application.usecase.ListOrderUseCase;
import com.alexis.orderservice.domain.model.Order;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OderController {

    private final CreateOrderUseCase createOrderUseCase;
    private final CancelOrderUseCase cancelOrderUseCase;
    private final GetOrderUseCase getOrderUseCase;
    private final ListOrderUseCase listOrderUseCase;

    public OderController(CreateOrderUseCase createOrderUseCase,
                           CancelOrderUseCase cancelOrderUseCase,
                           GetOrderUseCase getOrderUseCase,
                           ListOrderUseCase listOrdersUseCase) {
        this.createOrderUseCase = createOrderUseCase;
        this.cancelOrderUseCase = cancelOrderUseCase;
        this.getOrderUseCase = getOrderUseCase;
        this.listOrderUseCase = listOrdersUseCase;
    }

    @PostMapping
    public Mono<Order> createOrder(@RequestBody Order order) {
        return createOrderUseCase.execute(order);
    }

    @GetMapping("/{id}")
    public Mono<Order> getOrder(@PathVariable UUID id) {
        return getOrderUseCase.execute(id);
    }

    @GetMapping
    public Flux<Order> listOrders(@RequestParam UUID customerId) {
        return listOrderUseCase.execute(customerId);
    }

    @PatchMapping("/{id}/cancel")
    public Mono<Order> cancelOrder(@PathVariable UUID id) {
        return cancelOrderUseCase.execute(id);
    }
}
