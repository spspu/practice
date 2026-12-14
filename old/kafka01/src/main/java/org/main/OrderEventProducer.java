package org.main;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderEventProducer {
    private final KafkaTemplate kafkaTemplate;
    private OrderEventProducer(KafkaTemplate kafkaTemplate, KafkaTemplate kafkaTemplate1) {
        this.kafkaTemplate = kafkaTemplate1;
    }
    public void publishOrderPlaced(){
        System.out.println("sending event to kafka....");
        try {
            kafkaTemplate.send("orders", "OrderPlaced");
            System.out.println("Message sent successfully");
        } catch (Exception e) {
            System.out.println("Failed to send message");
            e.printStackTrace();
        }
    }
}
