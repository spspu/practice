package org.main;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProductRecomndService {

    private final KafkaTemplate<Object, String> kafkaTemplate;

    public ProductRecomndService(KafkaTemplate<Object, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "orders",groupId = "recommendation-group",concurrency = "3")
    public void generateRecommendation(String task){
        String result = "";
        if (task.equals("ORDER_HISTORY")) {
            System.out.println("Order History Processing ........");
            result = "Electronics";
        } else if (task.equals("SEARCH_HISTORY")) {
            System.out.println("Search History Processing .......");
            result = "Gaming Laptop";
        } else if (task.equals("CART_HISTORY")) {
            System.out.println("Cart History Processing .......");
            result = "Electronics";
        }
        System.out.println("Recommendation Generated: " + result);

        //send task result to Aggregator
        kafkaTemplate.send("recommendation-results", task + ":" + result);
    }
}
