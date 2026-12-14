package org.main;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MessgeService {

    @KafkaListener(topics = "orders",groupId = "message-group")
    public void sendMessage(String event) {
        try {
            System.out.println("Sending Message ..........");
            Thread.sleep(5000);
            System.out.println("Message send!");
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }
}
