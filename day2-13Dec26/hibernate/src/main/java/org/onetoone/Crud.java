package org.onetoone;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;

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
        Account account = new Account(89929297, "sbi");
        Employee employee = new Employee(28, "suraj", account);
        session.persist(employee);
        session.getTransaction().commit();
        System.out.println(" data successfully inserted");
    }
    public void dataReadEmp(){
        String sql = "SELECT * FROM employee";
        NativeQuery<Employee> nativeQuery = session.createNativeQuery(sql,Employee.class);
        List<Employee> resultList = nativeQuery.getResultList();
        for (Employee e : resultList) {
            System.out.println(e.getEmpid()+":"+e.getEmpname()+" - "
                    +e.getAcc().getAccno()+":"+e.getAcc().getBankname());
        }
    }
}


