package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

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
    public void dataInsert(String name, String address){
        session.getTransaction().begin();
        Employee employee = new Employee(name, address);
        session.save(employee);
        session.getTransaction().commit();
        System.out.println("data inserted successfully");
    }

    public void dataRead(int id){
        Employee employee = session.get(Employee.class, id);    //find, get, load
        if(employee != null)
            System.out.println(employee.getId()+"-"+employee.getName()+"-"+employee.getAddress());
        else
            System.out.println("data not found, pls retry");
    }

    public void dataUpdate(int id, String name, String address){
        Employee employee = session.find(Employee.class, id);
        if(employee != null){
            session.getTransaction().begin();
            employee.setName(name);
            employee.setAddress(address);
            session.update(employee);
            session.getTransaction().commit();
            System.out.println("data updated successfully");
        }else
            System.out.println("data not found, pls retry");
    }

    public void dataDelete(int id){
        Employee employee = session.find(Employee.class, id);
        if(employee != null){
            session.getTransaction().begin();
            session.delete(employee);
            session.getTransaction().commit();
            System.out.println("data deleted successfully");
        }else
            System.out.println("data not found, pls retry");
    }
}
