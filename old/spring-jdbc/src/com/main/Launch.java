package com.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Launch {
    public static void main(String[] args) {

        ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("bean.xml");

        // Replace "empBeanId" with the actual id of your Employee bean in bean.xml
        Employee emp = (Employee) beanFactory.getBean("emp");

        // Use a getter if jdbcTemplate is private in Employee.java
        System.out.println(emp.getJdbcTemplate());
//        emp.insertData(11,"gopal","delhi");
//        emp.updateData(10,"prakash","bhopal");
//        emp.deleteData(10);
        emp.readData();
    }

}
