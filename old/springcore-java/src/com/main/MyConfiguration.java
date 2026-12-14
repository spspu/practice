package com.main;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Configuration
@ComponentScan(basePackages = "com.main")
public class MyConfiguration {

    @Bean
    public Map<Integer,String> getMap(){
        return Map.of(1,"book1",2,"book2",3,"book3");
    }
}

