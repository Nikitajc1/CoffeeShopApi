package com.coffeeshop.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public Queue ordersQueue() {
        return QueueBuilder.durable("coffee.orders")
                .deadLetterExchange("coffee.orders.dlx")
                .deadLetterRoutingKey("coffee.orders.failed")
                .build();
    }

    @Bean
    public DirectExchange ordersDlx() {
        return new DirectExchange("coffee.orders.dlx");
    }

    @Bean
    public Queue ordersDlq() {
        return QueueBuilder.durable("coffee.orders.dlq").build();
    }

    @Bean
    public Binding ordersDlqBinding(
            Queue ordersDlq,
            DirectExchange ordersDlx
    ) {
        return BindingBuilder
                .bind(ordersDlq)
                .to(ordersDlx)
                .with("coffee.orders.failed");
    }
}