package com.main;
import org.springframework.stereotype.Component;

@Component
public class ItemA implements Item {
    @Override
    public String getName() {
        return "Item A";
    }
}
