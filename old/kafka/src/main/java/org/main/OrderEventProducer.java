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
            //Recommendation Tasks
            kafkaTemplate.send("recommendation-tasks", "ORDER_HISTORY");
            kafkaTemplate.send("recommendation-tasks", "SEARCH_HISTORY");
            kafkaTemplate.send("recommendation-tasks", "CART_HISTORY");
            System.out.println("All Event Published");
        } catch (Exception e) {
            System.out.println("Failed to send message");
            e.printStackTrace();
        }
    }
}
