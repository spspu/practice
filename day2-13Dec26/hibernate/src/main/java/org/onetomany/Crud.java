package org.onetomany;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Crud {
    Configuration configuration;
    SessionFactory factory;
    Session session;
    public void getConnection(){
        configuration = new Configuration();
        configuration.configure();
        factory = configuration.buildSessionFactory();
        session = factory.openSession();
//        System.out.println(session);
    }
    public void dataInsert(){
        session.getTransaction().begin();
        Account account1 = new Account(89929297, "sbi");
        Account account2 = new Account(595925999, "boi");
        List<Account> list = Arrays.asList(account1, account2);
        Employee employee = new Employee(28, "suraj", list);
        session.persist(employee);
        session.getTransaction().commit();
        System.out.println(" data successfully inserted");
    }
    public void dataReadEmp(){
        String sql = "SELECT * FROM employee";
        NativeQuery<Employee> nativeQuery = session.createNativeQuery(sql, Employee.class);
        List<Employee> resultList = nativeQuery.getResultList();
        for (Employee e : resultList) {
            System.out.println(e.getEmpid()+":"+e.getEmpname());
            for (Account a : e.getAcc()) {
                System.out.println(a.getAccno()+":"+a.getBankname());
            }
        }
    }
}


