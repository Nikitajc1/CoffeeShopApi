package com.coffeeshop.messaging;

import com.rabbitmq.client.Channel;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OrderMessageConsumer {

    @RabbitListener(queues = "coffee.orders")
    public void receiveMessage(Message message, Channel channel) throws IOException {

        long deliveryTag = message.getMessageProperties().getDeliveryTag();

        String payload = new String(message.getBody());

        System.out.println("Received message: " + payload);
        System.out.println("Delivery tag: " + deliveryTag);

        // ACK пока намеренно не отправляем

        channel.basicNack(deliveryTag, false, false);
    }
}