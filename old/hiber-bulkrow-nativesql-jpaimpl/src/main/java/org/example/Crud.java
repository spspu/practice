package org.example;

import jakarta.persistence.*;
import java.util.List;

public class Crud {
    EntityManagerFactory factory;
    EntityManager manager;
    public void getConnection(){
        factory = Persistence.createEntityManagerFactory("config");
        manager = factory.createEntityManager();
//        System.out.println(manager);
    }

    public void dataInsert(){
        manager.getTransaction().begin();
        String sql="INSERT INTO employee(name,address) VALUES('rahul','patna'),('chandu','kolkata')";
        Query nativeQuery = manager.createNativeQuery(sql);
        int i = nativeQuery.executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data inserted successfully");
    }

    public void dataRead(){
        String sql="SELECT * FROM employee";
        Query nativeQuery = manager.createNativeQuery(sql,Employee.class);
        List<Employee> resultList = nativeQuery.getResultList();
        for(Employee e : resultList)
            System.out.println(e.getId()+"-"+e.getName()+"-"+e.getAddress());
    }

    public void dataUpdate(){
        String sql="UPDATE employee SET name=:name,address=:address WHERE id>:id";
        manager.getTransaction().begin();
        Query nativeQuery = manager.createNativeQuery(sql);
        nativeQuery.setParameter("id", "1");
        nativeQuery.setParameter("name", "mohan");
        nativeQuery.setParameter("address", "gujrat");
        int i = nativeQuery.executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data updated successfully");
    }

    public void dataDelete(){
        manager.getTransaction().begin();
        String sql="DELETE FROM employee WHERE id>:id";
        Query nativeQuery = manager.createNativeQuery(sql);
        nativeQuery.setParameter("id",1);
        int i = nativeQuery.executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data deleted successfully");
    }


}
