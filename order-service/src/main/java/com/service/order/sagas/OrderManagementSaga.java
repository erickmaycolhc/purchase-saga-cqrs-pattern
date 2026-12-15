package com.service.order.sagas;

import com.core.apis.commands.CreateInvoiceCommand;
import com.core.apis.commands.CreateShippingCommand;
import com.core.apis.commands.UpdateOrderStatusCommand;
import com.core.apis.events.CreatedInvoiceEvent;
import com.core.apis.events.CreatedOrderEvent;
import com.core.apis.events.CreatedShippingEvent;
import com.core.apis.events.UpdateOrderStatusEvent;
import com.service.order.aggregates.OrderStatus;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.modelling.saga.SagaEventHandler;
import org.axonframework.modelling.saga.SagaLifecycle;
import org.axonframework.modelling.saga.StartSaga;
import org.axonframework.spring.stereotype.Saga;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

@Saga
public class OrderManagementSaga {

    @Autowired
    private transient CommandGateway commandGateway;

    @StartSaga
    @SagaEventHandler(associationProperty = "orderId")
    public void handle(CreatedOrderEvent createdOrderEvent){

        String paymentId = UUID.randomUUID().toString();
        System.out.println("SAGA INVOKED");

        SagaLifecycle.associateWith("paymentId", paymentId);

        System.out.println("Order ID: " + createdOrderEvent.getOrderId());

        commandGateway.send(new CreateInvoiceCommand(paymentId, createdOrderEvent.getOrderId()));

    }

    @SagaEventHandler(associationProperty = "paymentId")
    public void handle(CreatedInvoiceEvent createdInvoiceEvent){

        String shippingId = UUID.randomUUID().toString();

        System.out.println("SAGA CONTINUED");
        SagaLifecycle.associateWith("shippingId", shippingId);

        commandGateway.send(new CreateShippingCommand(shippingId, createdInvoiceEvent.getOrderId(), createdInvoiceEvent.getPaymentId()));

    }

    @SagaEventHandler(associationProperty = "orderId")
    public void handle(CreatedShippingEvent createdShippingEvent){
        commandGateway.send(new UpdateOrderStatusCommand(createdShippingEvent.getOrderId(), String.valueOf(OrderStatus.SHIPPED)));
    }

    @SagaEventHandler(associationProperty = "orderId")
    public void handle(UpdateOrderStatusEvent updateOrderStatusEvent){
        SagaLifecycle.end();
    }


}
