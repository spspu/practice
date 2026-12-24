package app;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final KafkaTemplate kafkaTemplate;
    public OrderController(KafkaTemplate kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping("/order")
    public String doOrder() {
        System.out.println("order placed");
        kafkaTemplate.send("orders", "OrderPlaced");
        return "Order placed successfully";
    }
}

