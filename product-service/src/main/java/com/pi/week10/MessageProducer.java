package com.pi.week10;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {
    private final RabbitTemplate rabbitTemplate;

    public MessageProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendName(String name) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE_NAME, "My Name is: " + name);
    }

    public void sendAge(String age) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE_NAME, "My Age is: " + age);
    }
}
