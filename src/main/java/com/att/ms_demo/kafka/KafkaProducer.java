package com.att.ms_demo.kafka;

import com.att.ms_demo.dto.ChangeStatusRequestEBMDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class KafkaProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String TOPIC_NAME= "att-topic6";

    public KafkaProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(ChangeStatusRequestEBMDto message) {
        kafkaTemplate.send(TOPIC_NAME, message);
        System.out.println("Message sent to topic " + TOPIC_NAME);
        System.out.println(message);
//        log.info("Message {} has been sent to topic {}", message, TOPIC_NAME);
    }
}
