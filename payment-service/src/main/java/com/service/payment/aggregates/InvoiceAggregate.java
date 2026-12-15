package com.service.payment.aggregates;

import com.core.apis.commands.CreateInvoiceCommand;
import com.core.apis.events.CreatedInvoiceEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class InvoiceAggregate {

    @AggregateIdentifier
    private String paymentId;

    private String orderId;

    private InvoiceStatus invoiceStatus;

    public InvoiceAggregate(){}

    @CommandHandler
    public InvoiceAggregate(CreateInvoiceCommand createInvoiceCommand){

        AggregateLifecycle.apply(new CreatedInvoiceEvent(
                createInvoiceCommand.getPaymentId(),
                createInvoiceCommand.getOrderId()
        ));
    }

    @EventSourcingHandler
    public void on(CreatedInvoiceEvent event){

        this.paymentId = event.getPaymentId();
        this.orderId   = event.getOrderId();
        this.invoiceStatus = InvoiceStatus.PAID;
    }
}
