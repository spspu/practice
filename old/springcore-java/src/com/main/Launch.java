package com.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Map;

public class Launch {
    public static void main(String[] args) {

        ApplicationContext beanFactory =
                new AnnotationConfigApplicationContext("com.main");
        Employee emp = (Employee) beanFactory.getBean("emp");

        for (Map.Entry<Integer,String> e : emp.getBooks().entrySet()) {
            System.out.println(e.getKey()+" - "+e.getValue());
        }

    }
}
