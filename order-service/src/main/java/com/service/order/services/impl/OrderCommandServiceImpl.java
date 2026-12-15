package com.service.order.services.impl;

import com.core.apis.commands.CreateOrderCommand;
import com.service.order.aggregates.OrderStatus;
import com.service.order.dtos.OrderCreateDto;
import com.service.order.services.OrderCommandService;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class OrderCommandServiceImpl implements OrderCommandService {

    private final CommandGateway commandGateway;


    @Override
    public CompletableFuture<String> createOrder(OrderCreateDto orderCreateDto) {
        String id = UUID.randomUUID().toString();
        return commandGateway.send(new CreateOrderCommand(
                id,
                orderCreateDto.getItemType(),
                orderCreateDto.getPrice(),
                orderCreateDto.getCurrency(),
                String.valueOf(OrderStatus.CREATED)));
    }
}
