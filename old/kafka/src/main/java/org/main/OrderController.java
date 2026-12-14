package org.main;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    private final OrderEventProducer producer;

    public OrderController(OrderEventProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/order")
    public String doOrder() {
        System.out.println("order placed");
        producer.publishOrderPlaced();          //kafka Task
        return "Order placed successfully";
    }
}

