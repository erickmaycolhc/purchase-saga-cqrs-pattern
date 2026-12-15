package com.service.shipping.aggregate;

import com.core.apis.commands.CreateShippingCommand;
import com.core.apis.events.CreatedShippingEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class ShippingAggregate {

    @AggregateIdentifier
    private String shippingId;

    private String orderId;

    private String paymentId;

    public ShippingAggregate(){}

    @CommandHandler
    public ShippingAggregate(CreateShippingCommand createShippingCommand){

        AggregateLifecycle.apply(new CreatedShippingEvent(
           createShippingCommand.getShippingId(),
           createShippingCommand.getOrderId(),
           createShippingCommand.getPaymentId()
        ));
    }

    @EventSourcingHandler
    public void on(CreatedShippingEvent event){

        this.shippingId = event.getShippingId();
        this.orderId    = event.getOrderId();
        this.paymentId  = event.getPaymentId();
    }
}
