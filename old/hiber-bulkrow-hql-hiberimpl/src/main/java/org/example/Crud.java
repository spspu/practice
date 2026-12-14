package org.example;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class Crud {
    Configuration configuration;
    SessionFactory sessionFactory;
    Session session;
    public void getConnection(){
        configuration = new Configuration();
        configuration.configure();
        sessionFactory=configuration.buildSessionFactory();
        session=sessionFactory.openSession();
//        System.out.println(session);
    }

    public void dataInsert(){

    }
    public void dataRead(){
        String hql="FROM Employee";
        Query<Employee> query = session.createQuery(hql,Employee.class);
        List<Employee> resultList = query.getResultList();
        for (Employee e : resultList) {
            System.out.println(e.getId()+"-"+e.getName()+"-"+e.getAddress());
        }
    }

    public void dataUpdate(){
        session.getTransaction().begin();
        String hql="UPDATE Employee SET name=:name, address=:address WHERE id>:id";
        Query query = session.createQuery(hql);
        query.setParameter("id",4);
        query.setParameter("name", "ram");
        query.setParameter("address", "jaipur");
        int i = query.executeUpdate();
        session.getTransaction().commit();
        System.out.println(i+" - data updated successfully");
    }

    public void dataDelete(){
        session.getTransaction().begin();
        String hql="DELETE FROM Employee WHERE id>:id";
        Query query = session.createQuery(hql);
        query.setParameter("id", 4);
        int i = query.executeUpdate();
        session.getTransaction().commit();
        System.out.println(i+" - data deleted successfully");
    }
}
