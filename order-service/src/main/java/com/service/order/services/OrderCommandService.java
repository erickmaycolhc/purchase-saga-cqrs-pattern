package com.service.order.services;

import com.service.order.dtos.OrderCreateDto;

import java.util.concurrent.CompletableFuture;

public interface OrderCommandService {

    public CompletableFuture<String> createOrder(OrderCreateDto orderCreateDto);
}
