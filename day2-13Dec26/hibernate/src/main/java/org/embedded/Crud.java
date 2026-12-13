package org.embedded;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;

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
        String sql="INSERT INTO employee (name,pincode,city) VALUE(?,?,?)";
        NativeQuery nativeQuery = session.createNativeQuery(sql);
        nativeQuery.setParameter(1, "rahul");
        nativeQuery.setParameter(2, "800026");
        nativeQuery.setParameter(3, "patna");
        int i = nativeQuery.executeUpdate();
        session.getTransaction().commit();
        System.out.println(i+" - data successfully inserted");
    }

}


