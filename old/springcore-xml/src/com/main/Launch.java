package com.main;

import com.bean.Account;
import com.bean.Employee;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

import javax.swing.text.html.parser.Entity;
import java.util.*;

public class Launch {
    static void main(String[] args) {

        ApplicationContext beanFactory = new ClassPathXmlApplicationContext("bean.xml");
        Employee emp = (Employee) beanFactory.getBean("emp");

        for (Map.Entry<String,Account> e : emp.getMap().entrySet()){
            System.out.println(e.getKey()+" - "+e.getValue().getAccNo()+" / "+e.getValue().getBankName());
        }

        System.out.println(emp.getMap().getClass());
        System.out.println("happy");


    }
}
