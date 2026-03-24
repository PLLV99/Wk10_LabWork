package com.pi.week10;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {
    private final MessageProducer messageProducer;

    public MessageController(MessageProducer messageProducer) {
        this.messageProducer = messageProducer;
    }

    @GetMapping("/send-name")
    public String sendName(@RequestParam String name) {
        messageProducer.sendName(name);
        return "Name sent to RabbitMQ: " + name;
    }

    @GetMapping("/send-age")
    public String sendAge(@RequestParam String age) {
        messageProducer.sendAge(age);
        return "Age sent to RabbitMQ: " + age;
    }
}
