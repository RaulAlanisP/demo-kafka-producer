package com.att.ms_demo.kafka;

import com.att.ms_demo.dto.ChangeStatusRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class KafkaProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;
    private final String topicName;

    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate,
                                @Value("${spring.kafka.topic.change-status}") String topicName) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = new ObjectMapper();
        this.topicName = topicName;
    }

    public void send(ChangeStatusRequest request) {
        try {
            String message = objectMapper.writeValueAsString(request);
            kafkaTemplate.send(topicName, message);
            System.out.println("Mensaje enviado a Kafka: " + message);
        } catch (Exception e) {
            System.err.println("Error al enviar mensaje a Kafka: " + e.getMessage());
        }
    }
}
