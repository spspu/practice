package app.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MessageService {

    @KafkaListener(topics = "orders",groupId = "message-group")
    public void sendMessage() throws InterruptedException {
            System.out.println("Sending Message ..........");
            Thread.sleep(5000);
            System.out.println("Message send!");
    }
}
