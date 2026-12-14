package org.example;

import jakarta.persistence.*;
import jakarta.persistence.criteria.*;

import java.util.List;

public class Crud{
    EntityManagerFactory factory;
    EntityManager manager;
    public void getConnection(){
        factory = Persistence.createEntityManagerFactory("config");
        manager=factory.createEntityManager();
//        System.out.println(manager);
    }

    public void dataInsert(){
        manager.getTransaction().begin();
        String sql="INSERT INTO employee (name,address) VALUE('suraj','patna'),('pratik','hajipur')";
        Query nativeQuery = manager.createNativeQuery(sql);
        int i = nativeQuery.executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data inserted successfully");
    }

    public void dataRead() {
        CriteriaBuilder criteriaBuilder = manager.getCriteriaBuilder();
        CriteriaQuery<Employee> query = criteriaBuilder.createQuery(Employee.class);
        query.select(query.from(Employee.class));       //select * from employee;
        List<Employee> resultList = manager.createQuery(query).getResultList();
        for (Employee e : resultList) {
            System.out.println(e.getId()+"-"+e.getName()+"-"+e.getAddress());
        }
    }

    public void dataUpdate(){
        manager.getTransaction().begin();
        CriteriaBuilder criteriaBuilder = manager.getCriteriaBuilder();
        CriteriaUpdate<Employee> criteriaUpdate = criteriaBuilder.createCriteriaUpdate(Employee.class);
        //UPDATE employee SET name="rinku" WHERE id>6
        Root<Employee> root = criteriaUpdate.from(Employee.class);
        criteriaUpdate.set(root.get("name"), "anant");
        criteriaUpdate.where(criteriaBuilder.gt(root.get("id"),6));

        int i = manager.createQuery(criteriaUpdate).executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data updated successfully");
    }

    public void dataDelete(){
        manager.getTransaction().begin();
        CriteriaBuilder criteriaBuilder = manager.getCriteriaBuilder();
        CriteriaDelete<Employee> criteriaDelete = criteriaBuilder.createCriteriaDelete(Employee.class);
        //DELETE FROM employee WHERE id>6
        Root<Employee> root = criteriaDelete.from(Employee.class);
        criteriaDelete.where(criteriaBuilder.gt(root.get("id"),6));

        int i = manager.createQuery(criteriaDelete).executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data deleted successfully");
    }
}
