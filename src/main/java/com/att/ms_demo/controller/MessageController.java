package com.att.ms_demo.controller;

import com.att.ms_demo.dto.ChangeStatusRequest;
import com.att.ms_demo.kafka.KafkaProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {
    private final KafkaProducer kafkaProducer;

    public MessageController(KafkaProducer kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
    }

    @PostMapping("/send")
    public void sendMessageToKafka(@RequestBody ChangeStatusRequest message) {
        kafkaProducer.send(message);
    }
}
