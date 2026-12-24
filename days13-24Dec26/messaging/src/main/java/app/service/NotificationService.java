package app.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @KafkaListener(topics = "orders",groupId = "notification-group")
    public void sendNotification(){
        System.out.println("Notification sent !");
    }
}
