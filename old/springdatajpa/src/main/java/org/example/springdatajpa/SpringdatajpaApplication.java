package org.example.springdatajpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringdatajpaApplication {

    public static void main(String[] args) {

        ConfigurableApplicationContext ac = SpringApplication.run(SpringdatajpaApplication.class, args);
        Crud bean = ac.getBean(Crud.class);

//        bean.dataInsert("dilip","pune");
//        bean.dataRead();
//        bean.dataUpdate(16,"gopi","chennai");
//        bean.dataDelete(16);

        System.out.println("ok");
    }

}
