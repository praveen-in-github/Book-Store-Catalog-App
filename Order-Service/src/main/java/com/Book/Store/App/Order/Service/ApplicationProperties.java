package com.Book.Store.App.Order.Service;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties("orders")
public record ApplicationProperties (
        @DefaultValue("orders-exchange")
        String orderEventsExchange,
        @DefaultValue("new-orders")
        String newOrdersQueue,
        @DefaultValue("delivered-orders")
        String deliveredOrdersQueue,
        @DefaultValue("cancelled-orders")
        String cancelledOrdersQueue,
        @DefaultValue("error-orders")
        String errorsOrdersQueue
)
{}