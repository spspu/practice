package org.example;

import jakarta.persistence.*;

import java.util.List;

public class Crud {
    EntityManagerFactory factory;
    EntityManager manager;
    public void getConnection(){
        factory= Persistence.createEntityManagerFactory("config");
        manager=factory.createEntityManager();
//        System.out.println(manager);
    }

    public void dataInsert(){
        manager.getTransaction().begin();
        String sql="INSERT INTO employee (name,address) VALUE ('prem','chennai'),('gopal','pune')";
        Query nativeQuery = manager.createNativeQuery(sql);
        int i = nativeQuery.executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data inserted successfully");
    }

    public void dataRead(){
        String jpql="SELECT e FROM Employee e";
        TypedQuery<Employee> query = manager.createQuery(jpql, Employee.class);
        List<Employee> resultList = query.getResultList();
        for (Employee e : resultList) {
            System.out.println(e.getId()+"-"+e.getName()+"-"+e.getAddress());
        }
    }

    public void dataUpdate(){
        manager.getTransaction().begin();
        String jpql="UPDATE Employee e SET e.name=:name, e.address=:address WHERE e.id>:id";
        Query query = manager.createQuery(jpql);
        query.setParameter("id","5");
        query.setParameter("name", "shahil");
        query.setParameter("address", "jalalpur");
        int i = query.executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data updated successfully");
    }

    public void dataDelete(){
        manager.getTransaction().begin();
        String jpql="DELETE FROM Employee e WHERE e.id>:id";
        Query query = manager.createQuery(jpql);
        query.setParameter("id", 5);
        int i = query.executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data deleted successfully");
    }


}
