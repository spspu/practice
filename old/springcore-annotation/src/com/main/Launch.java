package com.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.awt.*;

public class Launch {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.main");
        Container container = context.getBean(Container.class);
        container.show();
    }
}
