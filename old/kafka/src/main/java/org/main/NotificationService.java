package org.main;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @KafkaListener(topics = "orders",groupId = "notification-group")
    public String sendNotification(String event){
        System.out.println("Notification sent !");
        return "NOTIFIED";
    }
}
