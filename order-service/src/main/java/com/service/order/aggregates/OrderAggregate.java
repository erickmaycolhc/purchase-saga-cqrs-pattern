package com.service.order.aggregates;

import com.core.apis.commands.CreateOrderCommand;
import com.core.apis.commands.UpdateOrderStatusCommand;
import com.core.apis.events.CreatedOrderEvent;
import com.core.apis.events.UpdateOrderStatusEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;

@Aggregate
@Slf4j
public class OrderAggregate {

    @AggregateIdentifier
    private String orderId;

    private ItemType itemType;

    private BigDecimal price;

    private String currency;

    private OrderStatus orderStatus;

    public OrderAggregate(){}

    @CommandHandler
    public OrderAggregate(CreateOrderCommand createOrderCommand){
        log.info("CreateOrderCommand received");

        AggregateLifecycle.apply(new CreatedOrderEvent(
                createOrderCommand.getOrderId(),
                createOrderCommand.getItemType(),
                createOrderCommand.getPrice(),
                createOrderCommand.getCurrency(),
                createOrderCommand.getOrderStatus()));
    }

    @EventSourcingHandler
    public void on(CreatedOrderEvent event){
        log.info("CreatedOrderEvent received");

        this.orderId  = event.getOrderId();
        this.itemType = ItemType.valueOf(event.getItemType());
        this.price    = event.getPrice();
        this.currency = event.getCurrency();
        this.orderStatus = OrderStatus.valueOf(event.getOrderStatus());
    }

    @CommandHandler
    public void on(UpdateOrderStatusCommand updateOrderStatusCommand){
        log.info("UpdateOrderStatusCommand received");

        AggregateLifecycle.apply(new UpdateOrderStatusEvent(
                updateOrderStatusCommand.getOrderId(),
                updateOrderStatusCommand.getOrderStatus()
        ));
    }

    @EventSourcingHandler
    public void on(UpdateOrderStatusEvent event){
        log.info("UpdateOrderStatusEvent received");

        this.orderId = event.getOrderId();
        this.orderStatus = OrderStatus.valueOf(event.getOrderStatus());
    }
}
