package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Crud {
    EntityManagerFactory factory;
    EntityManager manager;
    public void getConnection(){
        factory = Persistence.createEntityManagerFactory("config");
        manager = factory.createEntityManager();
//        System.out.println(manager);
    }

    public void dataInsert(String name, String address){
        EntityTransaction transaction = manager.getTransaction();
        transaction.begin();
        Employee employee=new Employee(name,address);
        manager.persist(employee);
        System.out.println("data inserted successfully");
        transaction.commit();
    }

    public void dataRead(int id){
        Employee employee = manager.find(Employee.class, id);
        if(employee !=null){
            System.out.println(employee.getId()+"-"+employee.getName()+"-"+employee.getAddress());
        }else
            System.out.println("data not found, pls retry");
    }

    public void dataUpdate(int id, String name, String address){
        Employee employee = manager.find(Employee.class, id);
        if(employee !=null){
            EntityTransaction transaction = manager.getTransaction();
            transaction.begin();
            employee.setName(name);
            employee.setAddress(address);
            manager.merge(employee);
            transaction.commit();
            System.out.println("data updated successfully");
        }else
            System.out.println("data not found, pls retry");
    }

    public void dataDelete(int id){
        Employee employee = manager.find(Employee.class, id);
        if(employee != null){
            EntityTransaction transaction = manager.getTransaction();
            transaction.begin();
            manager.remove(employee);
            System.out.println("data deleted successfully");
            transaction.commit();
        }else
            System.out.println("data not found, pls retry");
    }

}
