package org.example;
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
        String sql="INSERT INTO employee(name, address) VALUES('maju','pune'),('haju','kolkata')";
        NativeQuery nativeQuery = session.createNativeQuery(sql);
        int i = nativeQuery.executeUpdate();
        session.getTransaction().commit();
        System.out.println(i+" - data inserted successfully");
    }

    public void dataRead(){
        String sql="SELECT * FROM employee";
        NativeQuery<Employee> nativeQuery = session.createNativeQuery(sql,Employee.class);
        List<Employee> resultList = nativeQuery.getResultList();
        for (Employee e : resultList) {
            System.out.println(e.getId()+"-"+e.getName()+"-"+e.getAddress());
        }
    }

    public void dataUpdate(){
        session.getTransaction().begin();
        String sql="UPDATE employee SET name=:name, address=:address WHERE id>:id";
        NativeQuery nativeQuery = session.createNativeQuery(sql);
        nativeQuery.setParameter("id", 10);
        nativeQuery.setParameter("name", "dilip");
        nativeQuery.setParameter("address","coimbatore");
        int i = nativeQuery.executeUpdate();
        session.getTransaction().commit();
        System.out.println(i+" - data updated successfully");
    }

    public void dataDelete(){
        session.getTransaction().begin();
        String sql="DELETE FROM employee WHERE id>:id";
        NativeQuery nativeQuery = session.createNativeQuery(sql);
        nativeQuery.setParameter("id", 10);
        int i = nativeQuery.executeUpdate();
        session.getTransaction().commit();
        System.out.println(i+" - data deleted successfully");
    }
}
