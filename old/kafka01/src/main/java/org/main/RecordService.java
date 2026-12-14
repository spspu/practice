package org.main;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class RecordService {

    @KafkaListener(topics = "orders",groupId = "record-group")
    public void updateRecord(String event) {
        System.out.println("Order record updated !");
    }
}
