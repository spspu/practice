package com.main;
import org.springframework.stereotype.Component;

@Component
public class ItemB implements Item {
    @Override
    public String getName() {
        return "Item B";
    }
}
