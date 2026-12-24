package app.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class RecordService {

    @KafkaListener(topics = "orders",groupId = "record-group")
    public void updateRecord() {
        System.out.println("Order record updated !");
    }
}
