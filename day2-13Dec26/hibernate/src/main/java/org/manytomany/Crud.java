package org.manytomany;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;

import java.util.Arrays;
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
    }
    public void dataInsert(){
        session.getTransaction().begin();
        Account account1 = new Account(89929297, "sbi");
        Account account2 = new Account(595925999, "boi");
        Account account3 = new Account(92839929, "icici");
        List<Account> accounts = Arrays.asList(account1, account2,account3);
        Employee employee1 = new Employee(28, "suraj", accounts);
        Employee employee2 = new Employee(29, "deepak", accounts);
        List<Employee> employee = Arrays.asList(employee1, employee2);
        account1.setEmp(employee);
        account2.setEmp(employee);
        account3.setEmp(employee);
        session.persist(employee1);
        session.persist(employee2);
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
            System.out.println();
        }
    }
}


