package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Crud {
    EntityManagerFactory factory = Persistence.createEntityManagerFactory("config");
    EntityManager manager = factory.createEntityManager();
    public void insertData(String name, String address){
        EntityTransaction transaction = manager.getTransaction();
        transaction.begin();
        Employee employee=new Employee(name, address);
        manager.persist(employee);
        System.out.println("data inserted successfully");
        transaction.commit();
    }
    public void readData(int id){
        Employee employee = manager.find(Employee.class, id);
        if(employee != null){
            System.out.println(employee.getId()+"-"+employee.getName()+"-"+employee.getAddress());
        }else
            System.out.println("data not exist, pls retry");
    }
    public void updateData(int id, String name, String address){
        Employee employee = manager.find(Employee.class, id);
        if(employee != null){
            EntityTransaction transaction = manager.getTransaction();
            transaction.begin();
            employee.setName(name);
            employee.setAddress(address);
            System.out.println("data updated successfully");
            transaction.commit();
        }else{
            System.out.println("data not exist, pls retry");
        }

    }
    public void deleteData(int id){
        Employee employee = manager.find(Employee.class, id);
        if(employee != null){
            EntityTransaction transaction = manager.getTransaction();
            transaction.begin();
            manager.remove(employee);
            System.out.println("data deleted successfully");
            transaction.commit();
        }else
            System.out.println("data not exist, pls retry");
    }
}
