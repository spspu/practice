package com.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class Container {
    private List<Item> items;

    @Autowired
    public Container(List<Item> items) {
        this.items = items;
    }

    public void show() {
        for (Item item : items) {
            System.out.println(item.getName());
        }
    }
}
